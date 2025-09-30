import java.util.Objects;

public class ObjectsClassExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "Alice";

		String otherName = null;

		// Check if an object is null
		System.out.println(Objects.isNull(name)); // Output: false
		System.out.println(Objects.isNull(otherName)); // Output: true

		// Check if an object is not null
		System.out.println(Objects.nonNull(name)); // Output: true
		System.out.println(Objects.nonNull(otherName));// Output: false

		// Get the hash code (handles null safely)
		System.out.println(Objects.hashCode(name)); // Output: (hash code of "Alice")
		System.out.println(Objects.hashCode(otherName));// Output: 0 (no NullPointerException)

		// Compare objects for equality (handles null safely)
		System.out.println(Objects.equals(name, "Alice")); // Output: true
		System.out.println(Objects.equals(name, otherName)); // Output: false
		System.out.println(Objects.equals(otherName, null)); // Output: true

		// RequireNonNull - throws an NPE if the object is null.
		String notNullName = Objects.requireNonNull(name, "Name cannot be null"); // Alice
		System.out.println(notNullName);
		try {
			Objects.requireNonNull(otherName, "otherName cannot be null"); // Throws NPE
		} catch (NullPointerException e) {
			System.out.println(e.getMessage());
		}

		// toString (handles null safely)
		System.out.println(Objects.toString(name)); // Output: Alice
		System.out.println(Objects.toString(otherName));// Output: null
		System.out.println(Objects.toString(otherName, "N/A"));// Output: N/A (default value)

	}

}
