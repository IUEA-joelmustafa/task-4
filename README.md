# Task 4: Menus & Panels

This project demonstrates a Java Swing application using menus, panels, and a `CardLayout` for navigation.

## Recent Changes

### 1. Renamed Project Directory
The project directory has been renamed from `untitled` to `menus-and-panels` to better reflect its purpose and content.

### 2. Migration to Maven
We shifted from a plain Java project structure to a standard Maven-based architecture. 
- **Why?** Maven makes it extremely easy to manage external libraries (dependencies) and standardizes the build process. Instead of manually downloading JAR files for things like testing frameworks, Maven handles this automatically through a `pom.xml` configuration file. It also establishes a standardized directory layout (`src/main/java` and `src/test/java`), making it easier for other developers to understand and contribute to the project.

### 3. Unit Testing and Build Tools
We implemented automated unit testing and a structured build process using standard Java industry tools.

#### Tools Used
1. **JUnit 5 (Jupiter)**: The most widely used testing framework for Java applications.
   - **Why?** JUnit 5 provides powerful annotations (like `@Test`) and assertions (`assertEquals`, `assertTrue`) that make it simple to verify our code behaves correctly. It allows us to automate our UI validation instead of manually clicking through the app every time a change is made. Having tests makes refactoring safer, as any unintended side-effects will immediately cause the test to fail.
2. **Apache Maven**: A build automation and dependency management tool.
   - **Why?** Maven securely and automatically downloads necessary external libraries (like JUnit 5) so we don't have to manually find, download, and configure `.jar` files. It also establishes a standard project directory (`src/main/java` and `src/test/java`), making the project instantly understandable to any other Java developer.

#### Tests Performed
We wrote two main test classes located in `src/test/java/` to verify the application's user interface logic without needing to launch the visual app manually:

1. **`MultiPanelsTest.java`**:
   - `testCreateHomePanel()`: Verifies the home screen is established using `BorderLayout`, correctly uses a `LIGHT_GRAY` background color, and successfully embeds exactly 1 component (the welcome label).
   - `testCreateSettingPanel()`: Verifies that the settings grid successfully constructs a `GridLayout` with exactly 3 rows and 2 columns, and asserts all 6 components (the username/password fields and the notification checkbox) are present.
   - `testCreateAboutPanel()`: Ensures the Help/About view employs a white background and tests that the instructions `JTextArea` is specifically locked into read-only mode so users cannot accidentally edit the text.

2. **`SwingMultiPanelAppTest.java`**:
   - `testCreateBorderFrame()`: Validates your app frame directly sets up its default close behavior and bounds (600x400). Secondly, it verifies the custom `JMenuBar` successfully constructs 3 menus. Finally, it ensures the `CardLayout` effectively registers the 3 unique navigational panel cards.

## How to Build and Run Tests

Make sure you have [Apache Maven](https://maven.apache.org/) installed together with Java 17 (or newer).

To run the unit tests from the terminal:
```bash
cd menus-and-panels
mvn clean test
```

To compile the application without running tests:
```bash
cd menus-and-panels
mvn clean compile
```
