# bytepack-java

The Java implementation of the [BytePack](https://github.com/nikitaforsh/bytepack) project. It stores and retrieves fixed-width values in a single Java `long` backing field.

> **MVP:** This implementation currently provides basic fixed-width integer packing for Java. Some features from the Python BytePack repository are not implemented yet.

## Features

- Create packed data from a `double[]` or `List<Double>`
- Read values with `get(int index)`
- Replace values with `set(int index, double value)`
- Append values with `append(double value)`
- Get the number of packed values with `size()`
- Java 8-compatible implementation with no runtime dependencies

## Relationship to BytePack

This repository mirrors the core concept of the Python [BytePack](https://github.com/nikitaforsh/bytepack) library: fixed-width bit packing in a single integer. The Java API is adapted to Java conventions and currently exposes `BytePack` from the `org.nikitaforsh.utils.bytepack.core` package.

The Python repository also includes `QuantedBP` for decimal fixed-point values. The Java repository currently contains an empty `QuantedBP` class and does not implement decimal quantization yet.

## Requirements

- Java 8 or newer
- Gradle or Maven

## Installation

This project is published through [JitPack](https://jitpack.io).

### Gradle (Groovy)

```groovy
repositories {
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.nikitaforsh:bytepack-java:v0.1.0'
}
```

### Gradle (Kotlin)

```kotlin
repositories {
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.nikitaforsh:bytepack-java:v0.1.0")
}
```

### Maven

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.nikitaforsh</groupId>
    <artifactId>bytepack-java</artifactId>
    <version>v0.1.0</version>
</dependency>
```

## Quick start

```java
import org.nikitaforsh.utils.bytepack.core.BytePack;

double[] values = {0, 1, 2, 3};
BytePack packed = new BytePack(values, 8);

double first = packed.get(0);
int size = packed.size();

packed.set(1, 10);
packed.append(4);

System.out.println(packed.get(1)); // 10.0
System.out.println(packed.get(4)); // 4.0
System.out.println(packed.size()); // 5
```

You can also create a BytePack from a list:

```java
import java.util.Arrays;
import java.util.List;

List<Double> values = Arrays.asList(1.0, 2.0, 3.0);
BytePack packed = new BytePack(values, 8);
```

## API

### Constructor

```java
BytePack(List<Double> data, int nBit)
BytePack(double[] data, int nBit)
```

`nBit` is the number of bits allocated to each value.

### Methods

| Method | Description |
| --- | --- |
| `double get(int index)` | Returns the value at `index`. |
| `void set(int index, double value)` | Replaces the value at `index`. |
| `void append(double value)` | Adds a value to the end of the packed sequence. |
| `int size()` | Returns the number of packed values. |

Values are cast to `long` when inserted. Consequently, decimal fractions are discarded and should not be expected to round-trip.

## Usage notes

- Each stored value must fit within the selected `nBit` width.
- The internal backing value is a Java `long`, so `nBit * numberOfValues` must remain within 64 bits.
- `get` throws `ArrayIndexOutOfBoundsException` for indexes greater than or equal to `size()`.
- This is an MVP implementation and does not validate every packing boundary.

## Build

```bash
./gradlew build
```

## Test

```bash
./gradlew test
```
