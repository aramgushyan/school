package org.yaguar.school;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import java.io.File;
import static com.codeborne.selenide.Selenide.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class StudentUiTest {

    @BeforeAll
    static void setup() {
        Configuration.headless = false;
        Configuration.timeout = 10000;

        String projectPath = System.getProperty("user.dir");
        File htmlFile = new File(projectPath + "/frontend/index.html");
        Configuration.baseUrl = htmlFile.toURI().toString();
    }

    @Test
    void testAddStudent() {
        open("");

        $("#tab-students button").click();

        $("#student-name").setValue("Арам");
        $("#student-surname").setValue("Гущян");
        $("#student-passport").setValue("1234");

        // 3. Сохраняем
        $("#form-student button[type='submit']").click();

        $("#students-table-body").shouldHave(Condition.text("Арам"));
        $("#students-table-body").shouldHave(Condition.text("1234"));
    }
}