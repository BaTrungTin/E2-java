package javaTrenLop;

public abstract class User {
    protected String id ;
    protected String name ;
    protected String role ;

    public User(String id , String name , String role ){
        this.id= id;
        this.name = name;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public void setName(String name) {
        this.name = name;
    }
    public abstract void displayRole();


}


