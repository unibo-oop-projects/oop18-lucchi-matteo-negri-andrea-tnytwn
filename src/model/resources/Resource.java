/**
 * 
 */
package model.resources;

/**
 * @author Matteo Lucchi - 00000830161 - matteo.lucchi11@studio.unibo.it
 * 
 * This interface handles the town Resources (people, money, electricity and water)
 *
 */
public interface Resource {
	
	/**
	 * The method tries to spend some amount of resource needed
	 * 
	 * @param int quantity: the amount of resources that must be spent
	 * 
	 * @return void
	 */
	void decrease (int quantity);
	
	/**
	 * The method tries to add some amount of resources to the total
	 * 
	 * @param int quantity: the amount of resources that must be added
	 * 
	 * @return void
	 */
	void add (int quantity);
	
	/**
	 * The method checks if it's possible to spend the amount of resource needed
	 * 
	 * @param int quantity: the amount of resources that the player wants to spend
	 * 
	 * @return	true: if it's possible to spend the resource
	 * 			false: if it's not possible to spend them
	 */
	boolean canBeDecreased(int quantity);
}
