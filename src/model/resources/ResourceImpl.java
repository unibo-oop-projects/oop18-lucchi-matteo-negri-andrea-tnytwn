package model.resources;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *This Class implements the common methods for all kind of resources.
 */
public class ResourceImpl implements Resource {
    /**
     *The type of resource.
     */
     private ResourceType type;
     /**
     * The current quantity of the resource.
     */
     private SimpleIntegerProperty value;

     /**
      * Full Constructor with controls on name and description.
      * @param type
      *         The type of resource to be created.
      * @param startValue
      *         The initial value of this Resource.
      */
     public ResourceImpl(final ResourceType type, final int startValue) {
         if (type.isBottom() && startValue < 0) {
             throw new IllegalArgumentException("name, description or startValue aren't acceptable values");
         } else {
             this.type = type;
             this.value = new SimpleIntegerProperty(startValue);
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
         return new SimpleStringProperty(this.type.getName()).get();
     }

     /**
     * @return the description
     */
     public String getDescription() {
         return new SimpleStringProperty(this.type.getDescription()).get();
     }

     /**
     * @return the value
     */
     public int getValue() {
         return this.value.get();
     }

     /**
     * @param set the value
     */
     private void setValue(final int value) {
         this.value = new SimpleIntegerProperty(value);
     }

     /**
     * @Override
     * @return the string with all the informations
     */
     public String toString() {
         return this.type.getName() + "/n" + this.type.getDescription() + "/n" + "Current Value: " + this.value; 
     }

    /**
     * @Override
     * This method let you know that a certain quantity can be decreased from the actual value of the resource.
     * @param quantity
     *          The quantity that has to be decreased.
     * @return true
     *          If the quantity can be decreased.
     *         false
     *          If there aren't enough resources.
     */
    public boolean canBeDecreased(final int quantity) {
        return !(this.type.isBottom() && this.value.get() < quantity);
    }
}
