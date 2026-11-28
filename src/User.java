public class User implements Identifiable<Long> {

    private final long id;
    private String username;
    private String email;

    public User(long id, String username, String email){

        if (username == null || username.isBlank()){
            throw new IllegalArgumentException("Invalid username");
        }
        if (email == null || email.isBlank()){
            throw new IllegalArgumentException("Invalid Email");
        }

        this.id = id;
        this.username = username;
        this.email = email;
    }

    @Override
    public Long getId() {
        return id;
    }

    public String getUsername(){
        return username;
    }

    public String getEmail(){
        return email;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
