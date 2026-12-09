
public class Student {

    private int id;
    private String name;
    private String email;
    private String department;
    private int age;

    // Additional student details
    private String phone;
    private String gender;
    private String course;
    private int yearOfStudy;
    private String address;

    // Constructor for existing records
    public Student(String name, String email,
                   String department, int age) {
        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
    }

    // Constructor with ID
    public Student(int id, String name, String email,
                   String department, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
    }

    // Constructor with all student details
    public Student(String name, String email,
                   String department, int age,
                   String phone, String gender,
                   String course, int yearOfStudy,
                   String address) {

        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
        this.phone = phone;
        this.gender = gender;
        this.course = course;
        this.yearOfStudy = yearOfStudy;
        this.address = address;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }

    public String getGender() {
        return gender;
    }

    public String getCourse() {
        return course;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public String getAddress() {
        return address;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setYearOfStudy(int yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
