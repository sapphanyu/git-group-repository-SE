# Team Workflow — Lab 3: FizzBuzz (TDD with Java & JUnit)

## 1. ภาพรวมโปรเจกต์
พัฒนาโปรแกรม **FizzBuzz** แสดงผลตัวเลข 1–100 ด้วยภาษา **Java 17** และ **JUnit 5 (Maven)** ตามกระบวนการ **Test-Driven Development (TDD)** โดยมีเงื่อนไขดังนี้:
- ผลคูณของ 3 → แสดง `"Fizz"`
- ผลคูณของ 5 → แสดง `"Buzz"`
- ผลคูณของทั้ง 3 และ 5 → แสดง `"FizzBuzz"`
- ตัวเลขอื่น ๆ → แสดงตัวเลขนั้นตามปกติ

---

## 2. สมาชิกในทีมและการแบ่งหน้าที่

| ลำดับ | ชื่อ–นามสกุล | รหัสนักศึกษา | Branch | หน้าที่รับผิดชอบ |
| :---: | :--- | :---: | :--- | :--- |
| 1 | อรปรีญา แซ่โซ้ง | 673380070-3 | `Onpreeya_0703` | เงื่อนไข **Fizz** (ผลคูณของ 3) + Unit Test |
| 2 | สัพพัญญู คำตุ้ม | 673380066-4 | `Sapphanyu_0664` | เงื่อนไข **Buzz** (ผลคูณของ 5) + Unit Test |
| 3 | วัชรวิศว์ น้อยเมล์ | 673380059-1 | `Watcharawit_0591` | เงื่อนไข **FizzBuzz** (ผลคูณของ 3 และ 5) + แสดงผล 1–100 + Unit Test |

---

## 3. ข้อตกลงโครงสร้างโปรเจกต์และโค้ดร่วมกัน (Code Contract)
เพื่อให้โค้ดของสมาชิกทั้ง 3 คนสามารถ Merge รวมกันได้โดยไม่ชนกันเรื่องชื่อคลาส/เมธอด ทีมตกลงใช้โครงสร้างเดียวกันในโฟลเดอร์ `Project/`:

- **เครื่องมือ:** Java 17 + Apache Maven + JUnit 5 (`Project/pom.xml`)
- **Package:** `com.team.fizzbuzz`
- **คลาสหลัก:** `Project/src/main/java/com/team/fizzbuzz/FizzBuzz.java`
  - เมธอดหลักร่วมกัน: `public static String convert(int number)`
  - เมธอดแสดงผล 1–100: `public static void main(String[] args)` (จัดทำโดยส่วน FizzBuzz)
- **คลาสทดสอบ:** `Project/src/test/java/com/team/fizzbuzz/FizzBuzzTest.java`

### ข้อตกลงการเขียน Unit Test (ป้องกัน Test ขัดกันตอน Merge)
- **Fizz (`Onpreeya_0703`):** ทดสอบผลคูณของ 3 ที่ไม่หาร 5 ลงตัว (เช่น `3, 6, 9, 12, 99`)
- **Buzz (`Sapphanyu_0664`):** ทดสอบผลคูณของ 5 ที่ไม่หาร 3 ลงตัว (เช่น `5, 10, 20, 25, 50, 100`) และตัวเลขทั่วไป (เช่น `1, 2, 4, 7, 98`)
- **FizzBuzz (`Watcharawit_0591`):** ทดสอบผลคูณของทั้ง 3 และ 5 (เช่น `15, 30, 45, 60, 75, 90`) และการแสดงผลครบช่วง 1–100

---

## 4. กระบวนการทำงานร่วมกันของทีม (Team Workflow)

```mermaid
flowchart LR
    M1["main (Setup & Plan)"] --> B1["Onpreeya_0703 (Fizz)"]
    M1 --> B2["Sapphanyu_0664 (Buzz)"]
    M1 --> B3["Watcharawit_0591 (FizzBuzz)"]
    B1 --> T1["TDD: Red → Green → Refactor"]
    B2 --> T2["TDD: Red → Green → Refactor"]
    B3 --> T3["TDD: Red → Green → Refactor"]
    T1 --> MG["Merge เข้า main + แก้ Conflict + รัน mvn test"]
    T2 --> MG
    T3 --> MG
    MG --> DONE["main (FizzBuzz 1–100 สมบูรณ์)"]
```

### ขั้นตอนการทำงานของสมาชิกแต่ละคน
1. **ดึงงานล่าสุด:** `git clone` และ `git checkout <Branch ของตนเอง>` (หากมีการอัปเดตบน `main` ให้ดึงเข้า Branch ด้วย `git pull origin main`)
2. **ทำงานบน Branch ของตนเองเท่านั้น:** ห้ามแก้ไขโค้ดฟีเจอร์โดยตรงบน `main`
3. **พัฒนาตามกระบวนการ TDD:**
   - **Red:** เขียน JUnit Test ใน `FizzBuzzTest.java` ก่อน → รัน `mvn test` ให้เห็นว่า Fail
   - **Green:** เขียนโค้ดใน `FizzBuzz.java` ให้ผ่าน Test → รัน `mvn test` ให้ Pass
   - **Refactor:** ปรับโค้ดให้สะอาดแล้วรัน `mvn test` ซ้ำให้ Pass → `git commit`
4. **การ Merge เข้า `main` และแก้ Conflict:**
   - ลำดับการ Merge แนะนำ: `Onpreeya_0703` (Fizz) → `Sapphanyu_0664` (Buzz) → `Watcharawit_0591` (FizzBuzz & 1–100)
   - เมื่อเกิด Merge Conflict ใน `FizzBuzz.java` ให้ทีมร่วมกันตรวจสอบลำดับเงื่อนไข โดยต้องเช็ก `number % 3 == 0 && number % 5 == 0` (**FizzBuzz**) ก่อนเสมอ ตามด้วย `Fizz`, `Buzz` และตัวเลขปกติ
   - หลังแก้ Conflict ต้องรัน `mvn test` ให้ผ่าน **ทุก Test Case ของทั้ง 3 คน** ก่อน `git push origin main`
5. **จัดทำข้อมูลผู้เขียน (`About_Author.md`):** สมาชิกแต่ละคนสร้างไฟล์ `About_Author.md` บน Branch ของตนเอง โดยคัดลอกข้อมูลจาก `Startfile.txt` (กิจกรรม 3.1) แล้ว Commit และ Push ขึ้น Team repository