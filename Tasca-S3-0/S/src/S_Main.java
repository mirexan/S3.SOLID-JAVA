public class S_Main {
	public static void main(String[] args) {
		User newUser = new User("Juanita","juanita12@gmail.com","Holahola");
		Registrator registrator = new Registrator();
		registrator.register(newUser);
	}
}
