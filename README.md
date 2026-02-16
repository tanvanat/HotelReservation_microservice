## Step 3: ให้ booking-service เรียก analytics-service (service-to-service)
> เวลา user กด “Book now” หรือ view โรงแรม → booking-service ส่ง event ไป analytics-service

## Architecture

```
Client
   ↓
API Gateway (8080)
   ↓
 ├── booking-service (8081)
 └── analytics-service (8082)
```

## ทดสอบ
   Frontend เรียกผ่าน gateway:
   - http://localhost:8080/api/hotels
   - http://localhost:8080/api/analytics/health

## เช็คว่า “เป็น microservice จริง” ยังไง

- booking-service deploy แยกได้ (docker build/run แยก)
- analytics-service deploy แยกได้
- DB แยกกัน (booking-db / analytics-db)
- คุยกันผ่าน network (http://analytics-service:8082)