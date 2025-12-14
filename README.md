## Resolución parte 1  
Se encuentra en la carpeta Parte1 en org.example.Parte1  

## Resolución parte 2  
Se encuentra en la carpeta Parte1 en org.example.Parte2  

En el archivo Main se encuentra la llamada al notificador web y mobile.  

## Pregunta parte 1  
How does the Factory Method allow client code to use different types of messages without knowing exactly which concrete class is being instantiated?  
El cliente trabaja únicamente con la abstracción Message, y el método fábrica se encarga de decidir qué implementación concreta crear (por ejemplo, EmailMessage o SMSMessage). De esta forma, el cliente invoca el comportamiento (send()) sin depender de clases concretas, logrando desacoplamiento, polimorfismo y facilidad para extender el sistema sin modificar el código cliente.  

## Pregunta parte 2  
How does the Abstract Factory ensure that once a platform is chosen (e.g., the MobilePlatformFactory), all created components (like MobileNotifier) are consistent with that platform?  
Abstract Factory garantiza la consistencia porque encapsula la elección de la plataforma en una fábrica concreta. Una vez que el sistema utiliza una fábrica específica (por ejemplo, MobilePlatformFactory), todas las creaciones de componentes se realizan a través de esa fábrica, y esta solo devuelve objetos pertenecientes a la misma familia de productos.
De esta manera, todos los componentes creados (como MobileNotifier) son compatibles entre sí y con la plataforma seleccionada, evitando mezclar implementaciones de distintas plataformas y manteniendo el código cliente desacoplado de las clases concretas.