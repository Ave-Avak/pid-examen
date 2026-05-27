CREATE TABLE `representations` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `show_id` int(11) NOT NULL,
  `schedule` datetime NOT NULL,
  `location_id` int(11) NOT NULL,
  PRIMARY KEY(id),
  CONSTRAINT `fk_representations_show`
    FOREIGN KEY (`show_id`) REFERENCES `shows`(`id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT `fk_representations_location`
    FOREIGN KEY (`location_id`) REFERENCES `locations`(`id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `representations` (`id`, `show_id`, `schedule`, `location_id`) VALUES
(1,1,'2026-06-15 20:00:00',1),
(2,1,'2026-06-16 20:00:00',1),
(3,2,'2026-06-20 19:30:00',2),
(4,3,'2026-07-01 20:00:00',3),
(5,4,'2026-07-05 20:30:00',1);
