# Education Consultancy Counselor Management System
## Java OOP Project — Complete Guide

---

## 📁 Project Files

| File | Role |
|------|------|
| `Person.java` | Abstract base class |
| `Student.java` | Inherits Person |
| `Counselor.java` | Inherits Person |
| `University.java` | Standalone entity |
| `CounselingSession.java` | Session record |
| `Payment.java` | Payment record |
| `RecommendationEngine.java` | Implements interface |
| `ConsultancySystem.java` | Main class (entry point) |

---

## 🔷 Java OOP Concepts Used

### 1. ENCAPSULATION
- All fields in every class are `private`
- Access is controlled through `getters` and `setters`
- Example: `student.getGpa()`, `student.setApplicationStatus()`

### 2. ABSTRACTION
- `Person` is an **abstract class** — cannot be instantiated directly
- `Recommendable` is an **interface** — defines the contract for the engine
- Internal logic is hidden; users only interact through methods

### 3. INHERITANCE
- `Student extends Person` → inherits id, name, email, phone
- `Counselor extends Person` → same parent, different extra fields
- Both call `super(id, name, email, phone)` in their constructors

### 4. POLYMORPHISM
- `displayInfo()` is declared abstract in `Person`
- `Student.displayInfo()` shows student profile
- `Counselor.displayInfo()` shows counselor profile
- Same method name, different behavior — runtime polymorphism
- `RecommendationEngine implements Recommendable` — interface polymorphism

---

## ▶️ How to Compile & Run

```bash
# Step 1: Compile all files
javac *.java

# Step 2: Run the program
java ConsultancySystem
```

---

## 📋 Menu Options

```
1. Register New Student       → Input student info, get tier classification
2. View Student Profile       → Full profile by Student ID
3. Recommend Universities     → Smart filter by GPA, IELTS, Budget, Country
4. Schedule Session           → Assign counselor, date, notes, follow-up
5. Update Application Status  → Track progress through 6 stages
6. Payment Records            → Add/view registration, application, visa fees
7. View All Students          → Summary table of all students
8. View All Universities      → Full university database
9. View Counselors            → All counselor profiles
0. Exit
```

---

## 🎓 Application Status Flow

```
Interested → Documents Pending → Applied → Offer Letter Received → Visa Processing → Completed
```

---

## 🏫 Pre-loaded Universities (15 total)

| Country | Universities |
|---------|-------------|
| Canada | Windsor, Toronto Metropolitan, Manitoba |
| Australia | Deakin, Western Sydney, Melbourne |
| Malaysia | Monash, Taylor's, INTI |
| Turkey | Istanbul Tech, Ankara Yildirim |
| UK | East London, Coventry |
| China | Wuhan, Huazhong |

---

## 👨‍💼 Pre-loaded Counselors

- Dr. Rahima Begum — Canada & Australia (8 years)
- Mr. Tanvir Ahmed — Malaysia & Turkey (5 years)
- Ms. Nadia Islam — UK & Europe (6 years)
