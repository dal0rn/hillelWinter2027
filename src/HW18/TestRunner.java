package HW18;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

public class TestRunner {

    public static void start(Class<?> testClass) throws Exception {
        Object instance = testClass.getDeclaredConstructor().newInstance();
        Method[] methods = testClass.getDeclaredMethods();
        Method beforeMethod = null;
        Method afterMethod = null;


        for (Method method : methods) {
            System.out.println(method.getName());
            if (method.isAnnotationPresent(BeforeSuite.class)) {
                if (beforeMethod != null) {
                    throw new RuntimeException("Можно использовать только один @BeforeSuite");
                }
                beforeMethod = method;
            }

                if (method.isAnnotationPresent(AfterSuite.class)) {
                    if (afterMethod != null) {
                        throw new RuntimeException("Можно использовать только один @AfterSuite");
                    }
                    afterMethod = method;
                }

            if (method.isAnnotationPresent(Test.class)) {
                int priority = method.getAnnotation(Test.class).priority();

                if (priority < 1 || priority > 10) {
                    throw new RuntimeException(
                            "Приоритет теста должен быть от 1 до 10: " + method.getName()
                    );
                }
            }
            }

        List<Method> testMethods = new ArrayList<>();

        if (beforeMethod != null) {
            beforeMethod.invoke(instance);
        }
        for (Method method : methods) {
            if (method.isAnnotationPresent(Test.class)) {
                testMethods.add(method);}
            }
        testMethods.sort(Comparator.comparingInt(
                method -> method.getAnnotation(Test.class).priority()
        ));
        for (Method method : testMethods) {
            method.invoke(instance);
        }
        if (afterMethod != null) {
            afterMethod.invoke(instance);
        }
        }
    }