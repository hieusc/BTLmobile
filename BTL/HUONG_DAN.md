# Đề tài 12 – Game Đố Vui 4 Đáp Án (Java + XML + Firebase)

## Chạy ứng dụng
1. Làm bước **Cấu hình Firebase** bên dưới (bắt buộc, thiếu `google-services.json` thì Gradle báo lỗi).
2. Android Studio → File → Open → chọn thư mục `BTL`.
3. Chờ Gradle Sync xong → chọn máy ảo (hoặc cắm điện thoại) → bấm Run ▶.

## Cấu hình Firebase (làm 1 lần)
1. Vào https://console.firebase.google.com → **Add project** (tắt Google Analytics cho nhanh).
2. Trong project → **Add app → Android**, nhập package name: `com.example.btl` → Register app.
3. Tải file **`google-services.json`** và chép vào thư mục **`BTL/app/`** (cùng cấp với `app/build.gradle.kts`).
4. Bước "Add Firebase SDK": **bấm Next, không cần sửa gì** (plugin và thư viện đã có sẵn trong Gradle).
5. **Đăng nhập**: Build → **Authentication** → Get started → Sign-in method → **Email/Password** → Enable → Save.
6. **Bảng xếp hạng trực tuyến**: Build → **Firestore Database** → Create database → chọn vị trí gần (ví dụ `asia-southeast1`) → chế độ **Production** → Create.
7. Đưa luật bảo mật lên Firestore, chọn **một** trong hai cách:
   - Bằng tay: tab **Rules** của Firestore → xóa hết nội dung cũ → dán toàn bộ tệp [`firestore.rules`](firestore.rules) → **Publish**.
   - Bằng Firebase CLI (dự án đã có sẵn [`firebase.json`](firebase.json) và `.firebaserc` trỏ tới project): cài một lần `npm install -g firebase-tools`, đăng nhập `firebase.cmd login --reauth` (bỏ qua các câu hỏi phụ), rồi chạy `firebase.cmd deploy --only firestore:rules` trong thư mục `BTL`. Lệnh này tự bật API Firestore, tự tạo database ở `asia-southeast1` nếu chưa có, rồi đưa luật lên — làm thay được cả bước 6.
8. Sync Gradle rồi chạy app. Tài khoản hiện ở **Authentication → Users**, điểm hiện ở **Firestore Database → Data → bang_xep_hang**.

> Máy ảo cần có Internet. Email đặt lại mật khẩu có thể nằm trong thư mục Spam.
> Trên Windows, PowerShell có thể chặn `firebase.ps1`; dùng `firebase.cmd` như trên là chạy được, không cần đổi chính sách bảo mật.

## Chức năng chính
- **Đăng nhập / Đăng ký / Quên mật khẩu** bằng Firebase Authentication (Email + Mật khẩu).
  - Tự động đăng nhập lại khi mở app (Firebase lưu phiên).
  - Kiểm tra dữ liệu nhập, báo lỗi tiếng Việt ngay dưới từng ô; vòng xoay chờ khi gọi Firebase.
  - Tên người chơi lưu vào `displayName` của tài khoản, dùng trên bảng xếp hạng.
- **Leo thang trí tuệ**
  - 15 câu chia 3 mức: 5 dễ → 5 trung bình → 5 khó, mỗi câu 30 giây.
  - **210 câu, 21 chủ đề**, mỗi mức có 70 câu. Trong mỗi lượt, ưu tiên chủ đề ít xuất hiện nhất. Khi kho còn đầy, 15 câu thuộc 15 chủ đề khác nhau.
  - Thang điểm 15 bậc: 10 · 20 · 30 · 50 · 100 · 150 · 250 · 400 · 600 · 1.000 · 1.500 · 2.500 · 4.000 · 6.000 · 10.000.
  - Mỗi câu đúng cộng phần chênh lệch giữa hai bậc. Sai hoặc hết giờ thì chốt điểm đang có. Đúng ba câu rồi sai câu bốn vẫn được 30 điểm.
  - Nút **Dừng** để ra về với số điểm đang có.
- **Đuổi hình bắt chữ** có **30 câu hình ảnh thực tế** lưu ngoại tuyến tại `app/src/main/assets/hinh_duoi_hinh/` (`dh_01.jpg`–`dh_30.jpg`). Mỗi lượt chọn 10 câu, mỗi câu có 20 giây để nhìn hình và chọn 1 trong 4 đáp án.
  - Điểm mỗi câu đúng = 10 + số giây còn lại; đúng liên tiếp từ câu thứ 3 được +5.
  - Trả lời sai hoặc hết giờ là **dừng ngay**, giữ số điểm đã tích lũy.
- **Chống lặp câu** qua SharedPreferences `lich_su_cau_hoi`. Từ kho trống lịch sử, Leo thang có 14 lượt và Đuổi hình có 3 lượt không lặp. Khi hết kho sẽ ưu tiên các câu cũ nhất.
- Hiệu ứng game show: chọn đáp án → nút **cam** (khóa đáp án, hồi hộp) → công bố **xanh** (đúng) / **đỏ** (sai).
- Tạm dừng đồng hồ khi ẩn app (`onPause`/`onResume`) hoặc khi mở hộp thoại; xác nhận trước khi thoát giữa chừng.
- Lưu điểm SQLite trên luồng nền (`ExecutorService`), **Top 5** theo từng tài khoản, lọc theo chế độ.
- **Bảng xếp hạng trực tuyến (Cloud Firestore)**: sau mỗi lượt, kỷ lục được đẩy lên Firestore; màn hình kết quả báo "Kỷ lục mới!" khi bạn phá kỷ lục.
  - Mất mạng vẫn xem được dữ liệu trực tuyến đã lưu tạm; điểm của lượt chơi khi mất mạng chỉ lưu trên máy.
- **Màn hình bảng xếp hạng** bố cục như app thật:
  - Dòng phụ dưới tiêu đề báo trạng thái: "● Đang cập nhật trực tiếp" (chấm xanh) hoặc "● Ngoại tuyến" (chấm cam). Listener dùng `MetadataChanges.INCLUDE` để chữ chuyển từ ngoại tuyến sang trực tiếp ngay khi máy chủ xác nhận.
  - Hai tab **Trực tuyến / Trên máy** (`TabLayout`), hàng chip lọc **Tất cả / Leo thang / Đuổi hình**.
  - **Bục vinh danh** cho Top 3 (vương miện cho hạng 1, viền vàng/bạc/đồng); hạng 4–5 là các dòng bên dưới. Ảnh đại diện là chữ cái đầu, màu cố định theo từng người.
  - Thẻ **"Bạn"** ghim cuối màn hình: hạng, tên, điểm của bạn; nếu chưa vào Top 5 vẫn hiện điểm kỷ lục của bạn.
  - Trạng thái trống (chưa có điểm) và lỗi tải (có nút **Thử lại**) có biểu tượng riêng; danh sách hiện ra với hiệu ứng trượt lên.
- **Trang chủ gọn gàng**: thanh trên có ảnh đại diện (chữ cái đầu của tên), tên người chơi và nút Cài đặt; mỗi thẻ chế độ hiện **kỷ lục của bạn**.
- **Màn hình Cài đặt** (bố cục nhóm thẻ như các app phổ biến):
  - Hồ sơ: ảnh đại diện, tên, email.
  - Âm thanh: công tắc bật/tắt âm thanh hiệu ứng.
  - Tài khoản: đổi tên người chơi (cập nhật cả tên trên bảng xếp hạng trực tuyến), đổi mật khẩu qua email, đăng xuất.
  - Thông tin: luật chơi của hai chế độ, phiên bản ứng dụng.

## Biểu tượng ứng dụng
- Bong bóng hội thoại vàng có dấu **?** màu xanh đậm, đặt trên nền gradient tím → xanh đêm có quầng sáng và các ngôi sao lấp lánh.
- Vẽ hoàn toàn bằng vector, nét sắc ở mọi độ phân giải và không cần ảnh PNG/WebP:
  - Android 8 trở lên dùng adaptive icon (`mipmap-anydpi-v26/ic_launcher.xml`): `drawable/ic_launcher_background.xml` + `ic_launcher_foreground.xml`, kèm `ic_launcher_monochrome.xml` cho biểu tượng theo màu hình nền (Android 13+).
  - Android 7 dùng `mipmap-anydpi/ic_launcher.xml` (nền `nen_icon_vuong` / `nen_icon_tron` + lớp hình trước).
- Đổi biểu tượng: thay `ic_launcher_foreground.xml` (giữ hình chính trong vùng an toàn 66×66dp ở giữa khung 108×108dp).

## Giao diện theo Material Design 3
- Thanh tiêu đề dùng `MaterialToolbar` (nút quay lại có mô tả cho trình đọc màn hình), công tắc dùng `MaterialSwitch`, thông báo ngắn dùng `Snackbar`.
- Khoảng cách theo lưới 8dp: lề màn hình 16dp, mỗi dòng cài đặt cao tối thiểu 72dp, vùng chạm tối thiểu 48dp.
- Cỡ chữ theo thang M3: tiêu đề màn hình Title Large 22sp, tên dòng 16sp, mô tả 14sp, nhãn nhóm Title Small 14sp màu chủ đạo.
- Màu đi theo cặp: chữ vàng trên nền vàng nhạt, chữ tím trên nền tím nhạt; đường kẻ dùng màu viền mờ.

## Quy ước đặt tên
- Toàn bộ tên lớp, biến, hằng số, phương thức, `android:id`, tên layout/drawable/màu/chuỗi dùng **tiếng Việt không dấu**.
- Mỗi lớp chia thành các phần đánh số bằng chú thích `// ===== 1. HẰNG SỐ =====`, `// ===== 2. THÀNH PHẦN GIAO DIỆN =====`…

## Cấu trúc mã nguồn (`app/src/main/java/com/example/btl`)
| Gói | Lớp | Vai trò |
|---|---|---|
| `xacthuc` | `ManHinhDangNhap` | Màn hình mở đầu: tự đăng nhập, đăng nhập, quên mật khẩu |
| | `ManHinhDangKy` | Đăng ký tài khoản, lưu tên người chơi vào hồ sơ Firebase |
| | `TienIchXacThuc` | Kiểm tra email, đổi lỗi Firebase sang tiếng Việt, chuyển màn hình, đăng xuất |
| `trangchu` | `ManHinhTrangChu` | Chào người chơi, chọn chế độ (kèm kỷ lục), mở bảng xếp hạng và Cài đặt |
| `caidat` | `ManHinhCaiDat` | Âm thanh, đổi tên, đổi mật khẩu, đăng xuất, luật chơi, phiên bản |
| `trochoi` | `ManHinhChoiGame` | Màn hình chơi: thang điểm, đồng hồ, khóa/công bố đáp án, dừng cuộc chơi |
| | `CauHoi` | Mô hình câu hỏi: mã câu hỏi, độ khó, chủ đề, đường dẫn ảnh, nội dung, đáp án đúng, 4 lựa chọn tự xáo trộn |
| | `NganHangCauHoi` | Ngân hàng câu hỏi chia theo chủ đề: 210 câu Leo thang (21 chủ đề) + 30 câu Đuổi hình bắt chữ có hình ảnh thực tế |
| | `KhoCauHoi` | Tạo đề cho mỗi lượt, chọn câu ngẫu nhiên không lặp giữa các lượt |
| | `LichSuCauHoi`, `LichSuCauHoiTrenMay` | Ghi nhớ câu đã hỏi (bản trong bộ nhớ cho kiểm thử, bản SharedPreferences cho app) |
| | `ThangDiem` | Bảng điểm 15 bậc, điểm cộng từng bậc, định dạng số `10.000` |
| | `CheDoChoi` | Hằng số chế độ chơi và tên hiển thị |
| `ketqua` | `ManHinhKetQua` | Lời nhắn theo cách kết thúc, điểm, số câu đúng |
| `bangxephang` | `ManHinhBangXepHang` | Tab nguồn, chip lọc chế độ, trạng thái trống/lỗi, thẻ "Bạn" ghim cuối màn hình |
| | `BoDieuHopBangXepHang` | Adapter hai kiểu dòng: bục vinh danh Top 3 và các dòng hạng 4–5 |
| | `BanGhiDiem` | Một dòng dữ liệu của bảng xếp hạng |
| `dulieu` | `CoSoDuLieu` | Singleton `SQLiteOpenHelper` + luồng nền, nâng cấp dữ liệu cũ, kỷ lục cá nhân |
| | `BangXepHangTrucTuyen` | Firestore: ghi kỷ lục bằng transaction, lắng nghe Top 5 thời gian thực |
| `tienich` | `QuanLyAmThanh` | Âm thanh phản hồi (`ToneGenerator`) + cấu hình bật/tắt (chỉnh ở Cài đặt) |
| | `KhoaTruyenDuLieu` | Tên các khóa truyền dữ liệu qua `Intent` |
| | `TienIchAnhDaiDien` | Ảnh đại diện chữ cái đầu, màu cố định theo từng người |

Giao diện (`res/layout`): `man_hinh_dang_nhap`, `man_hinh_dang_ky`, `hop_thoai_quen_mat_khau`, `man_hinh_trang_chu`, `man_hinh_cai_dat`, `hop_thoai_doi_ten`, `man_hinh_choi_game`, `man_hinh_ket_qua`, `man_hinh_bang_xep_hang`, `muc_buc_vinh_danh` + `cot_buc_vinh_danh` (bục Top 3), `dong_bang_xep_hang`.

## Luồng chạy
```
ManHinhDangNhap ──(đã đăng nhập)──► ManHinhTrangChu
      │                                   │ Intent: ten_nguoi_choi, ma_nguoi_dung, che_do
      └─► ManHinhDangKy ──(đăng ký xong)─►│
                                          ▼
                                   ManHinhChoiGame ──lưu SQLite (luồng nền)──► ManHinhKetQua ──► ManHinhBangXepHang
                                                                                 │ đẩy kỷ lục        ▲ nghe Top 5
                                                                                 ▼                   │
                                                                         Firestore: bang_xep_hang/{UID}
ManHinhTrangChu ──⚙️──► ManHinhCaiDat ──Đăng xuất──► ManHinhDangNhap
```

## Cloud Firestore
Bộ sưu tập `bang_xep_hang`, **mỗi tài khoản một tài liệu** (id = UID Firebase):

| Trường | Ý nghĩa |
|---|---|
| `tenNguoiChoi` | Tên hiển thị (tối đa 20 ký tự) |
| `diemLeoThang`, `thoiGianLeoThang` | Kỷ lục chế độ Leo thang trí tuệ |
| `diemDuoiHinh`, `thoiGianDuoiHinh` | Kỷ lục chế độ Đuổi hình bắt chữ |
| `diemCaoNhat`, `cheDoCaoNhat`, `thoiGianCaoNhat` | Kỷ lục cao nhất mọi chế độ (bộ lọc "Tất cả") |

- Ghi bằng **transaction**: đọc kỷ lục cũ, chỉ ghi khi điểm mới cao hơn.
- Đọc bằng `orderBy(<trường điểm>, DESCENDING).limit(5)` + `addSnapshotListener` (thời gian thực). Mỗi người một tài liệu nên chỉ cần chỉ mục đơn do Firestore tự tạo, **không phải tạo chỉ mục phức hợp**.
- Luật bảo mật ([`firestore.rules`](firestore.rules)): ai đã đăng nhập cũng được đọc; chỉ chủ tài khoản được ghi tài liệu của mình; điểm phải là số nguyên trong giới hạn của chế độ; không cho xóa.

## Cơ sở dữ liệu (`game.db`, phiên bản 3)
Bảng `bang_diem(ma, ma_nguoi_dung, ten_nguoi_choi, che_do, diem, thoi_gian_choi)`.
`ma_nguoi_dung` là UID Firebase. Khi nâng cấp từ phiên bản cũ, dữ liệu bảng `scores` được chuyển sang bảng mới.

```sql
SELECT ma_nguoi_dung, ten_nguoi_choi, che_do, MAX(diem) AS diem_cao_nhat, thoi_gian_choi
FROM bang_diem
WHERE che_do = ?                     -- chỉ thêm khi lọc theo một chế độ
GROUP BY COALESCE(ma_nguoi_dung, LOWER(ten_nguoi_choi))
ORDER BY diem_cao_nhat DESC, thoi_gian_choi ASC
LIMIT 5;
```
- Gộp theo tài khoản nên hai người trùng tên không bị gộp chung; dữ liệu cũ chưa có UID thì gộp theo tên.
- Tham số `?` ràng buộc giá trị để chống SQL Injection.

## Kiểm thử
- `app/src/test/.../KiemThuLuatChoi.java`: kiểm tra thang điểm, điểm cộng từng bậc, định dạng điểm, kho câu hỏi (không trùng câu, câu nào cũng có chủ đề), và việc bốc đề không lặp câu giữa các lượt kể cả khi quay vòng.
- `app/src/test/.../KiemThuBangXepHangTrucTuyen.java`: kiểm tra tên trường Firestore theo chế độ và giới hạn tên 20 ký tự.
- Chạy: Android Studio → chuột phải thư mục `test` → **Run Tests**, hoặc `gradlew testDebugUnitTest`.

## Xem dữ liệu khi demo
- SQLite: View → Tool Windows → **App Inspection** → Database Inspector → `game.db` → bảng `bang_diem`.
- Tài khoản: Firebase Console → Authentication → Users.
- Bảng xếp hạng trực tuyến: Firebase Console → Firestore Database → Data → `bang_xep_hang`. Mở app trên 2 máy ảo để thấy Top 5 tự cập nhật khi máy kia phá kỷ lục.

## Tài liệu đối chiếu câu hỏi

- Kiểm tra kiến thức thiên văn với [NASA về nhiệt độ các hành tinh](https://science.nasa.gov/resource/solar-system-temperatures/) và [NASA về Ganymede](https://science.nasa.gov/jupiter/moons/ganymede/).
- Tham khảo [UNESCO về tháp Pisa](https://whc.unesco.org/en/list/395/) và [Thư viện Quốc hội Hoa Kỳ về Gutenberg](https://www.loc.gov/exhibits/bibles/the-gutenberg-bible.html).
- Đối chiếu dị bản ca dao trên Thi Viện qua [Công cha như núi Thái Sơn](https://www.thivien.net/Khuy%E1%BA%BFt-danh-Vi%E1%BB%87t-Nam/C%C3%B4ng-cha-nh%C6%B0-n%C3%BAi-Th%C3%A1i-S%C6%A1n/poem-Ngsk04MZzwdtskQuJ_1NdA) và [Tay nâng chén muối, đĩa gừng](https://www.thivien.net/Khuy%E1%BA%BFt-danh-Vi%E1%BB%87t-Nam/Tay-n%C3%A2ng-ch%C3%A9n-mu%E1%BB%91i-%C4%91%C4%A9a-g%E1%BB%ABng/poem-IUP8x17cDp_JHEBNU7BDbQ).
- Hình ảnh chế độ Đuổi hình bắt chữ (30 tệp JPG, `dh_01.jpg`–`dh_30.jpg`) nhập từ [Cuong1208/duoi_hinh_batchu](https://github.com/Cuong1208/duoi_hinh_batchu) (branch `cuongvc`). *Lưu ý (Nhóm E): repository nguồn công khai nhưng không kèm tệp `LICENSE`; chỉ sử dụng trong phạm vi bài tập lớn học thuật.*
