# Setup Instructions

## JDK Version Used

- **JDK 21** (LTS release)
- Verify installation: `java --version` and `javac --version`

## Installation Steps

### macOS

1. Download JDK 21 from [Oracle](https://www.oracle.com/java/technologies/downloads/) or install via Homebrew:
   ```bash
   brew install openjdk@21
   ```
2. Set JAVA_HOME in your shell profile (~/.zshrc):
   ```bash
   export JAVA_HOME=$(/usr/libexec/java_home -v 21)
   export PATH="$JAVA_HOME/bin:$PATH"
   ```
3. Reload your terminal: `source ~/.zshrc`

### Windows

1. Download JDK 21 installer from [Oracle](https://www.oracle.com/java/technologies/downloads/)
2. Run the installer and follow the prompts
3. Set environment variables:
   - Add `JAVA_HOME` pointing to your JDK installation folder (e.g., `C:\Program Files\Java\jdk-21`)
   - Add `%JAVA_HOME%\bin` to your system `PATH`
4. Open a new Command Prompt and verify: `java --version`

## Verifying the Installation — Hello World

1. Create a file named `HelloWorld.java`:
   ```java
   public class HelloWorld {
       public static void main(String[] args) {
           System.out.println("Hello, World!");
       }
   }
   ```

2. Compile it:
   ```bash
   javac HelloWorld.java
   ```
   This produces a `HelloWorld.class` file (bytecode).

3. Run it:
   ```bash
   java HelloWorld
   ```
   Output: `Hello, World!`

If you see the output above, your JDK is correctly installed and configured.

## IDE Setup (IntelliJ IDEA)

1. Open IntelliJ IDEA and select "Open" -> navigate to the LearnTrack project folder
2. IntelliJ should detect the `pom.xml` and configure the project automatically
3. Set Project SDK to JDK 21: File -> Project Structure -> Project -> SDK
4. Run `Main.java` by clicking the green play button in the gutter
