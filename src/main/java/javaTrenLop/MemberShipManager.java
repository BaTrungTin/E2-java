package javaTrenLop;

import java.util.ArrayList;
import java.util.List;

public class MemberShipManager {
    private List<Member> members = new ArrayList<>();

    public void addMember(Member member) {
        members.add(member);
        System.out.println("them hv ");

    }

    public void updateMember(String id , String newName) {
        for(int i = 0 ;i < members.size();i++) {
            Member m = members.get(i);
            if(m.getId().equals(id)){
                m.setName(newName);
                System.out.println("thay doi ten hv :  "+newName);
                return;
            }

        }
        System.out.println("ko tim thay hoi vien "+id);
    }

    public void deleteMember(String id) {
        for(int i = 0 ;i < members.size();i++) {
            Member m = members.get(i);
            if(m.getId().equals(id)){
                members.remove(i);
                System.out.println("da xoa hoi vien  :  "+id);
                return;
            }
        }
        System.out.println("ko tim thay hoi vien "+id);
    }


    public void listMember(){
        for (int i = 0 ;i < members.size();i++) {
            Member m = members.get(i);
            System.out.println("id hoi vien la :" +  m.getId());
            System.out.println("ten: :" +  m.getName());
            System.out.println("Ngay bat dau:" +  m.getStartDate());
            System.out.println("Ngay ket thuc:" +  m.getEndDate());

        }
    }
}
