package javaTrenLop;

public class Admin extends User implements IBaoCao {
    public Admin(String id ,String name) {
        super(id,name,"Admin");

    }
    @Override
    public void displayRole() {
        System.out.println("role hien tai la Admin");
    }

    @Override
    public void khoitaoBaoCao(){
        System.out.println("dang khoi tao bao cao ");
    }
}
