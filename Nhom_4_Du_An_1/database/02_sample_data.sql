USE DAT_SNEAKER;
GO

INSERT INTO products (name, brand, category, price, image_url, description, sizes, stock, featured)
VALUES
(N'Nike Air Force 1 ''07', N'Nike', N'Giày Sneaker', 2590000,
 N'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=900',
 N'Thiết kế kinh điển, dễ phối đồ hằng ngày. Thân giày bền, đế êm và chắc chắn.',
 N'38,39,40,41,42,43,44', 30, 1),
(N'Adidas Ultraboost Light', N'Adidas', N'Giày chạy bộ', 3290000,
 N'https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=900',
 N'Giày chạy bộ nhẹ, hỗ trợ bước chạy và mang lại cảm giác thoải mái.',
 N'39,40,41,42,43,44', 20, 1),
(N'New Balance 530', N'New Balance', N'Giày Sneaker', 2450000,
 N'https://images.unsplash.com/photo-1539185441755-769473a23570?w=900',
 N'Phong cách retro hiện đại, phù hợp đi học, đi làm và dạo phố.',
 N'38,39,40,41,42,43', 18, 1),
(N'Converse Chuck Taylor', N'Converse', N'Giày Casual', 1390000,
 N'https://images.unsplash.com/photo-1495555961986-6d4c1ecb7be3?w=900',
 N'Mẫu giày cổ điển dễ phối cùng nhiều phong cách thời trang.',
 N'36,37,38,39,40,41,42', 25, 0),
(N'Puma RS-X', N'Puma', N'Giày Sneaker', 2190000,
 N'https://images.unsplash.com/photo-1552346154-21d32810aba3?w=900',
 N'Kiểu dáng thể thao nổi bật, đệm êm và phong cách năng động.',
 N'39,40,41,42,43', 14, 0),
(N'Vans Old Skool', N'Vans', N'Giày Casual', 1650000,
 N'https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=900',
 N'Phong cách skate đặc trưng, đơn giản và bền bỉ.',
 N'37,38,39,40,41,42,43', 22, 0);
GO
