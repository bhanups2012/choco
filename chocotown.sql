/*
SQLyog Community v12.09 (64 bit)
MySQL - 8.0.32 : Database - misha
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`misha` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `misha`;

/*Table structure for table `add_dispatch_stock` */

DROP TABLE IF EXISTS `add_dispatch_stock`;

CREATE TABLE `add_dispatch_stock` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `product_id` int NOT NULL,
  `sub_product_id` int NOT NULL,
  `per_packing_weight` varchar(45) NOT NULL,
  `packing_type` varchar(45) NOT NULL,
  `unit` varchar(45) DEFAULT NULL,
  `date` varchar(45) NOT NULL,
  `updated_date` varchar(45) DEFAULT NULL,
  `add_or_dispatch` tinyint(1) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT '1',
  `create_date` varchar(45) DEFAULT NULL,
  `note` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '""',
  `dispatch_delete_notes` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `add_dispatch_stock` */

insert  into `add_dispatch_stock`(`id`,`user_id`,`product_id`,`sub_product_id`,`per_packing_weight`,`packing_type`,`unit`,`date`,`updated_date`,`add_or_dispatch`,`is_active`,`create_date`,`note`,`dispatch_delete_notes`) values (1,1,7,37,'12','BOX','5','2023-09-11',NULL,1,1,'2023-09-11 13:38',NULL,''),(2,1,7,37,'12','BOX','3','2023-09-11',NULL,2,0,'2023-09-11 13:39',NULL,'12_3_2,');

/*Table structure for table `hibernate_sequence` */

DROP TABLE IF EXISTS `hibernate_sequence`;

CREATE TABLE `hibernate_sequence` (
  `next_val` bigint DEFAULT NULL
) ENGINE=MyISAM DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `hibernate_sequence` */

/*Table structure for table `inventory_copy` */

DROP TABLE IF EXISTS `inventory_copy`;

CREATE TABLE `inventory_copy` (
  `id` int NOT NULL AUTO_INCREMENT,
  `product_id` int DEFAULT NULL,
  `sub_product_id` int DEFAULT NULL,
  `total_weight` varchar(45) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT '1',
  `name` varchar(45) DEFAULT NULL,
  `carat33` varchar(45) DEFAULT NULL,
  `carat25` varchar(45) DEFAULT NULL,
  `carat20` varchar(45) DEFAULT NULL,
  `box10` varchar(45) DEFAULT NULL,
  `box12` varchar(45) DEFAULT NULL,
  `box13` varchar(45) DEFAULT NULL,
  `box15` varchar(45) DEFAULT NULL,
  `box18` varchar(45) DEFAULT NULL,
  `box20` varchar(45) DEFAULT NULL,
  `box25` varchar(45) DEFAULT NULL,
  `box30` varchar(45) DEFAULT NULL,
  `box50` varchar(45) DEFAULT NULL,
  `bucket5` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `bucket20` varchar(45) DEFAULT NULL,
  `bucket25` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `inventory_copy` */

insert  into `inventory_copy`(`id`,`product_id`,`sub_product_id`,`total_weight`,`is_active`,`name`,`carat33`,`carat25`,`carat20`,`box10`,`box12`,`box13`,`box15`,`box18`,`box20`,`box25`,`box30`,`box50`,`bucket5`,`bucket20`,`bucket25`) values (1,7,37,'60.0',1,'Milk Choco Dip',NULL,NULL,NULL,NULL,'5.0',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

/*Table structure for table `product_slab` */

DROP TABLE IF EXISTS `product_slab`;

CREATE TABLE `product_slab` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(45) DEFAULT NULL,
  `display_name` varchar(45) DEFAULT NULL,
  `is_cartoon` tinyint(1) unsigned zerofill DEFAULT '0',
  `is_kg` tinyint(1) unsigned zerofill DEFAULT '0',
  `is_box` tinyint(1) unsigned zerofill DEFAULT '0',
  `is_bucket` tinyint(1) unsigned zerofill DEFAULT '0',
  `is_jar` tinyint(1) unsigned zerofill DEFAULT '0',
  `is_active` tinyint(1) unsigned zerofill DEFAULT '1',
  `price` varchar(255) DEFAULT NULL,
  `product_id` bigint DEFAULT NULL,
  `date` varchar(255) DEFAULT NULL,
  `packing_type` varchar(255) DEFAULT NULL,
  `sub_product_id` int DEFAULT NULL,
  `unit` int DEFAULT NULL,
  `updated_date` varchar(255) DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  `add_or_dispatch` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `product_slab` */

insert  into `product_slab`(`id`,`name`,`display_name`,`is_cartoon`,`is_kg`,`is_box`,`is_bucket`,`is_jar`,`is_active`,`price`,`product_id`,`date`,`packing_type`,`sub_product_id`,`unit`,`updated_date`,`user_id`,`add_or_dispatch`) values (1,'premium_compound_slabs','Premium Compound Slabs',1,1,0,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(2,'classic_compound_slabs','Classic Compound Slabs',1,1,0,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(3,'premium_compound_chips','Premium Compound Chips',1,1,0,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(4,'classic_chocolate_chips','Classic Chocolate Chips',1,1,0,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(5,'plane_bag','Plane Bag',0,1,1,1,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(6,'paste','Paste',0,1,0,1,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(7,'dips','Dips',0,1,0,1,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(8,'printed_vermicelli','Printed Vermicelli',0,1,1,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(9,'plain_vermicelli','Plain vermicelli',0,1,1,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(10,'bulk','Bulk',0,1,1,0,0,0,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(11,'dubai_emporer','Dubai Emporer',0,1,1,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(12,'rich_choco','Rich Choco',0,1,1,0,1,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(13,'kit_king','Kit King',0,1,1,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(14,'gold_shine','Gold Shine',0,1,1,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(15,'butterscotch','Butterscotch Nuts',0,1,1,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL),(16,'shanti_food','Shanti Food',0,1,0,0,0,1,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL);

/*Table structure for table `sub_product` */

DROP TABLE IF EXISTS `sub_product`;

CREATE TABLE `sub_product` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  `display_name` varchar(45) DEFAULT NULL,
  `price` tinyint DEFAULT '0',
  `product_id` tinyint(1) DEFAULT NULL,
  `is_active` tinyint(1) unsigned zerofill DEFAULT '1',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=64 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `sub_product` */

insert  into `sub_product`(`id`,`name`,`display_name`,`price`,`product_id`,`is_active`) values (2,'dark_compound','Dark Compound',0,1,1),(3,'milk_compound','Milk Compound',0,1,1),(4,'white_compound','White Compound',0,1,1),(5,'orange_compound','Orange Compound',0,1,1),(6,'mango_compound','Mango Compound',0,1,1),(7,'strawberry_compound','Strawberry Compound',0,1,1),(8,'blueberry_compound','Blueberry Compound',0,1,1),(9,'pineapple_compound','Pineapple Compound',0,1,1),(10,'dark_compound','Dark Compound',0,2,1),(11,'milk_compound','Milk Compound',0,2,1),(12,'white_slab','White Slab',0,2,1),(13,'milk_chips','Milk Chips',0,3,1),(14,'dark_chips','Dark Chips',0,3,1),(15,'orange_chips','Orange Chips',0,3,1),(16,'mango_chips','Mango Chips',0,3,1),(17,'strawberry_chips','Strawberry Chips',0,3,1),(18,'blueberry_chips','Blueberry Chips',0,3,1),(19,'pineapple_chips','Pineapple Chips',0,3,1),(20,'pista_chips','Pista Chips',0,3,1),(21,'milk_chips','Milk Chips',0,4,1),(22,'dark_chips','Dark Chips',0,4,1),(23,'white_chips','White Chips',0,4,1),(24,'milk_chips','Milk Chips',0,5,1),(25,'dark_chips','Dark Chips',0,5,1),(26,'white_chips','White Chips',0,5,1),(27,'orange_chips','Orange Chips',0,5,1),(28,'mango_chips','Mango Chips',0,5,1),(29,'strawberry_chips','Strawberry Chips',0,5,1),(30,'blueberry_chips','Blueberry Chips',0,5,1),(31,'pineapple_chips','Pineapple Chips',0,5,1),(32,'pista_chips','Pista Chips',0,5,1),(33,'dark_paste','Dark Paste',0,6,1),(34,'milk_paste','Milk Paste',0,6,1),(35,'white_paste','White Paste',0,6,1),(36,'hazelnut_spread','Hazelnut Spread',0,6,1),(37,'milk_choco_dip','Milk Choco Dip',0,7,1),(38,'dark_dip','Dark Choco Dip',0,7,1),(39,'malai_dip','Malai Choco Dip',0,7,1),(40,'rainbow','Rainbow',0,8,1),(41,'dark','Dark',0,8,1),(42,'rainbow','Rainbow',0,9,1),(43,'dark','Dark',0,9,1),(44,'rainbow','Rainbow',0,10,1),(45,'dark','Dark',0,10,1),(46,'dubai_box','Dubai Box',0,11,1),(47,'jar','jar',0,11,1),(48,'milk','Milk',0,12,1),(49,'malai','Malai',0,12,1),(50,'milk','Milk',0,14,1),(51,'strawberry','Strawberry',0,14,1),(52,'orange','Orange',0,14,1),(53,'dark_white','Dark & White',0,14,1),(54,'assorted_gift','Assorted Gift',0,14,1),(55,'Nuts','nuts',0,15,1),(56,'milk_cream','Milk Cream',0,16,1),(57,'mix_fruit_cream','Mix Fruit Cream',0,16,1),(58,'mango_cream','Mango Cream',0,16,1),(59,'pineapple_cream','Pineapple Cream',0,16,1),(60,'white_cream','White Cream',0,16,1),(61,'strawberry_cream','Strawberry Cream',0,16,1),(62,'watermelon_cream','Watermelon Cream',0,16,1),(63,'kit_king','Kit King',0,13,1);

/*Table structure for table `user_detail` */

DROP TABLE IF EXISTS `user_detail`;

CREATE TABLE `user_detail` (
  `user_id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(45) NOT NULL,
  `name` varchar(255) NOT NULL,
  `contact` varchar(45) DEFAULT NULL,
  `role` varchar(45) NOT NULL,
  `emp_id` varchar(45) NOT NULL,
  `username` varchar(255) DEFAULT NULL,
  `is_active` tinyint(1) DEFAULT '1',
  PRIMARY KEY (`user_id`)
) ENGINE=MyISAM AUTO_INCREMENT=116 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/*Data for the table `user_detail` */

insert  into `user_detail`(`user_id`,`password`,`name`,`contact`,`role`,`emp_id`,`username`,`is_active`) values (1,'Q2hvY290b3duQDEyMw==','System Super User','test12','sa,a,as,ds','test','superAdmin',1),(2,'Q2hvY290b3du','dispatch_user','9090909090','ds','ds_1234','ds_user',1),(3,'Q2hvY290b3du','add_stock','99090909009','as','122326','as_user',1),(4,'Q2hvY290b3du','admin','9090909090','a,as,ds','admin_134','admin',1);

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
