package cj.examples.procoding.ecm.chip1.extension;

import cj.studio.ecm.annotation.CjService;

/**
 * Demonstrates the mechanism of this service in the current assembly (as a parent) being referenced by downstream assemblies (as children).
 *
 * Note: This service must be declared as an external service (`isExoteric = true`) to be referenced by child assemblies.
 */
@CjService(name = "extensionService",isExoteric = true)
public class ExtensionService {
}
