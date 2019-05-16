/**
 * 
 */
package model.resources;

/**
 * @author Matteo Lucchi - 00000830161 - matteo.lucchi11@studio.unibo.it
 *
 * This Abstract Class implements the common methods for all kind of resources	
 */
public abstract class ImplResource implements Resource {
	
	/**
	 * The name of the resource
	 */
	protected final String name;
	/**
	 * A simple description of the resource
	 */
	protected final String description;
	/**
	 * The current quantity of the resource
	 */
	protected int value;
	
	/**
	 * ImplResource full constructor
	 * @param name: the name of the resource
	 * @param description: a simple description of the resource
	 * @param startValue: the initial quantity of the new Resource
	 */
	public ImplResource(final String name, final String description, final int startValue) {
		this.name = name;
		this.description = description;
		this.setValue(startValue);
	}
	
	/**
	 * ImplResource constructor with a default startValue
	 * @param name: the name of the resource
	 * @param description: a simple description of the resource
	 */
	public ImplResource(final String name, final String description) {
		this(name, description, 0);
	}

	/**
	 * Adds the required quantity of resource
	 * @param quantity: the quantity of resource to be added
	 */
	public void add(int quantity) {
		this.setValue(this.getValue() + quantity);
	}
	
	/**
	 * If possible uses the required quantity of resource
	 * This method uses the Template Method Pattern
	 */
	public void decrease(int quantity) {
		// check if i canBeDecreased
		this.setValue(this.getValue() - quantity);
	}
	
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}
	
	/**
	 * @return the value
	 */
	public int getValue() {
		return value;
	}
	
	/**
	 * @param set the value
	 */
	private void setValue(int value) {
		this.value = value;
	}
	
	/**
	 * @Override
	 * @return the string with all the informations
	 */
	public String toString() {
		return this.name + "/n" + this.description + "/n" + "Current Value: " + this.value; 
	}
}
