## Subject

```
import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private String password;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public void register() {

        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Invalid email address.");
        }

        if (password == null || password.length() < 8 || !password.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException("Password must be at least 8 characters long and contain an uppercase letter.");
        }

        System.out.println("📧 Sending confirmation email to: " + email);

        boolean userConfirmed = true;
        if (!userConfirmed) {
            System.out.println("⚠️ User did not confirm registration.");
            return;
        }
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

}
```

## Answer

As register is another function with another responsability
i splited it in another class called Registrator.
 ```
 public class Registrator {
	public void register(User newUser) {
		boolean userConfirmed = false;
		if (newUser.getEmail() == null || !newUser.getEmail().contains("@") || !newUser.getEmail().contains(".")) {
			throw new IllegalArgumentException("Invalid email address.");
		}
		if (newUser.getPassword() == null || newUser.getPassword().length() < 8 || !newUser.getPassword().matches(".*[A-Z].*")) {
			throw new IllegalArgumentException("Password must be at least 8 characters long and contain an uppercase letter.");
		}

		System.out.println("📧 Sending confirmation email to: " + newUser.getEmail());
		userConfirmed = true;
		if (!userConfirmed) {
			System.out.println("⚠️ User did not confirm registration.");
			return;
		}
		return;
	}
}
 ```
Also i've made `S_Main` class to check its functionality.

```
public class S_Main {
	public static void main(String[] args) {
		User newUser = new User("Juanita","juanita12@gmail.com","Holahola");
		Registrator registrator = new Registrator();
		registrator.register(newUser);
	}
}

```