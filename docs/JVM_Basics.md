# JVM Basics

## What is JDK, JRE, and JVM?

**JDK (Java Development Kit)** is the full development package. It includes everything you need to write, compile, and run Java programs — the compiler (`javac`), debugger, libraries, and the JRE itself. As a developer, this is what you install.

**JRE (Java Runtime Environment)** is a subset of the JDK. It contains only what's needed to *run* Java programs — the JVM plus the standard class libraries. End users who just want to run a Java application (without writing code) only need the JRE.

**JVM (Java Virtual Machine)** is the engine that actually executes Java programs. It reads the compiled bytecode and translates it into machine-specific instructions at runtime. The JVM is platform-specific (there's a different JVM for Windows, macOS, Linux), but it runs the same bytecode on all of them.

The relationship: **JDK contains JRE, and JRE contains JVM.**

```
JDK
├── javac (compiler)
├── debugger, tools
└── JRE
    ├── Standard Libraries (java.lang, java.util, etc.)
    └── JVM (executes bytecode)
```

## What is Bytecode?

When you compile a `.java` file using `javac`, the compiler does NOT produce machine code (like C/C++ would). Instead, it produces **bytecode** — a platform-independent intermediate representation stored in `.class` files.

Bytecode is a set of instructions designed for the JVM, not for any specific CPU. The JVM then interprets or JIT-compiles (Just-In-Time) this bytecode into native machine code at runtime.

Example:
```
HelloWorld.java  --[javac]-->  HelloWorld.class (bytecode)  --[JVM]-->  runs on your OS
```

## What Does "Write Once, Run Anywhere" Mean?

This is Java's core promise. Because the compiler produces platform-independent bytecode (not native machine code), the same `.class` file can run on any machine that has a JVM installed — Windows, macOS, Linux, or any other supported platform.

You write your code once and compile it once. The resulting bytecode runs anywhere a JVM exists. The JVM handles the translation from bytecode to whatever the local operating system and hardware require. This is fundamentally different from languages like C, where you must recompile your source code separately for each target platform.
