import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest {
    @Test
    @Description("Проверка Allure")
    public void testSum() {
        int result = sum(2, 3);
        Assert.assertEquals(result, 5);
    }

    @Step("Сложить {a} и {b}")
    private int sum(int a, int b) {
        return a + b;
    }

}
