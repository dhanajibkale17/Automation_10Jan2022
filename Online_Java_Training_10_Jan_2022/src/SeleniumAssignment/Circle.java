package SeleniumAssignment;

//A constructor to create a circle with a given number of people
class Circle {

	Person head; // the first person in the circle
	int size; // the number of people in the circle

	// A constructor to create a circle with a given number of people
	public Circle(int n) {
		this.head = null;
		this.size = n;
		// Create n people and link them in a circular list
		for (int i = 1; i <= n; i++) {
			Person p = new Person(i);
			if (this.head == null) {
				this.head = p;
				p.next = p;
				p.prev = p;
			} else {
				Person last = this.head.prev;
				last.next = p;
				p.prev = last;
				p.next = this.head;
				this.head.prev = p;
			}
		}
	}

	// A method to simulate the killing process
	public void kill() {
		Person current = this.head; // the current person to be checked
		boolean odd = true; // a flag to indicate if the current person is odd or even
		while (this.size > 1) { // loop until there is only one person left
			if (odd) { // if the current person is odd, kill him/her
				// Remove the current person from the circle
				Person next = current.next;
				Person prev = current.prev;
				prev.next = next;
				next.prev = prev;
				// Update the head if the current person is the head
				if (current == this.head) {
					this.head = next;
				}
				// Decrease the size of the circle
				this.size--;
			}
			// Move to the next person and toggle the flag
			current = current.next;
			odd = !odd;
		}
	}

	// A method to print the position of the last person
	public void printLast() {
		System.out.println("The last person is at position " + this.head.position);
	}

}
