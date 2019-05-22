package model.resources;

/**
 *This Abstract Class implements the common methods for all kind of resources.
 */
public abstract class ResourceImpl implements Resource {
    /**
     *The name of the resource.
     */
     private ResourceType name;
     /**
     * A simple description of the resource.
     */
     private String description;
     /**
     * The current quantity of the resource.
     */
     private int value;

     /**
      * Full Constructor with controls on name and description.
      * @param name
      * The name of the Resource.
      * @param description
      * A description of the Resource.
      * @param startValue
      * The initial value of this Resource.
      * @param bottom
      * Indicates if the Resource is BottomlessResource or BottomZeroResource.
      */
     protected ResourceImpl(final ResourceType name, final String description, final int startValue, final boolean bottom) {
         if (description.isEmpty() || (bottom && startValue < 0)) {
             throw new IllegalArgumentException("name, description or startValue aren't acceptable values");
         } else {
             this.name = name;
             this.description = description;
             this.value = startValue;
         }
     }

     /**
     * Adds the required quantity of resource.
     * @param quantity
     * the quantity of resource to be added.
     */
     public void add(final int quantity) {
         this.setValue(this.getValue() + quantity);
     }

     /**
     * If possible uses the required quantity of resource.
     * This method uses the Template Method Pattern.
     * @param quantity
     * Is the amount of resource that needs to be decreased.
     */
     public void decrease(final int quantity) {
         if (this.canBeDecreased(quantity)) {
             this.setValue(this.getValue() - quantity);
         } else {
             throw new IllegalArgumentException("The value cannot be decreased this much");
         }
     }

     /**
     * @return the name
     */
     public String getName() {
         return this.name.toString();
     }

     /**
     * @return the description
     */
     public String getDescription() {
         return this.description;
     }

     /**
     * @return the value
     */
     public int getValue() {
         return this.value;
     }

     /**
     * @param set the value
     */
     private void setValue(final int value) {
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
