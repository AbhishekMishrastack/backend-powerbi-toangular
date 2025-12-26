
insert into product(id,name,brand,category) values
(1,'Soap','Dove','Personal Care'),
(2,'Shampoo','Clinic Plus','Hair Care'),
(3,'Facewash','Ponds','Personal Care');
insert into region(id,name) values(1,'North'),(2,'South');
insert into store(id,name,region_id) values(1,'StoreA',1),(2,'StoreB',2),(3,'StoreC',1);
insert into sale(id,product_id,store_id,date,quantity,sale_value) values
(1,1,1,'2024-01-10',10,100),(2,2,2,'2024-05-15',5,200),(3,3,3,'2023-03-12',8,160),
(4,1,2,'2023-07-22',12,240),(5,2,1,'2023-11-05',7,140);
