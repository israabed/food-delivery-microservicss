 Food Delivery Microservices System

هذا المشروع عبارة عن نظام توصيل طلبات طعام، مبني باستخدام *معمارية الميكروسيرفيس* (Microservices Architecture).  
كل خدمة مستقلة ولها وظيفة خاصة، ويتم التواصل بينها باستخدام REST APIs.

---

 Customer Service

- *الوصف*: إدارة معلومات وتسجيل الزبائن.
- *Build*:

- *Endpoints*:
- POST /customers — تسجيل زبون جديد  
- GET /customers/{id} — جلب بيانات الزبون

---

 Restaurant Service

- *الوصف*: إدارة المطاعم.
- *Build*:

- *Endpoints*:
- POST /restaurants — إضافة مطعم  
- GET /restaurants — عرض جميع المطاعم

---

 Item Service

- *الوصف*: عرض الأطعمة داخل كل مطعم.
- *Build*:

- *Endpoints*:
- GET /items?restaurantId=1 — عرض عناصر قائمة الطعام حسب المطعم

---

##  Order Service

- *الوصف*: إدارة الطلبات التي يضعها الزبائ- *Endpoints*:
- POST /orders — إنشاء طلب  
- GET /orders/customer/{id} — عرض طلبات زبون

---

## Delivery Service

- *الوصف*: تعيين مندوب توصيل لكل طلب وتتبع الحالة.
- *Build*:ن


- *Endpoints*:
- POST /delivery — تعيين مندوب  
- GET /delivery/{orderId} — تتبع الطلب

---

##  Testing

- استخدمنا *Postman* لاختبار جميع الخدمات.
- مثال طلب:
```json
POST /orders
{
"customerId": 1,
"restaurantId": 2,
"itemIds": [3, 5],
"address": "Gaza City - Tal Al Hawa"
}





.
- *Build*:
