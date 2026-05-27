CREATE TABLE `locations` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `slug` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL,
  `designation` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL,
  `address` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `locality_id` int(11) NOT NULL,
  `website` varchar(255) COLLATE utf8mb4_unicode_ci,
  `phone` varchar(30) COLLATE utf8mb4_unicode_ci,
  PRIMARY KEY(id),
  UNIQUE KEY `uq_locations_slug` (`slug`),
  CONSTRAINT `fk_locations_locality`
    FOREIGN KEY (`locality_id`) REFERENCES `localities`(`id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `locations` (`id`, `slug`, `designation`,`address`,`locality_id`,`website`,`phone`) VALUES
(1,'theatre-national','Théâtre National', 'Boulevard Emile Jacqmain 111-115',1,'https://theatrenational.be','02/203.41.55'),
(2,'theatre-de-poche','Théâtre de Poche','Chemin du Gymnase 1A',1,'https://poche.be','02/649.17.27'),
(3,'theatre-varia','Théâtre Varia','Rue du Sceptre 78', 2, 'https://varia.be','02/640.82.58');
