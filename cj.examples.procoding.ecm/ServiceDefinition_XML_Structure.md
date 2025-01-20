
# XML Data Structure for Service Definition

## XML Structure
```xml
<service id="serviceId" class="fully.qualified.ClassName" scope="singleton|prototype" constructor="constructorName" isExoteric="true|false">
    <!-- Service Properties -->
    <property name="propertyName">
        <!-- Value Injection -->
        <value parser="parserType">propertyValue</value>

        <!-- Reference Injection -->
        <ref byName="serviceName" byType="fully.qualified.ClassName" byMethod="methodName" useBridge="normal|forbidden">
            <!-- Bridge Joinpoint -->
            <joinpoint aspects="aspectName"/>
        </ref>

        <!-- Reverse Injection -->
        <invertInjection isForce="true|false"/>

        <!-- Service Site Injection -->
        <serviceSite/>
    </property>

    <!-- Service Methods -->
    <method alias="methodAlias" bind="methodName" callMode="both|sync|async" argTypes="type1,type2">
        <!-- Method Arguments -->
        <arg ref="serviceId" value="argumentValue"/>
        
        <!-- Method Result -->
        <result byDefinitionId="serviceId" byDefinitionType="fully.qualified.ClassName"/>
    </method>

    <!-- Bridge Configuration -->
    <bridge aspects="aspectName" isValid="true|false"/>
</service>
```

---

## Field Descriptions

### `<service>`: Root Element
- **Attributes**:
  - `id`: Unique identifier for the service.
  - `class`: Fully qualified class name of the service.
  - `scope`: Service scope, either `singleton` or `prototype`.
  - `constructor`: Name of the constructor method (optional).
  - `isExoteric`: Whether the service is externally accessible (`true` or `false`).

---

### `<property>`: Service Properties
- **Attributes**:
  - `name`: The name of the property.

- **Child Elements**:
  - `<value>`: Specifies a literal value for the property.
    - **Attributes**:
      - `parser`: Specifies the parser type (default: `cj.basic`).
  - `<ref>`: References another service.
    - **Attributes**:
      - `byName`: Reference by service name.
      - `byType`: Reference by service type.
      - `byMethod`: Reference by a specific method.
      - `useBridge`: Specifies bridge usage mode (`normal` or `forbidden`).
    - **Child Elements**:
      - `<joinpoint>`: Specifies bridge joinpoints.
        - **Attributes**:
          - `aspects`: Name of the aspects.
  - `<invertInjection>`: Enables reverse injection.
    - **Attributes**:
      - `isForce`: Specifies if reverse injection is mandatory.
  - `<serviceSite>`: Injects a reference to the service site.

---

### `<method>`: Service Methods
- **Attributes**:
  - `alias`: Alias for the method.
  - `bind`: Method name to bind (default: `<init>` for constructors).
  - `callMode`: Specifies the call mode (`both`, `sync`, or `async`).
  - `argTypes`: Comma-separated list of parameter types.

- **Child Elements**:
  - `<arg>`: Defines method arguments.
    - **Attributes**:
      - `ref`: Reference to another service.
      - `value`: Literal value for the argument.
  - `<result>`: Specifies the method's return value.
    - **Attributes**:
      - `byDefinitionId`: Service ID of the return value.
      - `byDefinitionType`: Class type of the return value.

---

### `<bridge>`: Service Bridging
- **Attributes**:
  - `aspects`: Specifies the aspects for the bridge.
  - `isValid`: Whether the bridge is valid (`true` or `false`).

---

## Example XML

```xml
<service id="exampleService" class="com.example.Service" scope="singleton" constructor="defaultConstructor" isExoteric="true">
    <!-- Service Properties -->
    <property name="exampleProperty">
        <value parser="cj.basic">exampleValue</value>
    </property>
    <property name="refProperty">
        <ref byName="refService" useBridge="normal">
            <joinpoint aspects="loggingAspect"/>
        </ref>
    </property>

    <!-- Service Methods -->
    <method alias="executeTask" bind="execute" callMode="both" argTypes="java.lang.String,int">
        <arg ref="anotherService"/>
        <arg value="42"/>
        <result byDefinitionId="resultService" byDefinitionType="com.example.Result"/>
    </method>

    <!-- Bridge Configuration -->
    <bridge aspects="loggingAspect" isValid="true"/>
</service>
```
