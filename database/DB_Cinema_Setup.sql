-- Script SQL để tạo Database và Dữ liệu Mẫu cho DB_Cinema
-- Sử dụng các hình ảnh có sẵn trong thư mục web/imgs/img-full/

USE DB_Cinema;

-- ============================================
-- TẠO CÁC BẢNG
-- ============================================

-- Bảng User (Thông tin người dùng)
CREATE TABLE IF NOT EXISTS infoUser (
    ho_vaten VARCHAR(100),
    tai_khoan VARCHAR(50) PRIMARY KEY,
    mat_khau VARCHAR(100),
    so_dienthoai VARCHAR(20),
    email VARCHAR(100)
);

-- Bảng Film (Phim)
CREATE TABLE IF NOT EXISTS film (
    ma_phim VARCHAR(20) PRIMARY KEY,
    ten_phim VARCHAR(200),
    the_loai VARCHAR(100),
    thoi_luong_phim INT,
    quoc_gia VARCHAR(100),
    doi_tuong_xem VARCHAR(50),
    dao_dien VARCHAR(100),
    noi_dung_phim TEXT,
    trang_thai BOOLEAN
);

-- Bảng Lich (Lịch chiếu)
CREATE TABLE IF NOT EXISTS lich (
    ma_phong VARCHAR(20),
    ngay_chieu VARCHAR(20),
    gio_chieu VARCHAR(10),
    ten_phim_chieu VARCHAR(200),
    so_luong INT
);

-- Bảng Ve (Vé đã đặt)
CREATE TABLE IF NOT EXISTS ve (
    ma_ve VARCHAR(50) PRIMARY KEY,
    tai_khoan VARCHAR(50),
    ma_phim VARCHAR(20),
    ten_phim VARCHAR(200),
    ngay_chieu VARCHAR(20),
    gio_chieu VARCHAR(10),
    ma_phong VARCHAR(20)
);

-- ============================================
-- INSERT DỮ LIỆU MẪU - PHIM
-- ============================================

INSERT INTO film (ma_phim, ten_phim, the_loai, thoi_luong_phim, quoc_gia, doi_tuong_xem, dao_dien, noi_dung_phim, trang_thai) VALUES
('F001', 'Mai', 'Tình cảm, Gia đình', 120, 'Việt Nam', 'P', 'Trấn Thành', 'Câu chuyện về Mai - một người phụ nữ với những nỗi đau trong quá khứ, cô phải đối mặt với những thử thách cuộc sống và tìm cách vượt qua. Phim kể về tình mẫu tử, sự hy sinh và tình yêu thương gia đình.', TRUE),
('F002', 'Inside Out 2', 'Hoạt hình, Phiêu lưu', 96, 'Mỹ', 'P', 'Kelsey Mann', 'Riley giờ đã 13 tuổi và phải đối mặt với những cảm xúc mới phức tạp hơn khi đến tuổi dậy thì. Joy, Sadness, Anger, Fear và Disgust phải học cách làm việc với những cảm xúc mới như Anxiety, Envy, Embarrassment và Boredom.', TRUE),
('F003', 'Kung Fu Panda 4', 'Hoạt hình, Hành động', 94, 'Mỹ', 'P', 'Mike Mitchell', 'Po được chọn làm Ngọc Long Chiến Sĩ và phải tìm người kế nhiệm. Nhưng một kẻ thù mới tàn ác xuất hiện - The Chameleon, có khả năng biến hình thành bất kỳ đối thủ nào từ quá khứ.', TRUE),
('F004', 'Godzilla vs Kong', 'Khoa học viễn tưởng, Hành động', 113, 'Mỹ', 'C13', 'Adam Wingard', 'Godzilla và Kong phải hợp tác để chống lại một mối đe dọa mới từ sâu trong Trái Đất, nơi sinh sống của những sinh vật khổng lồ nguyên thủy.', TRUE),
('F005', 'Dune: Hành Tinh Cát 2', 'Khoa học viễn tưởng, Phiêu lưu', 166, 'Mỹ', 'C16', 'Denis Villeneuve', 'Paul Atreides hợp nhất với dân tộc Fremen trên sa mạc Arrakis để trả thù những kẻ đã hủy diệt gia đình mình. Anh phải đối mặt với lựa chọn giữa tình yêu và số phận vũ trụ.', TRUE),
('F006', 'Furiosa: A Mad Max Saga', 'Hành động, Phiêu lưu', 148, 'Úc', 'C18', 'George Miller', 'Câu chuyện nguồn gốc của Furiosa - từ khi bị bắt cóc từ Green Place of Many Mothers cho đến khi trở thành chiến binh hùng mạnh trong vùng đất hoang mạc đầy nguy hiểm.', TRUE),
('F007', 'Deadman', 'Hành động, Tội phạm', 120, 'Mỹ', 'C16', 'Richard Linklater', 'Một luật sư bất đắc dĩ trở thành kẻ giết người, phải đối mặt với hệ thống tư pháp tham nhũng và những kẻ thù nguy hiểm.', TRUE),
('F008', 'Quy Thất - Quy Thuật', 'Kinh dị, Huyền bí', 105, 'Việt Nam', 'C16', 'Vũ Ngọc Đãng', 'Câu chuyện về một pháp sư phải đối mặt với những thế lực hắc ám khi cố gắng cứu một ngôi làng khỏi lời nguyền cổ xưa.', TRUE),
('F009', 'Tarot', 'Kinh dị, Bí ẩn', 92, 'Mỹ', 'C16', 'Spenser Cohen, Anna Halberg', 'Một nhóm bạn trẻ vô tình giải phóng lời nguyền chết chóc khi sử dụng bộ bài Tarot bị nguyền rủa. Họ phải tìm cách phá giải lời nguyền trước khi quá muộn.', TRUE),
('F010', 'Sang Đèn', 'Hành động, Tội phạm', 115, 'Việt Nam', 'C18', 'Phan Gia Nhật Linh', 'Câu chuyện về một cảnh sát trẻ phải xâm nhập vào một tổ chức tội phạm lớn để phá án. Anh phải đối mặt với những lựa chọn khó khăn giữa công lý và sự sống còn.', TRUE),
('F011', 'Đèn Mang', 'Kinh dị, Tâm lý', 100, 'Việt Nam', 'C16', 'Lương Đình Dũng', 'Một nhóm thanh niên khám phá một ngôi nhà hoang bị bỏ hoang, nơi ẩn chứa những bí mật đen tối và những hồn ma đang chờ đợi.', TRUE),
('F012', 'Meo Beo Siêu Quay', 'Hoạt hình, Hài', 85, 'Việt Nam', 'P', 'Phạm Quang Dĩnh', 'Cuộc phiêu lưu vui nhộn của chú mèo beo và bạn bè trong một thế giới kỳ diệu đầy màu sắc, nơi chúng phải giải cứu vương quốc khỏi kẻ ác.', TRUE),
('F013', 'Tiếng Yêu Không Lời', 'Tình cảm, Chính kịch', 110, 'Việt Nam', 'P', 'Lê Văn Kiệt', 'Câu chuyện tình yêu cảm động giữa một chàng trai khiếm thính và một cô gái có tài năng âm nhạc. Họ vượt qua mọi rào cản để đến với nhau.', TRUE),
('F014', 'Ngày Xưa Có Một Chuyện Tình', 'Tình cảm, Lịch sử', 130, 'Việt Nam', 'P', 'Nguyễn Quang Dũng', 'Bối cảnh những năm 1980, câu chuyện tình yêu đẹp đẽ giữa một cặp đôi trẻ trong thời kỳ đất nước đang đổi mới.', TRUE),
('F015', 'Đạo Phố và Piano', 'Tình cảm, Nhạc kịch', 118, 'Việt Nam', 'P', 'Trần Nhân', 'Câu chuyện về một nghệ sĩ piano đường phố và một cô gái mơ ước trở thành ca sĩ. Họ gặp nhau trên những con phố Hà Nội và cùng nhau theo đuổi đam mê âm nhạc.', TRUE);

-- ============================================
-- INSERT DỮ LIỆU MẪU - NGƯỜI DÙNG
-- ============================================

INSERT INTO infoUser (ho_vaten, tai_khoan, mat_khau, so_dienthoai, email) VALUES
('Nguyễn Văn An', 'nguyenvanan', '123456', '0912345678', 'nguyenvanan@gmail.com'),
('Trần Thị Bình', 'tranthibinh', '123456', '0923456789', 'tranthibinh@gmail.com'),
('Lê Hoàng Cường', 'lehoangcuong', '123456', '0934567890', 'lehoangcuong@gmail.com'),
('Phạm Thị Dung', 'phamthidung', '123456', '0945678901', 'phamthidung@gmail.com'),
('Hoàng Văn Em', 'hoangvanem', '123456', '0956789012', 'hoangvanem@gmail.com'),
('Vũ Thị Phương', 'vuthiphuong', '123456', '0967890123', 'vuthiphuong@gmail.com'),
('Đặng Văn Giang', 'dangvangiang', '123456', '0978901234', 'dangvangiang@gmail.com'),
('Bùi Thị Hoa', 'buithihoa', '123456', '0989012345', 'buithihoa@gmail.com');

-- ============================================
-- INSERT DỮ LIỆU MẪU - LỊCH CHIẾU
-- ============================================

INSERT INTO lich (ma_phong, ngay_chieu, gio_chieu, ten_phim_chieu, so_luong) VALUES
('P001', '2024-12-15', '09:00', 'Mai', 100),
('P001', '2024-12-15', '14:00', 'Mai', 100),
('P001', '2024-12-15', '19:00', 'Mai', 100),
('P002', '2024-12-15', '10:00', 'Inside Out 2', 120),
('P002', '2024-12-15', '15:00', 'Inside Out 2', 120),
('P002', '2024-12-15', '20:00', 'Inside Out 2', 120),
('P003', '2024-12-15', '11:00', 'Kung Fu Panda 4', 100),
('P003', '2024-12-15', '16:00', 'Kung Fu Panda 4', 100),
('P003', '2024-12-15', '21:00', 'Kung Fu Panda 4', 100),
('P001', '2024-12-16', '09:00', 'Godzilla vs Kong', 100),
('P001', '2024-12-16', '14:00', 'Godzilla vs Kong', 100),
('P001', '2024-12-16', '19:00', 'Godzilla vs Kong', 100),
('P002', '2024-12-16', '10:00', 'Dune: Hành Tinh Cát 2', 120),
('P002', '2024-12-16', '15:00', 'Dune: Hành Tinh Cát 2', 120),
('P002', '2024-12-16', '20:00', 'Dune: Hành Tinh Cát 2', 120),
('P003', '2024-12-16', '11:00', 'Furiosa: A Mad Max Saga', 100),
('P003', '2024-12-16', '16:00', 'Furiosa: A Mad Max Saga', 100),
('P003', '2024-12-16', '21:00', 'Furiosa: A Mad Max Saga', 100),
('P001', '2024-12-17', '09:00', 'Quy Thất - Quy Thuật', 100),
('P001', '2024-12-17', '14:00', 'Quy Thất - Quy Thuật', 100),
('P001', '2024-12-17', '19:00', 'Quy Thất - Quy Thuật', 100),
('P002', '2024-12-17', '10:00', 'Tarot', 120),
('P002', '2024-12-17', '15:00', 'Tarot', 120),
('P002', '2024-12-17', '20:00', 'Tarot', 120),
('P003', '2024-12-17', '11:00', 'Sang Đèn', 100),
('P003', '2024-12-17', '16:00', 'Sang Đèn', 100),
('P003', '2024-12-17', '21:00', 'Sang Đèn', 100);

-- ============================================
-- INSERT DỮ LIỆU MẪU - VÉ ĐÃ ĐẶT
-- ============================================

INSERT INTO ve (ma_ve, tai_khoan, ma_phim, ten_phim, ngay_chieu, gio_chieu, ma_phong) VALUES
('VE001', 'nguyenvanan', 'F001', 'Mai', '2024-12-15', '14:00', 'P001'),
('VE002', 'tranthibinh', 'F002', 'Inside Out 2', '2024-12-15', '15:00', 'P002'),
('VE003', 'lehoangcuong', 'F003', 'Kung Fu Panda 4', '2024-12-15', '16:00', 'P003'),
('VE004', 'phamthidung', 'F001', 'Mai', '2024-12-15', '19:00', 'P001'),
('VE005', 'hoangvanem', 'F004', 'Godzilla vs Kong', '2024-12-16', '14:00', 'P001'),
('VE006', 'vuthiphuong', 'F005', 'Dune: Hành Tinh Cát 2', '2024-12-16', '15:00', 'P002');

-- ============================================
-- KIỂM TRA DỮ LIỆU
-- ============================================

-- Xem số lượng bản ghi đã insert
SELECT 'Số lượng phim:' as Info, COUNT(*) as SoLuong FROM film
UNION ALL
SELECT 'Số lượng người dùng:', COUNT(*) FROM infoUser
UNION ALL
SELECT 'Số lượng lịch chiếu:', COUNT(*) FROM lich
UNION ALL
SELECT 'Số lượng vé:', COUNT(*) FROM ve;

