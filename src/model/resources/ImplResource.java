package model.resources;

/**
 *This Abstract Class implements the common methods for all kind of resources.
 */
public abstract class ImplResource implements Resource {
    /**
     *The name of the resource.
     */
     private final String name;
     /**
     * A simple description of the resource.
     */
     private final String description;
     /**
     * The current quantity of the resource.
     */
     private int value;

     /**
     * ImplResource full constructor.
     * @param name
     * the name of the resource.
     * @param description
     * a simple description of the resource.
     * @param startValue
     * the initial quantity of the new Resource.
     */
     public ImplResource(final String name, final String description, final int startValue) {
         if (!name.isEmpty() && !description.isEmpty()) {
             this.name = name;
             this.description = description;
             this.setValue(startValue);
         } else {
             throw new IllegalArgumentException("Name or Description are not valid");
         }
     }

     /**
     * ImplResource constructor with a default startValue.
     * @param name
     * the name of the resource.
     * @param description
     * a simple description of the resource.
     */
     public ImplResource(final String name, final String description) {
         this(name, description, 0);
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
