package org.example.model;

public class Instructor extends Person {

<<<<<<< HEAD
    private String courses;

    public Instructor() {

    }

    public Instructor(int ID, String name, String courses) {
        super(ID, name);
        this.courses = courses;
    }

    public String getCourses() {
        return courses;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    public void display() {
        System.out.printf("Instructor ID: %s \n", getID());
        System.out.printf("Instructor Name: %s \n", getName());
        System.out.printf("Instructor Course: %s \n\n", getCourses());
    }

    @Override
    public void mainTask() {
        System.out.println("I teach");
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "instructorID='" + getID() + '\'' +
                ", instructorName='" + getName() + '\'' +
                ", course='" + getCourses() + '\'' +
                '}';
    }
}
=======
        private String courses;

       public Instructor () {

        }

        public Instructor(int ID, String name, String courses){
            super(ID, name);
            this.courses = courses;

        }

        public String getCourses(){
            return courses;
        }

        public void setCourses(String courses){
            this.courses = courses;
        }

        public void display(){
            System.out.printf("Instructor ID: %s \n", getID());
            System.out.printf("Instructor Name: %s \n", getName());
            System.out.printf("Instructor Course: %s \n\n", getCourses());
        }


        public void mainTask(){
            System.out.println("I teach");
        }

        @Override
        public String toString() {
            return "Instructor{" +
                    "instructorID='" + getID() + '\'' +
                    ", instructorName='" + getName() + '\'' +
                    ", course='" + getCourses() + '\'' +
                    '}';
        }
    }

>>>>>>> aeda6430de260965950a436c072238a10c545d7e
