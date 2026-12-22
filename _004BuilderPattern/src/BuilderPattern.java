public class BuilderPattern {
    public static void main(String[] args) {
        User user = new User.UserBuilder("Akshita").gender("Female").build();
    }
}

class User{
    private String name; //say name is mandatory field, rest are optional
    private int age;
    private String gender;
    private String phone;
    private String address;
    private String email;

    private User(UserBuilder builder){ //making this private b/c we want only the build() method of UserBuilder class to call it
        this.name = builder.name;
        this.age = builder.age;
        this.gender = builder.gender;
        this.phone = builder.phone;
        this.address = builder.address;
        this.email =builder.email;
    }

    //create getters for the properties of User class

    static class UserBuilder{ //UserBuilder class is nested inside User class, so in user Class, we can access the private fields of builder class
                                //also we need it to be nested, b/c while creating user obj we are calling User.UserBuilder(),
                                // hence, we also need UserBuilder class to be static
        private String name;
        private int age;
        private String gender;
        private String phone;
        private String address;
        private String email;

        public UserBuilder(String name){        // since name is mandatory field, rest are optional
            this.name = name;
        }
        public UserBuilder age(int age) {
            this.age = age;
            return this;
        }
        public UserBuilder gender(String gender) {
            this.gender = gender;
            return this;
        }
        public UserBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }
        public UserBuilder address(String address) {
            this.address = address;
            return this;
        }
        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }

        public User build(){
            return new User(this);
        }

    }

}


