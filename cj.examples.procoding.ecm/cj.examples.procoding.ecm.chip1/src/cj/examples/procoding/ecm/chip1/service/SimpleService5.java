package cj.examples.procoding.ecm.chip1.service;

import cj.studio.ecm.CJSystem;
import cj.studio.ecm.IServiceAfter;
import cj.studio.ecm.IServiceSite;
import cj.studio.ecm.annotation.CjService;
import cj.studio.ecm.annotation.CjServiceSite;

/**
 * Demonstrates the functionality of accessing a service site within the chip.
 * The service container's services can be accessed directly via the site.
 *
 * <p>There are two methods:</p>
 * <ol>
 *   <li>Using the {@code @CjServiceSite} annotation on a property.</li>
 *   <li>Implementing the {@code IServiceAfter} interface to obtain the site.</li>
 * </ol>
 *
 * <p><b>Note:</b></p>
 * <ul>
 *   <li>Method 1 introduces code intrusion as it declares the site as a property.</li>
 *   <li>Method 2 is non-intrusive and avoids this issue.</li>
 * </ul>
 */
@CjService
public class SimpleService5 implements IServiceAfter {
    @CjServiceSite
    IServiceSite site;

    @Override
    public void onAfter(IServiceSite site) {
        Object service3 = site.getService("simpleService3");
        CJSystem.logging().info("This is the service obtained through ServiceSite during the onAfter event of SimpleService5. the service3 is["+service3+"]");
    }
}
