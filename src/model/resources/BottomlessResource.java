package model.resources;

/**
 * This class implements a type of resource with a value that can go below zero.
 */
public class BottomlessResource extends ResourceImpl {

     /**
     * Full Constructor.
     * @param name
     * the name of the Bottomless Resource.
     * @param description
     * description of the Bottomless Resource.
     * @param startValue
     * starting value of the Bottomless Resource.
     */
     public BottomlessResource(final ResourceType name, final String description, final int startValue) {
         super(name, description, startValue, false); /* superclass ImplResource Constructor will use the boolean for checking startValue*/
     }

     /**
     * @Override
     * Being a bottomless resource the method always returns true.
     * @param quantity
     * the quantity to be decreased.
     * @return always true
     */
     public boolean canBeDecreased(final int quantity) {
         return true;
     }
}
