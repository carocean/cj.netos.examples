
# JSON Data Structure for Service Definition

## Top-Level Structure
```json
{
  "serviceId": "string",                  // Unique identifier for the service
  "class": "fully.qualified.ClassName",  // Fully qualified class name of the service
  "scope": "singleton|prototype",        // Service scope
  "constructor": "constructorName",      // Name of the constructor
  "description": "string",               // Description of the service
  "isExoteric": true,                    // Whether the service is externally accessible
  "properties": [                        // List of service properties
    {
      "name": "propertyName",            // Name of the property
      "value": "propertyValue",          // Value of the property
      "parser": "parserType",            // Parser type for the property value
      "refByName": "serviceName",        // Reference another service by name
      "refByType": "fully.qualified.ClassName", // Reference another service by type
      "refByMethod": "methodName",       // Reference another service by method
      "refByBridge": {                   // Configuration for bridge reference
        "useBridge": "normal|forbidden", // Bridge usage mode
        "joinpoint": {                   // Configuration for the bridge joinpoint
          "aspects": "aspectName"        // Aspect name
        }
      },
      "invertInjection": true,           // Whether reverse injection is enabled
      "serviceSite": true                // Whether to inject the service site
    }
  ],
  "methods": [                           // List of service methods
    {
      "alias": "methodAlias",            // Alias for the method
      "bind": "methodName",              // Method binding name
      "callMode": "both|async|sync",     // Call mode for the method
      "argTypes": "paramType1,paramType2", // List of parameter types (comma-separated)
      "args": [                          // List of method arguments
        {
          "value": "literalValue",       // Argument value
          "ref": "serviceId"             // Reference to a service ID
        }
      ],
      "result": {                        // Description of the method's return value
        "byDefinitionId": "serviceId",   // Service ID for the return value
        "byDefinitionType": "fully.qualified.ClassName" // Class type for the return value
      }
    }
  ],
  "bridge": {                            // Configuration for the service bridge
    "aspects": "aspectName",             // Aspect name
    "isValid": true                      // Whether the bridge is enabled
  }
}
```

---

## Field Descriptions

### Top-Level Fields
- **`serviceId`**: The unique identifier for the service (string).
- **`class`**: Fully qualified class name of the service (string).
- **`scope`**: The scope of the service, either `singleton` or `prototype`.
- **`constructor`**: Name of the constructor for the service (string).
- **`description`**: Description of the service (string).
- **`isExoteric`**: Whether the service is externally accessible (boolean).

---

### `properties`: List of Service Properties
- Each property can include:
  - **`name`**: Name of the property (string).
  - **`value`**: Value of the property (string).
  - **`parser`**: Parser type for the property value (string).
  - **`refByName`**: Reference another service by name (string).
  - **`refByType`**: Reference another service by type (string).
  - **`refByMethod`**: Reference another service by method (string).
  - **`refByBridge`**: Configuration for bridge reference.
    - **`useBridge`**: Whether to use the bridge, values: `normal` or `forbidden` (string).
    - **`joinpoint`**: Configuration for the bridge joinpoint.
      - **`aspects`**: Aspect name (string).
  - **`invertInjection`**: Whether reverse injection is enabled (boolean).
  - **`serviceSite`**: Whether to inject the service site (boolean).

---

### `methods`: List of Service Methods
- Each method can include:
  - **`alias`**: Alias for the method (string).
  - **`bind`**: Binding name for the method (string).
  - **`callMode`**: Call mode for the method, values: `both`, `sync`, or `async` (string).
  - **`argTypes`**: Comma-separated list of parameter types (string).
  - **`args`**: List of method arguments.
    - **`value`**: Literal value of the argument (string).
    - **`ref`**: Reference to another service ID (string).
  - **`result`**: Description of the method's return value.
    - **`byDefinitionId`**: Service ID for the return value (string).
    - **`byDefinitionType`**: Class type for the return value (string).

---

### `bridge`: Service Bridge Configuration
- **`aspects`**: Name of the aspects for the bridge (string).
- **`isValid`**: Whether the bridge is valid or enabled (boolean).

---

## Example JSON

```json
{
  "serviceId": "exampleService",
  "class": "com.example.Service",
  "scope": "singleton",
  "constructor": "defaultConstructor",
  "description": "This is an example service",
  "isExoteric": true,
  "properties": [
    {
      "name": "exampleProperty",
      "value": "exampleValue",
      "parser": "cj.basic",
      "invertInjection": true,
      "serviceSite": false
    },
    {
      "name": "refProperty",
      "refByName": "refService",
      "refByBridge": {
        "useBridge": "normal",
        "joinpoint": {
          "aspects": "loggingAspect"
        }
      }
    }
  ],
  "methods": [
    {
      "alias": "executeTask",
      "bind": "execute",
      "callMode": "both",
      "argTypes": "java.lang.String,int",
      "args": [
        {
          "ref": "anotherService"
        },
        {
          "value": "42"
        }
      ],
      "result": {
        "byDefinitionId": "resultService",
        "byDefinitionType": "com.example.ResultType"
      }
    }
  ],
  "bridge": {
    "aspects": "loggingAspect",
    "isValid": true
  }
}
```
