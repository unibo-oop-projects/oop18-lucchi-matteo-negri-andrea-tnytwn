package model.resources;

/**
 * This class implements a type of resource with a value that can't go below zero.
 */
public class BottomZeroResource extends ResourceImpl {
     /**
     * Full Constructor.
     * @param name
     * the name of the BottomZero Resource.
     * @param description
     * description of the BottomZero Resource.
     * @param startValue
     * starting value of the BottomZero Resource.
     */
     public BottomZeroResource(final ResourceType name, final String description, final int startValue) {
         super(name, description, startValue, true); /* superclass ImplResource Constructor will use the boolean for checking startValue*/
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
