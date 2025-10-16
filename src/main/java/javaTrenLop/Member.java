package javaTrenLop;

public class Member extends User implements IGiaHan {

    private String startDate;
    private String endDate;
    public Member(String id , String name,  String startDate, String endDate) {
        super(id,name,"MEMBER");
        this.startDate = startDate;
        this.endDate = endDate;


    }

    @Override
    public void displayRole() {
        System.out.println("role hien tai la Member");
    }

    @Override
    public void giahanHoiVien(){
        System.out.println("gia han goi hoi vien " + endDate );
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}
