package test;

import model.resources.Resource;
import model.resources.ResourceImpl;
import model.resources.ResourceType;
<<<<<<< HEAD

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
=======
import model.welfare.Welfare;
import model.welfare.WelfareImpl;
import model.welfare.WelfareParameter;
import model.welfare.WelfareStatus;

>>>>>>> 20cafc33b860825ebb1d4c86afcd4e76484d7594
import static org.junit.Assert.fail;

import org.junit.Assert;
import org.junit.Test;

/**
 * This class is used for testing the Resource model.
 */
@SuppressWarnings("unused")
public class TestResources {

    /**
     * Test the creation of a new Resource with the right parameters.
     */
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
<<<<<<< HEAD

    /**
     * Test the non-creation of a new Energy Resource.
     */
    @Test(expected = IllegalArgumentException.class) public void testEnergyCreationNO() {
       Resource res = new ResourceImpl(ResourceType.ENERGY, -1);
       res = null;
    }

    /**
     * Test the non-creation of a new People Resource.
     */
    @Test(expected = IllegalArgumentException.class) public void testPeopleCreationNO() {
       Resource res = new ResourceImpl(ResourceType.PEOPLE, -1);
       res = null;
    }

    /**
     * Test the non-creation of a new Water Resource.
     */
    @Test(expected = IllegalArgumentException.class) public void testWaterCreationNO() {
       Resource res = new ResourceImpl(ResourceType.WATER, -1);
       res = null;
    }

    /**
     * Test the Operations on an Energy Resource.
     */
    @Test(expected = IllegalArgumentException.class) public void testEnergyOperations() {
       final Resource res = new ResourceImpl(ResourceType.ENERGY, 100);
       assertTrue(res.canBeDecreased(90));
       assertTrue(res.canBeDecreased(100));
       assertFalse(res.canBeDecreased(res.getValue() + 1));
       res.decrease(res.getValue());
       assertEquals(res.getValue(), 0);
       res.add(10);
       assertEquals(res.getValue(), 10);
       res.decrease(100);
    }

    /**
     * Test the Operations on a Money Resource.
     */
    @Test public void testMoneyOperations() {
       final Resource res = new ResourceImpl(ResourceType.MONEY, 100);
       assertTrue(res.canBeDecreased(90));
       assertTrue(res.canBeDecreased(100));
       assertTrue(res.canBeDecreased(res.getValue() + 1));
       res.decrease(res.getValue());
       assertEquals(res.getValue(), 0);
       res.add(1);
       assertEquals(res.getValue(), 1);
       res.decrease(2);
       assertEquals(res.getValue(), -1);
    }

    /**
     * Test the Operations on a People Resource.
     */
    @Test(expected = IllegalArgumentException.class) public void testPeopleOperations() {
       final Resource res = new ResourceImpl(ResourceType.PEOPLE, 100);
       assertTrue(res.canBeDecreased(90));
       assertTrue(res.canBeDecreased(100));
       assertFalse(res.canBeDecreased(res.getValue() + 1));
       res.decrease(res.getValue());
       assertEquals(res.getValue(), 0);
       res.add(10);
       assertEquals(res.getValue(), 10);
       res.decrease(100);
    }

    /**
     * Test the Operations on an Water Resource.
     */
    @Test(expected = IllegalArgumentException.class) public void testWaterOperations() {
       final Resource res = new ResourceImpl(ResourceType.ENERGY, 100);
       assertTrue(res.canBeDecreased(90));
       assertTrue(res.canBeDecreased(100));
       assertFalse(res.canBeDecreased(res.getValue() + 1));
       res.decrease(res.getValue());
       assertEquals(res.getValue(), 0);
       res.add(10);
       assertEquals(res.getValue(), 10);
       res.decrease(100);
=======
    /**
     * Test the livable condition.
     */
    @SuppressWarnings("unused")
    @Test public void testLivableWelfareConditionOK() {
        try {
                Welfare res = new WelfareImpl();
                Assert.assertFalse(res.livable());
                res.setParameter(WelfareParameter.WATER_COVERAGE, true);
                res.setParameter(WelfareParameter.POLLUTION, false);
                res.setParameter(WelfareParameter.ELECTRIC_COVERAGE, true);
                Assert.assertTrue(res.livable());
                res.setParameter(WelfareParameter.WATER_COVERAGE, false);
                Assert.assertFalse(res.livable());
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
    /**
     * Test the status of welfare.
     */
    @SuppressWarnings("unused")
    @Test public void testStatusWelfareConditionOK() {
        try {
                Welfare res = new WelfareImpl();
                Assert.assertFalse(res.livable());
                res.setParameter(WelfareParameter.WATER_COVERAGE, true);
                res.setParameter(WelfareParameter.POLLUTION, false);
                res.setParameter(WelfareParameter.ELECTRIC_COVERAGE, true);
                Assert.assertTrue(res.livable());
                Assert.assertEquals(WelfareStatus.SUFFICIENT, res.getStatus());
        } catch (Exception e) {
            fail(e.getMessage());
        }
>>>>>>> 20cafc33b860825ebb1d4c86afcd4e76484d7594
    }
}
