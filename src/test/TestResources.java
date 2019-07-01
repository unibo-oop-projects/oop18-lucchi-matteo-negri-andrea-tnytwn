package test;

import model.resources.Resource;
import model.resources.ResourceImpl;
import model.resources.ResourceType;
import static org.junit.Assert.fail;

import org.junit.Test;

/**
 *
 */
public class TestResources {

    /**
     * Test the creation of a new Resource with the right parameters.
     */
    @SuppressWarnings("unused")
    @Test public void testResourceCreationOK() {
        try {
                Resource res = new ResourceImpl(ResourceType.ENERGY, 0);
                res = new ResourceImpl(ResourceType.ENERGY, 1);
                res = new ResourceImpl(ResourceType.MONEY, 0);
                res = new ResourceImpl(ResourceType.MONEY, 1);
                res = new ResourceImpl(ResourceType.MONEY, -1);
                res = new ResourceImpl(ResourceType.PEOPLE, 0);
                res = new ResourceImpl(ResourceType.PEOPLE, 1);
                res = new ResourceImpl(ResourceType.WATER, 0);
                res = new ResourceImpl(ResourceType.WATER, 1);
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
}
