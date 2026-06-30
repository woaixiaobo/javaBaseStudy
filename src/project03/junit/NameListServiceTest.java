package project03.junit;

import org.junit.Test;
import project03.domain.Employee;
import project03.service.NameListService;
import project03.service.TeamException;

/**
* @Description: 对 NameListService 类的测试
* @Author: bo.yang
* @Date:  2022/12/31 11:42
* @Param:
* @return:
*/
public class NameListServiceTest {
    @Test
    public void testGetAllEmployees(){
        NameListService nameListService = new NameListService();
        Employee[] employees =  nameListService.getAllEmployees();
        for (int i = 0; i < employees.length; i++) {
            System.out.println(employees[i]);
        }
    }
    @Test
    public void testGetEmployee(){
        NameListService nameListService = new NameListService();
        int id = 101;
        try {
            Employee employee = nameListService.getEmployee(id);
            System.out.println(employee);
        } catch (TeamException e) {
//            e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}
