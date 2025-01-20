package cj.examples.procoding.ecm.chip1.extension;

import cj.studio.ecm.annotation.CjService;
/**
 * Demonstrates the mechanism of external types.
 */
@CjService(name = "myExotericalOnChip1Service",isExoteric = true)
public class MyExotericalOnChip1Service implements IMyExotericalType{
    @Override
    public String test(String name) {
        return String.format("MyExotericalOnChip1Service Say hello %s!", name);
    }
}
