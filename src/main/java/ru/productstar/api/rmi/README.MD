## Описание
Этот README файл содержит информацию о классах пакета `ru.productstar.api.rmi` проекта HomeWorkApi

## Классы
- `RMIConfig` : Класс конфигурации для настройки сервера RMI по работе с книгами (обмен идёт с использованием SSL/TLS )
- `service.BookServiceRmiImpl` : Класс реализующий RMI-интерфейс по работе с книгами 
- `LocalhostSSLServerSocketFactory` : Кастомный фактори для RMI, с включением SSL, чтобы RMI-сервер поднимался только на IP 127.0.0.1 , а на других IP - нет   
- `RmiPreDestroy` : Класс для корректного закрытия RMI-сервера