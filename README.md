# Modern Look and Feel

Give Java Swing apps an updated look for 2026.

A light and dark theme is provided. If no theme is selected then light will be used.

Ways to use it:

```java
try {
    UIManager.setLookAndFeel(new ModerLookAndFeel());
} catch (Exception e) {
    e.printStackTrace();
}
```

```java
try {
    UIManager.setLookAndFeel(new ModerLookAndFeel(ModerLookAndFeel.Theme.DARK));
} catch (Exception e) {
    e.printStackTrace();
}
```

```java
ModernLookAndFeel.install(ModernLookAndFeel.Theme.LIGHT);
```

The Inter font is used in this project. You can find it at [https://rsms.me/inter/](https://rsms.me/inter/)
Inter uses the OFL-1.1 license. The license file is include in this repository or you can read it on [GitHub](https://github.com/rsms/inter/blob/master/LICENSE.txt).

You can include it in your project with Maven.

```xml
        <dependency>
            <groupId>io.github.markbernard</groupId>
            <artifactId>modernlookandfeel</artifactId>
            <version>1.0.0</version>
        </dependency>
```