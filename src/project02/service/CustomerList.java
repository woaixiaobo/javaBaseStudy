package project02.service;

import project02.bean.Customer;

/**
* @Description: CustomerList为Customer对象的管理模块，
 * 内部用数组管理一组Customer对象，并提供相应的添加、修改、删除和遍历方法， 供CustomerView调用
* @Author: bo.yang
* @Date:  2022/12/3 14:59
* @Param:
* @return:
*/
public class CustomerList {
    private Customer[] customers; // 用来保存客户对象的数组
    private int total; // 记录以保存客户的数量
    /**
    * @Description: 用来初始化customers数组的构造器
    * @Author: bo.yang
    * @Date:  2022/12/4 11:21
    * @Param: totalCustomer：指定数组的长度
    * @return:
    */
    public CustomerList(int totalCustomer){
        customers = new Customer[totalCustomer];
    }
    /**
    * @Description: 将指定的客户添加到数组中
    * @Author: bo.yang
    * @Date:  2022/12/4 11:23
    * @Param: customer
    * @return: true：添加成功，false：添加失败
    */
    public boolean addCustomer(Customer customer){
        if(total >= customers.length){
            return false;
        }
        customers[total++] = customer;
        return true;
    }
    /**
    * @Description: 修改指定位置的客户信息
    * @Author: bo.yang
    * @Date:  2022/12/4 11:26
    * @Param: index
    * @Param: customer
    * @return: true：修改成功，false：修改失败
    */
    public boolean replaceCustomer(int index,Customer customer){
        if(index < 0 || index >= total){
            return false;
        }
        customers[index] = customer;
        return true;
    }
    /**
    * @Description: 删除指定索引位置上的客户
    * @Author: bo.yang
    * @Date:  2022/12/4 11:28
    * @Param: [customer]
    * @return: true：删除成功，false：删除失败
    */
    public boolean deleteCustomer(int index){
        if(index < 0 || index >= total){
            return false;
        }
        for (int i = index; i < total - 1; i++) {
            customers[i] = customers[i+1];
        }
//        最后有数据的元素需要置空
        customers[--total] = null;
        return true;
    }
    /**
    * @Description: 获取指定位置的客户信息
    * @Author: bo.yang
    * @Date:  2022/12/4 11:31
    * @Param: [index]
    * @return:
    */
    public Customer getCustomer(int index){
        if(index > 0 || index >= total){
            return null;
        }
        return customers[index];
    }
    /**
     * @Description: 获取所有的客户信息
     * @Author: bo.yang
     * @Date:  2022/12/4 11:31
     * @Param: [index]
     * @return:
     */
    public Customer[] getAllCustomer(){
        Customer[] custs = new Customer[total];
        for (int i = 0; i < total; i++) {
            custs[i] = customers[i];
        }
        return custs;
    }
    /**
    * @Description: 获取客户存储的数量
    * @Author: bo.yang
    * @Date:  2022/12/4 11:35
    * @Param: []
    * @return:
    */
    public int getTotal(){
        return this.total;
    }
}
