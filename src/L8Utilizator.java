class User {
    //campurile
    private String userName;
    public static int userCount = 0;

    //metoda
    public User(String userNameNew){
        this.userName = userNameNew;
        this.userCount ++ ;
    }

        //constructor
    public static int CountUser ()
    {
        return userCount;
    }

}

public class L8Utilizator {
    static void main(String[] args)
    {

        User user1 = new User ("Oxana") ;
        User user2 = new User ("Ion") ;
        User user3 = new User ("Anastsia") ;

        System.out.println("Numar utilizatori: " + User.CountUser());
    }
}
