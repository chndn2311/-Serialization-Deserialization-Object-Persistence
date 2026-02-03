# Serialization & Deserialization – Object Persistence

## 📌 Project Description
This project demonstrates Java Object Serialization and Deserialization.
It shows how an object’s state can be stored into a file and restored later.

---

## 🚀 Features
✔ Student class implements Serializable  
✔ Object saved using ObjectOutputStream  
✔ Object restored using ObjectInputStream  
✔ Uses serialVersionUID for version control  
✔ Sensitive field marked as transient  
✔ Data validation after deserialization  
✔ Handles IOException and ClassNotFoundException  
✔ Demonstrates real-world object persistence  

---

## 🛠 Technologies Used
- Java
- Serialization API
- ObjectOutputStream
- ObjectInputStream
- File Streams

---

## 📂 Files
Student.java → Student class  
StudentPersistence.java → Main program  
student.ser → Serialized object file

---

## ▶ How to Run
1. Open IntelliJ IDEA or Eclipse.
2. Create a new Java project.
3. Add both Java files.
4. Run StudentPersistence.java.

---

## 🧠 Important Concepts

### 🔹 What is Serialization?
Converting an object into a byte stream to store in a file.

### 🔹 What is Deserialization?
Reconstructing the object from the stored file.

### 🔹 Why serialVersionUID?
It ensures compatibility between serialized and deserialized objects.
If the class structure changes and serialVersionUID differs, deserialization fails.

### 🔹 Why transient keyword?
Prevents sensitive data (like passwords) from being stored.

---

## 🌍 Real-World Use
Used in:
• Saving user sessions  
• Storing application settings  
• Sending objects over network  
• Caching systems  

---

## 👨‍💻 Author
[Your Name]
