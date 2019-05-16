/**
 * 
 */
package model.resources;

/**
 * @author Matteo Lucchi - 00000830161 - matteo.lucchi11@studio.unibo.it
 * This class implements a type of resource with a value that can't go below zero
 */
public class BottomZeroResource extends ImplResource {

	/**
	 * Full Constructor
	 * @param name: the name of the BottomZero Resource
	 * @param description: description of the BottomZero Resource
	 * @param startValue: starting value of the BottomZero Resource
	 */
	public BottomZeroResource(final String name, final String description, final int startValue) {
		super(name, description, startValue);
	}
	/**
	 * Constructor with a default starting valueS
	 * @param name: the name of the Bottomless Resource
	 * @param description: description of the Bottomless Resource
	 */
	public BottomZeroResource(final String name, final String description) {
		super(name, description, 0);
	}

	/**
	 * @Override
	 * This kind of resource can't go below zero
	 * @param quantity: the quantity to be decreased
	 * @return	true: if you can afford to decrease this resource
	 * 			false: if the resource if you can't afford to decrease
	 */
	public boolean canBeDecreased(int quantity) {
		return super.value >= quantity;
	}
}
