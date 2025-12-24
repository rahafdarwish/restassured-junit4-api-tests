# Rest Assured API Test Project (JUnit4 + Maven)

Bu proje, Yazılım Test Mühendisliği ödevi kapsamında Rest Assured kullanarak API test otomasyonu geliştirmek için hazırlanmıştır.

## Kullanılan Teknolojiler
- Java 11
- Maven
- JUnit 4
- Rest Assured

## Test Edilen Servisler
### 1) GET - Weather API (Open-Meteo)
- Endpoint: `GET https://api.open-meteo.com/v1/forecast`
- Kontroller:
    - Status code = 200
    - Response body içinde `current_weather` alanları kontrolü
    - Response time < 4000 ms

### 2) POST - Echo API (Postman Echo)
- Endpoint: `POST https://postman-echo.com/post`
- Amaç: Ödev gereği POST + request body gereksinimini karşılamak (Weather API GET-only olduğu için)
- Kontroller:
    - Status code = 200
    - Gönderilen JSON’un response içinde `json.*` altında echo edildiğinin doğrulanması
    - Response time < 2000 ms

## Çalıştırma
IntelliJ üzerinden:
- `src/test/java` → Run All Tests

Maven ile:
- `mvn test`
