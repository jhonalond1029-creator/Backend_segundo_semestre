package models;
 //la clase publica los atributos privados//
public class Students {

     /**
      * existen dos contructores principales
      * 1- el constructor vacio
      * 2- el constructor lleno
      */

    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    public Students(long id, String firstName,String lastName, String email, String phone){

     //"t"his" significa perteneciente a la clase//

        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
        this.phone=phone;

    }

     public Students() {

     }

     public long getId() {
         return id;
     }

     public void setId(long id) {
         this.id = id;
     }

     public String getFirstName() {
         return firstName;
     }

     public void setFirstName(String firstName) {
         this.firstName = firstName;
     }

     public String getLastName() {
         return lastName;
     }

     public void setLastName(String lastName) {
         this.lastName = lastName;
     }

     public String getEmail() {
         return email;
     }

     public void setEmail(String email) {
         this.email = email;
     }

     public String getPhone() {
         return phone;
     }

     public void setPhone(String phone) {
         this.phone = phone;
     }
 }
