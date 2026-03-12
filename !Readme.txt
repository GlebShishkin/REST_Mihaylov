 пример REST сервиса (Артем Михайлов Уроки 34-37)
  https://github.com/codekitchen-spring-course/lesson-37

 Изменяется таблица "posts" в бд localhost:5434/codekitchen
 Таблица "posts" создается в бд автоматически (через @Table(name="posts"))

 Запросы для Postman лежат в rest-example.http
 Примеры:
1) Добавить запись: POST http://localhost:8080/api/posts
{
  "author": "Michael Bury",
  "title": "New Spring feature!!!"
}

2) Получить клиента с id (если id не существует - будет exception):
GET http://localhost:8080/api/posts/5