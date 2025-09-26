package juan.demo;

public class Person {
    private static int count = 1;
    private String name;
    private String gender;
    private String city;
    private int id;
    private int age;

    Person(){}

    Person(String name, String gender, int age, String city){
        this.id = count++;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.city = city;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    //el parámetro PropertyValueFactory debe coincidir con lo que está en el get
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", edad=" + age +
                ", city='" + city + '\'' +
                '}';
    }
}
