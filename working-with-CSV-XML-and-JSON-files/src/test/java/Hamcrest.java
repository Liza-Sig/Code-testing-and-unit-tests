import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.netology.Employee;
import ru.netology.Main;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class Hamcrest {

    @Test
    @DisplayName("Задан действенный список сотрудников")
    public void givenValidEmployeeList_whenListToJson_thenReturnValidJson(){
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1,"John","Smith","USA",25));
        employees.add(new Employee(2,"Inav","Petrov","RU",23));

        String json = Main.listToJson(employees);

       assertThat(json, is(notNullValue()));
       assertThat(json, containsString("John"));
       assertThat(json, containsString("Inav"));
    }
    @Test
    @DisplayName("Mетоды сохраняют и читают текст без искажений")
    public void givenValidString_whenWriteAndReadString_thenReturnSameContent() {
        String fileName = "test.json";
        String expectedText = "[{\"id\":1,\"firstName\":\"John\"}]";

        Main.writeString(expectedText, fileName);
        String current = Main.readString(fileName);

        assertThat(current, is(equalTo(expectedText)));
    }
    @Test
    @DisplayName("Проверка парсинга в XML")
    public void givenValidXmlFile_whenParseXML_thenReturnEmployeeList() {
        String fileName = "data.xml";

        List<Employee> list = Main.parseXML(fileName);

        assertThat(list, is(notNullValue()));
        assertThat(list, hasSize(2));
    }
}
