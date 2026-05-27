CREATE TABLE `rooms` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(60) COLLATE utf8mb4_unicode_ci NOT NULL,
  `seats` smallint(6) NOT NULL,
  `location_id` int(11) NOT NULL,
  PRIMARY KEY(id),
  UNIQUE KEY `uq_rooms_name` (`name`),
  CONSTRAINT `fk_rooms_location`
    FOREIGN KEY (`location_id`) REFERENCES `locations`(`id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT `chk_rooms_seats_positive` CHECK (`seats` > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `rooms` (`id`,`name`,`seats`,`location_id`) VALUES
(1,'Grande salle',800,1),
(2,'Petite salle',200,1),
(3,'Studio',80,1),
(4,'Salle principale',150,2),
(5,'Salle Jacques Huisman',450,3),
(6,'Salle Yvonne Hubert',120,3);
