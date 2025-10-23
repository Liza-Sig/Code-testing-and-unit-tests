import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import ru.netology.Employee;
import ru.netology.Main;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;

public class MainTest {

    @Test
    @DisplayName("Задан действенный список сотрудников")
    public void givenValidEmployeeList_whenListToJson_thenReturnValidJson() {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1,"John","Smith","USA",25));
        employees.add(new Employee(2,"Inav","Petrov","RU",23));

        String json = Main.listToJson(employees);

        Assertions.assertNotNull(json);
        Assertions.assertTrue(json.contains("John"));
        Assertions.assertTrue(json.contains("Inav"));
    }

    @Test
    @DisplayName("Mетоды сохраняют и читают текст без искажений")
    public void givenValidString_whenWriteAndReadString_thenReturnSameContent(){
        String fileName = "test.json";
        String expectedText = "[{\"id\":1,\"firstName\":\"John\"}]";

        Main.writeString(expectedText, fileName);
        String current = Main.readString(fileName);

        Assertions.assertEquals(expectedText, current);
    }

    @Test
    @DisplayName("Проверка парсинга в XML")
    public void givenValidXmlFile_whenParseXML_thenReturnEmployeeList(){
        String fileName = "data.xml";

        List<Employee> list = Main.parseXML(fileName);

        Assertions.assertNotNull(list);
        Assertions.assertEquals(2, list.size());
        Assertions.assertEquals("Inav", list.get(1).firstName);
    }
}
