use making_map;

create table if not exists `users` (
    `id` Bigint not null auto_increment,
    `email` VARCHAR(50) not null,
    `username` VARCHAR(50),
    `password` VARCHAR(255) not null,
    `role` tinyint not null,
    `one_time_token` VARCHAR(6),
    `one_time_expiry` timestamp default CURRENT_TIMESTAMP(),
    `created_at` timestamp default CURRENT_TIMESTAMP(),
    `update_at` timestamp default CURRENT_TIMESTAMP ON update CURRENT_TIMESTAMP(),
    `deleted_at` timestamp null default null,
    primary key (`id`),
    unique key `uk_email` (`email`),
    unique key `uk_username` (`username`)
) engine = InnoDB default CHARSET = utf8mb4 collate = utf8mb4_unicode_ci;

create table if not exists `maps` (
    `id` Bigint not null auto_increment,
    `user_id` Bigint not null,
    `thumbnail` TEXT not null,
    `name` VARCHAR(50) not null,
    `comment` VARCHAR(255),
    `map_options` TEXT,
    `post` boolean not null,
    `created_at` timestamp default CURRENT_TIMESTAMP(),
    `update_at` timestamp default CURRENT_TIMESTAMP ON update CURRENT_TIMESTAMP(),
    `deleted_at` timestamp null default null,
    primary key (`id`),
    constraint `fk_maps_user` foreign key (`user_id`) references `users`(`id`) on delete cascade
) engine = InnoDB default CHARSET = utf8mb4 collate = utf8mb4_unicode_ci;

create table if not exists `topographies` (
    `id` Bigint not null auto_increment,
    `map_id` Bigint not null,
    `name` VARCHAR(50) not null,
    `ground` TEXT not null,
    `scale` int,
    `created_at` timestamp default CURRENT_TIMESTAMP(),
    `update_at` timestamp default CURRENT_TIMESTAMP ON update CURRENT_TIMESTAMP(),
    `deleted_at` timestamp null default null,
    primary key (`id`),
    constraint `fk_topographies_map` foreign key (`map_id`) references `maps`(`id`) on delete cascade
) engine = InnoDB default CHARSET = utf8mb4 collate = utf8mb4_unicode_ci;

create table if not exists `roads` (
    `id` Bigint not null auto_increment,
    `map_id` Bigint not null,
    `name` VARCHAR(50) not null,
    `road` TEXT not null,
    `scale` int,
    `created_at` timestamp default CURRENT_TIMESTAMP(),
    `update_at` timestamp default CURRENT_TIMESTAMP ON update CURRENT_TIMESTAMP(),
    `deleted_at` timestamp null default null,
    primary key (`id`),
    constraint `fk_roads_map` foreign key (`map_id`) references `maps`(`id`) on delete cascade
) engine = InnoDB default CHARSET = utf8mb4 collate = utf8mb4_unicode_ci;

create table if not exists `buildings` (
    `id` Bigint not null auto_increment,
    `map_id` Bigint not null,
    `name` VARCHAR(50) not null,
    `mark` TEXT not null,
    `scale` int,
    `created_at` timestamp default CURRENT_TIMESTAMP(),
    `update_at` timestamp default CURRENT_TIMESTAMP ON update CURRENT_TIMESTAMP(),
    `deleted_at` timestamp null default null,
    primary key (`id`),
    constraint `fk_buildings_map` foreign key (`map_id`) references `maps`(`id`) on delete cascade
) engine = InnoDB default CHARSET = utf8mb4 collate = utf8mb4_unicode_ci;

create table if not exists `icons` (
    `id` Bigint not null auto_increment,
    `map_id` Bigint not null,
    `name` VARCHAR(50) not null,
    `mark` TEXT not null,
    `scale` int,
    `created_at` timestamp default CURRENT_TIMESTAMP(),
    `update_at` timestamp default CURRENT_TIMESTAMP ON update CURRENT_TIMESTAMP(),
    `deleted_at` timestamp null default null,
    primary key (`id`),
    constraint `fk_icons_map` foreign key (`map_id`) references `maps`(`id`) on delete cascade
) engine = InnoDB default CHARSET = utf8mb4 collate = utf8mb4_unicode_ci;

create table if not exists `favorites` (
    `id` Bigint not null auto_increment,
    `user_id` Bigint not null,
    `map_id` Bigint not null,
    `created_at` timestamp default CURRENT_TIMESTAMP(),
    `update_at` timestamp default CURRENT_TIMESTAMP ON update CURRENT_TIMESTAMP(),
    `deleted_at` timestamp null default null,
    primary key (`id`),
    constraint `fk_favorites_user` foreign key (`user_id`) references `users`(`id`),
    constraint `fk_favorites_map` foreign key (`map_id`) references `maps`(`id`) on delete cascade
) engine = InnoDB default CHARSET = utf8mb4 collate = utf8mb4_unicode_ci;