ALTER TABLE `representations` ADD COLUMN `room_id` int(11) NULL AFTER `schedule`;


UPDATE `representations` SET `room_id` = 1 WHERE `id` = 1;
UPDATE `representations` SET `room_id` = 1 WHERE `id` = 2;
UPDATE `representations` SET `room_id` = 4 WHERE `id` = 3;
UPDATE `representations` SET `room_id` = 5 WHERE `id` = 4;
UPDATE `representations` SET `room_id` = 2 WHERE `id` = 5;

ALTER TABLE `representations` MODIFY `room_id` int(11) NOT NULL;
ALTER TABLE `representations` ADD CONSTRAINT `fk_representations_room`
    FOREIGN KEY (`room_id`) REFERENCES `rooms`(`id`)
    ON UPDATE CASCADE ON DELETE RESTRICT;
