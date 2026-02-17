import java.io.Serializable;

class Student implements Serializable {

    int id;
    String name;
    int marks;

    Student(int id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }

    public String toString(){
        return id+" "+name+" "+marks;
    }
}