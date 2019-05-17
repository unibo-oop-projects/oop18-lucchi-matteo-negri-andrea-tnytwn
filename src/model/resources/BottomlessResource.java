package model.resources;

/**
 * This class implements a type of resource with a value that can go below zero.
 */
public class BottomlessResource extends ImplResource {

     /**
     * Full Constructor.
     * @param name
     * the name of the Bottomless Resource.
     * @param description
     * description of the Bottomless Resource.
     * @param startValue
     * starting value of the Bottomless Resource.
     */
     public BottomlessResource(final String name, final String description, final int startValue) {
         super(name, description, startValue);
     }

     /**
     * Constructor with a default starting valueS.
     * @param name
     * the name of the Bottomless Resource
     * @param description
     * description of the Bottomless Resource
     */
     public BottomlessResource(final String name, final String description) {
         super(name, description, 0);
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
