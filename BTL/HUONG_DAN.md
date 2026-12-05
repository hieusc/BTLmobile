# Đề tài 12 – Game Đố Vui 4 Đáp Án (Java + XML)

## Chạy app
1. Android Studio → File → Open → chọn thư mục `BTL`.
2. Chờ Gradle Sync xong.
3. Chọn máy ảo (hoặc cắm điện thoại) → bấm Run ▶.

## Chức năng
- Nhập tên người chơi.
- 2 chế độ: **Đố chữ** (4 đáp án chữ) và **Đuổi hình bắt chữ** (nhìn hình, chọn 1 trong 4).
- Mỗi lượt 10 câu, mỗi câu 15 giây. Đúng +10 điểm, sai hoặc hết giờ 0 điểm.
- Bấm xong thì đáp án đúng tô xanh, đáp án chọn sai tô đỏ.
- Lưu điểm vào SQLite, xem **Top 5 người chơi điểm cao nhất**.

## Các file chính (app/src/main)
| File | Làm gì |
|---|---|
| `java/.../Question.java` | Một câu hỏi: hình, nội dung, đáp án đúng, 4 lựa chọn (tự xáo trộn) |
| `java/.../QuestionBank.java` | Kho câu hỏi của 2 chế độ |
| `java/.../DatabaseHelper.java` | Tạo bảng `scores`, lưu điểm, lấy Top 5 |
| `java/.../MainActivity.java` | Màn hình chính: nhập tên, chọn chế độ |
| `java/.../GameActivity.java` | Màn hình chơi: hiện câu hỏi, đếm giờ, chấm điểm |
| `java/.../ResultActivity.java` | Màn hình kết quả |
| `java/.../Top5Activity.java` | Màn hình bảng xếp hạng |
| `res/layout/*.xml` | Giao diện từng màn hình |
| `res/values/colors.xml`, `themes.xml` | Màu sắc và kiểu nút |
| `AndroidManifest.xml` | Khai báo 4 màn hình |

## Luồng chạy
MainActivity → (Intent: tên, chế độ) → GameActivity → lưu điểm vào SQLite → ResultActivity → Top5Activity

## Câu SQL lấy Top 5
```sql
SELECT name, MAX(score) AS best FROM scores
GROUP BY name ORDER BY best DESC LIMIT 5;
```
Mỗi người chỉ lấy điểm cao nhất của mình, nên một người chơi nhiều lần không chiếm hết bảng.

## Thêm câu hỏi
Mở `QuestionBank.java`, thêm 1 dòng:
```java
list.add(new Question("", "Câu hỏi?", "Đáp án đúng", "Sai 1", "Sai 2", "Sai 3"));
```
Chế độ đuổi hình thì tham số đầu là emoji, ví dụ `"🐝 🍯"`.

## Xem dữ liệu SQLite khi demo
Android Studio → View → Tool Windows → **App Inspection** → Database Inspector → `game.db` → bảng `scores`.
