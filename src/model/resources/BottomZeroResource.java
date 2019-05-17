package model.resources;

/**
 * This class implements a type of resource with a value that can't go below zero.
 */
public class BottomZeroResource extends ImplResource {

     /**
     * Full Constructor.
     * @param name
     * the name of the BottomZero Resource.
     * @param description
     * description of the BottomZero Resource.
     * @param startValue
     * starting value of the BottomZero Resource.
     */
     public BottomZeroResource(final String name, final String description, final int startValue) {
         /*if (startValue >= 0) {*/
             super(name, description, startValue);
         /*} else {
             throw new IllegalArgumentException("Name or Description are not valid");
         }*/
     }

     /**
     * Constructor with a default starting valueS.
     * @param name
     * the name of the Bottomless Resource.
     * @param description
     * description of the Bottomless Resource
     */
     public BottomZeroResource(final String name, final String description) {
         this(name, description, 0);
     }

     /**
     * @Override
     * This kind of resource can't go below zero.
     * @param quantity
     * the quantity to be decreased.
     * @return true if you can afford to decrease this resource. false if you can't.
     */
     public boolean canBeDecreased(final int quantity) {
         return super.getValue() >= quantity;
     }

}
