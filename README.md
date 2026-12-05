# git-group-repository-SE

โปรเจกต์กลุ่มสำหรับปฏิบัติการ **Lab #3: Configuration Management using Git**  
รายวิชา **CP353004 Software Engineering** ปีการศึกษา 2/2569  
สาขาวิชาวิทยาการคอมพิวเตอร์ วิทยาลัยการคอมพิวเตอร์ มหาวิทยาลัยขอนแก่น

## เกี่ยวกับโครงการ (Project Overview)
โครงการนี้เป็นการฝึกการทำงานร่วมกันเป็นทีมด้วย **Git & GitHub** ควบคู่กับการพัฒนาซอฟต์แวร์ด้วยภาษา **Java** ตามกระบวนการ **Test-Driven Development (TDD)** โดยใช้ **JUnit 5** สำหรับการทำ Unit Testing

### โจทย์: FizzBuzz (1–100)
พัฒนาโปรแกรมแสดงผลตัวเลขจำนวนเต็มตั้งแต่ `1` ถึง `100` โดยมีเงื่อนไขดังต่อไปนี้:
1. ตัวเลขที่เป็นผลคูณของ `3` ให้แสดงผลด้วยคำว่า **`Fizz`** แทนตัวเลขนั้น
2. ตัวเลขที่เป็นผลคูณของ `5` ให้แสดงผลด้วยคำว่า **`Buzz`** แทนตัวเลขนั้น
3. ตัวเลขที่เป็นผลคูณของทั้ง `3` และ `5` ให้แสดงผลด้วยคำว่า **`FizzBuzz`** แทนตัวเลขนั้น
4. ตัวเลขอื่น ๆ ให้แสดงตัวเลขนั้นตามปกติ

**ตัวอย่างผลลัพธ์:**
```text
1, 2, Fizz, 4, Buzz, Fizz, 7, ..., 14, FizzBuzz, 16, 17, Fizz, 19, ..., 97, 98, Fizz, Buzz
```

## โครงสร้าง Repository
```text
git-group-repository-SE/
├── README.md                     # คำอธิบายโครงการ
├── AboutMyTeam/
│   └── TeamWorkflow.md           # รายละเอียดสมาชิกและกระบวนการทำงานร่วมกันของทีม
└── Project/
    ├── pom.xml                   # ไฟล์ตั้งค่า Maven (Java 17 + JUnit 5)
    └── src/
        ├── main/java/com/team/fizzbuzz/FizzBuzz.java
        └── test/java/com/team/fizzbuzz/FizzBuzzTest.java
```

## สมาชิกในทีม
- **อรปรีญา แซ่โซ้ง** (673380070-3) — รับผิดชอบส่วน `Fizz`
- **สัพพัญญู คำตุ้ม** (673380066-4) — รับผิดชอบส่วน `Buzz`
- **วัชรวิศว์ น้อยเมล์** (673380059-1) — รับผิดชอบส่วน `FizzBuzz` และแสดงผล 1–100

ดูรายละเอียดขั้นตอนการทำงานและข้อตกลงของทีมเพิ่มเติมได้ที่ [AboutMyTeam/TeamWorkflow.md](AboutMyTeam/TeamWorkflow.md)

## วิธีรัน Unit Test
ต้องติดตั้ง **Java 17** และ **Apache Maven** จากนั้นรันคำสั่ง:
```bash
cd Project
mvn test
```