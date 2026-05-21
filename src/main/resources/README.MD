## Описание
Этот README файл содержит информацию о ресурсных файлах проекта HomeWorApi
## Ключевые файлы
- `application.properties` : Основной файл настроек (для демонстрационного профиля `dev`)
- `initialQa.sql` : SQL скрипт для создания Рабочих таблиц (если отсутствуют)
- `dataQa.sql` : SQL скрипт для регистрации начального пользователя `system` с паролём `manager` если такой ещё не зарегистрирован 
### Хранилища сертификатов
- `ssl/testkeystore.jks` : Тестовое хранилище для https самоподписанных сертфикатов (ключ springrest)
- `ssl/testkeystore.jks` : Тестовое хранилище для rmi самоподписанных сертфикатов (ключ keyforrmi)
- `ssl/ssl_for_rmi_truststore.jks` : Тестовое хранилище для rmi доверенных сертфикатов (открытый ключ keyforrmi для клиентов)

## Вспомогательные файлы (для примеров использования)
- `url_sample.txt` : Текстовый файл с примерами (для Windows) вызова REST методов с использованием curl

## Примечания
- У хранилищ пароль `changeit` . В хранилище для https брать ключ с алиасом `springrest` с паролём ключа `changeit`.
В хранилищах для rmi брать ключ с алиасом `keyforrmi` с паролём ключа `changeit`.

## Создание хранилищ сертификатов для RMI
- Создаем keystore с самоподписанным сертификатом keyforrmi

`keytool -genkey -alias keyforrmi -keystore ssl_for_rmi_keystore.jks -storepass changeit -keypass changeit -keyalg RSA -dname "CN=MySSLCertificatForRmi" -ext san=ip:127.0.0.1,dns:localhost -validity 10000`

- Экспорт сертификата по псевдониму keyforrmi

`keytool -export -alias keyforrmi -keystore ssl_for_rmi_keystore.jks -storepass changeit -file rmi_open_key.cer`

- Импортируем сертификат keyforrmi в ssl_for_rmi_truststore.jks

`keytool -import -alias keyforrmi -file rmi_open_key.cer -keystore ssl_for_rmi_truststore.jks -storepass changeit` 