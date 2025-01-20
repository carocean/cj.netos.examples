package cj.examples.procoding.ecm.chip2;

import cj.examples.procoding.ecm.chip1.extension.IMyExotericalType;
import cj.studio.ecm.annotation.CjService;

/*
 * Demonstrates how ECM uses external types to implement an extension point in chip1.
 *
 * Note: The service must be declared as an open service (`isExoteric = true`) for it to be discoverable by the parent assembly.
 */
@CjService(name = "myExotericalOnChip2Service", isExoteric = true)
public class MyExotericalOnChip2Service implements IMyExotericalType {
    @Override
    public String test(String name) {
        return String.format("MyExotericalOnChip2Service Say hello %s!", name);
    }
}
