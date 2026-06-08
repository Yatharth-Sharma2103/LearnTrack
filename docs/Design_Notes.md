# Design Notes

## Why ArrayList Instead of Array?

We chose `ArrayList` over plain arrays for storing Students, Courses, and Enrollments because:

1. **Dynamic sizing** — Arrays have a fixed length set at creation. Since we don't know upfront how many students or courses will be added during a session, we'd need to manually resize arrays (create a new larger array, copy elements). `ArrayList` handles this automatically.

2. **Built-in methods** — `ArrayList` provides `add()`, `remove()`, `get()`, `size()`, and iteration support out of the box. With arrays, we'd have to track the current count manually and write our own logic for insertion and deletion.

3. **Type safety with generics** — In our repositories we declare `List<Student> students = new ArrayList<>()`. The generic type `<Student>` ensures only Student objects can be added to the list. No accidental mixing of types, and no casting needed when retrieving elements. We declare the variable as `List<Student>` (the interface) rather than `ArrayList<Student>` (the implementation) .

4. **Cleaner code** — Operations like "find a student by ID" are expressed naturally with a for-each loop over the ArrayList. With arrays, we'd also need to handle `null` slots if elements are removed from the middle.

## Where Static Members Are Used and Why

### IdGenerator (util/IdGenerator.java)

- **Static fields**: `private static int studentCounter = 1000`, `courseCounter = 2000`, `enrollmentCounter = 3000`
- **Static methods**: `nextStudentId()`, `nextCourseId()`, `nextEnrollmentId()`

**Why static?** ID generation is an application-wide concern, not tied to any particular object instance. There should be exactly one counter for students across the entire app — no matter how many services or menu loops exist. Making the counter `static` means it belongs to the *class itself*, not to any instance, ensuring a single shared source of truth for unique IDs.

### AppConstants and MenuOptions (constants/)

- All fields are `public static final` — they are class-level constants accessible without creating an instance.

**Why static final?** These values never change during execution (they're true constants). Using `static` means you access them as `AppConstants.APP_NAME` without instantiating the class. `final` prevents accidental modification.

## Where Inheritance Is Used and What We Gained

### Person -> Student hierarchy (entity/)

- `Person` is the base class with shared fields: `id`, `firstName`, `lastName`, `email`
- `Student` extends `Person` and adds: `batch`, `active`

**What we gained:**

1. **Code reuse** — The four common fields and their getters/setters are written once in `Person`. `Student` inherits them without duplication. If we later add another entity type (e.g., Trainer), it also inherits from `Person` for free.

2. **Constructor chaining with `super()`** — `Student`'s constructors call `super(id, firstName, lastName, email)` to initialize the parent fields. This demonstrates how inheritance works with constructors and ensures `Person`'s initialization logic runs first.

3. **Polymorphism via method overriding** — `Person` defines `getDisplayName()` returning `"firstName lastName"`. `Student` overrides it to return `"[Student] firstName lastName"`. If code holds a `Person` reference pointing to a `Student` object, calling `getDisplayName()` automatically invokes the Student's version — that's runtime polymorphism in action.
