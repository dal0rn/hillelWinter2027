package HW18;

public class MyTest {

    @BeforeSuite
    public void setUp() {
        System.out.println("Подготовка к тестам");
    }

    @Test(priority = 3)
    public void testOne() {
        System.out.println("Тест 1");
    }

    @Test(priority = 1)
    public void testTwo() {
        System.out.println("Тест 2");
    }

    @Test(priority = 2)
    public void testThree() {
        System.out.println("Тест 3");
    }
    @AfterSuite
    public void tearDown() {
        System.out.println("Завершение тестов");
    }
}