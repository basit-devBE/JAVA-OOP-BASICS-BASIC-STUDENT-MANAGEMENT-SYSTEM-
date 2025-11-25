
class Student extends Human{
    private  int classYear;

    public Student(int age,String name,int classYear){
        super(age,name);
        this.classYear = classYear;
    }

    public int getClassYear() {
        return classYear;
    }

    public void setClassYear(int classYear) {
        this.classYear = classYear;
    }

    public String StudentInfo(){
        return "Name: " + getName() + ", Age: " + getAge() + ", ClassYear: " + getClassYear();
    }

    public int  promoteToNextYear(){
        return getClassYear() + 1;
    }

    public boolean isGraduating(){
        return (getClassYear() == 3) || (getClassYear() == 4);
    }


}