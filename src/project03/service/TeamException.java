package project03.service;

/**
* @Description: 自定义异常类
* @Author: bo.yang
* @Date:  2022/12/31 11:38
* @Param:
* @return:
*/
public class TeamException extends Exception{
    static final long serialVersionUID = -3387516993124339948L;

    public TeamException(){

    }

    public TeamException(String msg){
        super(msg);
    }
}
