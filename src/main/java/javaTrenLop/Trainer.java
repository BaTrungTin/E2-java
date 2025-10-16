package javaTrenLop;

public class Trainer extends User implements IQuaTrinh {
    public Trainer(String id, String name ) {
        super(id,name,"Trainer");
    }
    @Override
    public void displayRole() {
        System.out.println("role hien tai la Trainer");
    }

    @Override
    public void theodoiQuaTrinh(){
        System.out.println("dang theo doi qua trinh hoi vien");
    }
}
