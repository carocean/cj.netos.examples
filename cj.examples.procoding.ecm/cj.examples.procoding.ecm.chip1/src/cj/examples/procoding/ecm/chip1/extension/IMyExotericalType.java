package cj.examples.procoding.ecm.chip1.extension;

import cj.studio.ecm.annotation.CjExotericalType;

/**
 * Declares an external type that can be depended on or implemented by downstream assemblies.
 *
 * Services can be accessed using the specified type name or by searching for implementations
 * in downstream assemblies.
 *
 * Note: Dependency relationships must be explicitly specified using the assembly's `dependency` method.
 */
@CjExotericalType(typeName = "myExotericalType")
public interface IMyExotericalType {
    String test(String name);
}