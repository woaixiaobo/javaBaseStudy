package project01;

/**
* @Description:
* @Param: 
* @return: 
* @Author: bo.yang
* @Date:  2022/11/21 10:25
 */
class FamilyAccount {
    public  static void main(String[] args){
        boolean isFlag = true;
        //用于记录用户的收入和支出的详情
        String details = "收支\t账户金额\t\t收支金额\t\t说    明\n";
        // 初始金额
        int balance = 10000;
//        查询明细初始账单显示
        details += ("存款\t" + balance + "\t\t\t" + 0 + "\t\t" + "初始存款" + "\n");
        while(isFlag){
            System.out.println("-----------------家庭收支记账软件-----------------\n");
            System.out.println("                    1 收支明细");
            System.out.println("                    2 登记收入");
            System.out.println("                    3 登记支出");
            System.out.println("                    4 退    出\n");
            System.out.print("                    请选择(1-4)：");
            //获取用户的选择：1-4
            char selection = Utility.readMenuSelection();
            switch (selection){
                case '1':
                    System.out.println("-----------------当前收支明细记录-----------------");
                    System.out.println(details);
                    System.out.println("--------------------------------------------------");
                    break;
                case '2':
                    System.out.print("本次收入金额：");
                    int addMoney =Utility.readNumber();
                    System.out.print("本次收入说明：");
                    String addInfo = Utility.readString();
//                    存款累加
                    balance += addMoney;
//                    收支明细累加
                    details += ("收入\t" + balance + "\t\t\t" + addMoney + "\t\t" + addInfo + "\n");

                    break;
                case '3':
                    System.out.print("本次支出金额：");
                    int minusMoney =Utility.readNumber();
                    System.out.print("本次支出说明：");
                    String minusInfo = Utility.readString();
//                  处理存款
                    if(balance >= minusMoney){
                        balance -= minusMoney;
                        details += ("支出\t" + balance + "\t\t\t" + minusMoney + "\t\t" + minusInfo + "\n");
                    }else{
                        System.out.println("支出超出账号额度，支付失败");
                    }
                    System.out.println("---------------------登记完成---------------------\n");
                    break;
                case '4':
                    System.out.println("确认是否退出(Y/N)：");
                    char isEdit = Utility.readConfirmSelection();
                    System.out.println(isEdit);
                    if(isEdit == 'Y') isFlag = false;
                    break;
            }
        }
    }
}
