package account;

import java.util.HashMap;
import java.util.Map;

public class UserAccount {

    private static final Map<String, String> users = new HashMap();

    public static String addUser (String login, String password) {
        return users.putIfAbsent(login, password);
    }

    public static boolean checkUser(String login) {
        return users.containsKey(login);
    }


}
