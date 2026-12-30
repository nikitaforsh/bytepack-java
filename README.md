# bytepack-java

A compact Java library for storing and retrieving a fixed-width sequence of values packed into a `long`.

> **MVP:** BytePack currently converts values to `long` and stores them using the requested number of bits per value.

## Features

- Construct packed data from a `double[]` or `List<Double>`
- Read, replace, and append values by index
- Pack values without external dependencies
- Java 8-compatible library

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
