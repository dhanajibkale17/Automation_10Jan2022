package SeleniumAssignment;

//A class to represent a person in the circle
class Person {

	int position; // the position of the person in the circle
	Person next; // the next person in the circle
	Person prev; // the previous person in the circle

	// A constructor to create a person with a given position

	public Person(int position) {
		this.position = position;
		this.next = null;
		this.prev = null;
	}

}
