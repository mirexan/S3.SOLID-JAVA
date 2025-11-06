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
