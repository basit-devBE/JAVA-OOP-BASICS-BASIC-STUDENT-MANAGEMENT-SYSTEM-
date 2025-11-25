import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
class StudentDatabase {
    private HashMap<Integer, Student> Students = new HashMap<>();
    private int nextId = 1;

    public boolean addStudent(Student student) {
        Students.put(nextId++, student);
        System.out.println(student.StudentInfo());
        return true;
    }

    public boolean removeStudent(String name) {
        Integer keytoRemove = null;

        for (var entry : Students.entrySet()) {
            if (entry.getValue().getName().equals(name)) {
                keytoRemove = entry.getKey();
                break;
            }
        }

        if (keytoRemove != null) {
            Students.remove(keytoRemove);
            return true;
        }
        return false;
    }

    public Student getStudentByName(String name){
        for (var entry : Students.entrySet()) {
            if (entry.getValue().getName().equals(name)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(Students.values());
    }

    public int CountStudents(){
        return Students.size();
    }
}