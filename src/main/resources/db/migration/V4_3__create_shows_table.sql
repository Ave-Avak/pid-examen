CREATE TABLE `shows` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `slug` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL,
  `title` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `poster_url` varchar(255) COLLATE utf8mb4_unicode_ci,
  `bookable` tinyint(1) NOT NULL DEFAULT 1,
  `price` decimal(10,2) NOT NULL DEFAULT 0,
  PRIMARY KEY(id),
  UNIQUE KEY `uq_shows_slug` (`slug`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `shows` (`id`,`slug`,`title`,`poster_url`,`bookable`,`price`) VALUES
(1,'cyrano','Cyrano de Bergerac','/img/cyrano.jpg',1,25.00),
(2,'le-misanthrope','Le Misanthrope','/img/misanthrope.jpg', 1,22.00),
(3,'antigone','Antigone', '/img/antigone.jpg',1,20.00),
(4,'hamlet','Hamlet','/img/hamlet.jpg',1,28.00);
