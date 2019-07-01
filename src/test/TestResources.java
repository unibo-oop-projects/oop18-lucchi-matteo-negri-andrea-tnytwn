package test;

import model.resources.Resource;
import model.resources.ResourceImpl;
import model.resources.ResourceType;
import model.welfare.Welfare;
import model.welfare.WelfareImpl;
import model.welfare.WelfareParameter;
import model.welfare.WelfareStatus;

import static org.junit.Assert.fail;

import org.junit.Assert;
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
    }
}
