INSERT INTO settings (id, per_kill_point, pos1, pos2, pos3, pos4, pos5, pos6, pos7)
VALUES (1, 1, 10, 6, 5, 4, 3, 2, 1)
ON DUPLICATE KEY UPDATE id = id;
