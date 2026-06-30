package project03.service;

import project03.domain.Architect;
import project03.domain.Designer;
import project03.domain.Employee;
import project03.domain.Programmer;

public class TeamService {
    private static int counter = 1; // 给memberId赋值使用
    private int MAX_MEMBER = 5; // 限制开发团队的人数
    private Programmer[] team = new Programmer[MAX_MEMBER]; // 保存开发团队成员
    private int total; // 记录开发团队实际人数

    public TeamService() {
    }
    /**
    * @Description: 获取开发团队中的左右成员
    * @Author: bo.yang
    * @Date:  2023/1/2 14:05
    * @Param: []
    * @return: 获取开发团队中的左右成员
    */
    public Programmer[] getTeam(){
        Programmer[] team = new Programmer[total];
        for (int i = 0; i < team.length; i++) {
            team[i] = this.team[i];
        }
        return team;
    }
    /**
    * @Description: 将指定的员工添加到指定的开发团队当中
    * @Author: bo.yang
    * @Date:  2023/1/2 14:07
    * @Param: [e]
    * @return: 将指定的员工添加到指定的开发团队当中
    */
    public void addMember(Employee e) throws TeamException {
//        成员已满，无法添加
        if (total >= MAX_MEMBER){
            throw new TeamException("成员已满，无法添加");
        }
//        该成员不是开发人员，无法添加
        if(!(e instanceof Programmer)){
            throw new TeamException("该成员不是开发人员，无法添加");
        }
//        该员工已在本开发团队中
        if(isExist(e)){
            throw new TeamException("该员工已在本开发团队中");
        }
//        该员工已是某团队成员
        Programmer programmer = (Programmer) e;
//        if(programmer.getStatus().getNAME().equals("BUSY")){
//            throw new TeamException("该员工已是某团队成员");
//        }else if("VOCATION".equalsIgnoreCase(programmer.getStatus().getNAME())){
//            throw new TeamException("该员正在休假，无法添加");
//        }
        switch (programmer.getStatus()){
            case BUSY:
                throw new TeamException("该员工已是某团队成员");
            case VOCATION:
                throw new TeamException("该员正在休假，无法添加");
        }
//        获取team已有成员中架构师、设计师、程序员的人数
        int numOfArch = 0,numOfDes = 0,numOfPro = 0;
        for (int i = 0; i < total; i++) {
            if(team[i] instanceof Architect){
                numOfArch++;
            }else if(team[i] instanceof Designer){
                numOfDes++;
            }else if(team[i] instanceof Programmer){
                numOfPro++;
            }
        }

        if(programmer instanceof Architect){
            if(numOfArch >=1){
                throw new TeamException("团队中至多只能有一名架构师");
            }
        }else if(programmer instanceof Designer){
            if(numOfDes >= 2){
                throw new TeamException("团队中至多只能有两名设计师");
            }
        }else if(programmer instanceof Programmer){
            if(numOfPro >= 3){
                throw new TeamException("团队中至多只能有三名程序员");
            }
        }

//        将 programmer (或 e)添加到现有的team中
        team[total++] = programmer;
//        programmer 属性赋值
        programmer.setStatus(Status.BUSY);
        programmer.setMemberId(counter++);
    }

    /**
    * @Description: 判断指定的员工是否存在指定的开发团队中
    * @Author: bo.yang
    * @Date:  2023/1/2 14:13
    * @Param: [e]
    * @return: 判断指定的员工是否存在指定的开发团队中
    */
    private boolean isExist(Employee e) {
        for (int i = 0; i < total; i++) {
            if(team[i].getId() == e.getId()){
                return true;
            }
        }
        return false;
    }

    /**
    * @Description: 从团队中删除成员
    * @Author: bo.yang
    * @Date:  2023/1/2 14:34
    * @Param: [memberId]
    * @return:
    */
    public void removeMember(int memberId) throws TeamException {
        int i = 0;
        for (; i < total; i++){
            if(team[i].getMemberId() == memberId){
                team[i].setStatus(Status.FREE);
                break;
            }
        }
        //        未找到指定memberId的情况
        if(i == total){
            throw new TeamException("找不到指定memberId的员工，删除失败");
        }
//        后一个元素覆盖前一个元素，实现删操作
        for (int j = i + 1; j < total; j++) {
            team[j - 1] = team[j];
        }
        team[--total] = null;

    }
}
