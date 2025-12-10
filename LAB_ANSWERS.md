# Ответы на вопросы лабораторных работ

## Лабораторная работа 6. Toast уведомления

### Вопрос 1: Перечислите варианты при разработке приложения под ОС Android, в которых использование уведомлений Toast оправдано.

**Ответ:**
1. **Краткие информационные сообщения** - когда нужно показать пользователю краткую информацию, которая не требует сохранения (например, "Сообщение отправлено", "Файл сохранен")
2. **Обратная связь о действиях пользователя** - подтверждение выполнения действия (например, "Элемент удален", "Настройки сохранены")
3. **Предупреждения о некритичных ошибках** - когда нужно сообщить об ошибке, но не критичной (например, "Проверьте подключение к интернету")
4. **Отладочная информация** - во время разработки для быстрого вывода информации без логирования
5. **Подсказки и подсказки** - краткие инструкции или подсказки для пользователя
6. **Валидация форм** - сообщения о неправильно заполненных полях
7. **Статус операций** - информирование о текущем состоянии длительных операций

### Вопрос 2: Можно ли сделать отображение Toast уведомления на базе собственной разметки? Каким классом это обеспечивается?

**Ответ:**
Да, можно создать Toast с собственной разметкой. Для этого используется метод `Toast.setView()` или создание кастомного Layout и передача его в конструктор Toast.

Пример:
```kotlin
val layout = layoutInflater.inflate(R.layout.custom_toast, null)
val toast = Toast(applicationContext)
toast.view = layout
toast.duration = Toast.LENGTH_LONG
toast.show()
```

Или более современный подход с использованием `Toast.makeText()` и последующей установкой кастомного view через `toast.view = customView`.

**Класс:** `Toast` с методом `setView()` или прямым присваиванием свойства `view`.

### Вопрос 3: Каким параметром регулируется время отображения уведомления на экране?

**Ответ:**
Время отображения Toast уведомления регулируется параметром `duration` в методе `Toast.makeText()`.

Доступные константы:
- `Toast.LENGTH_SHORT` - короткое отображение (около 2 секунд)
- `Toast.LENGTH_LONG` - длительное отображение (около 3.5 секунд)

Пример:
```kotlin
Toast.makeText(context, "Сообщение", Toast.LENGTH_SHORT).show()
Toast.makeText(context, "Сообщение", Toast.LENGTH_LONG).show()
```

**Важно:** Точное время отображения определяется системой Android и может незначительно отличаться на разных устройствах.

---

## Лабораторная работа 7. Push-уведомления

### Вопрос 1: Объясните принцип работы push-нотификаций.

**Ответ:**
Принцип работы push-нотификаций в Android:

1. **Создание уведомления:**
   - Приложение создает объект `Notification` через `NotificationCompat.Builder`
   - Задаются обязательные элементы: иконка, заголовок, текст
   - Опционально добавляются действия, приоритет, звук, вибрация

2. **Отображение:**
   - Уведомление передается в систему через `NotificationManager.notify()`
   - Система Android отображает уведомление в панели уведомлений
   - Уведомление остается в панели до тех пор, пока пользователь не взаимодействует с ним

3. **Взаимодействие:**
   - При нажатии на уведомление запускается `PendingIntent`
   - `PendingIntent` может открыть Activity, запустить Service или BroadcastReceiver
   - Пользователь может удалить уведомление свайпом или через действия в уведомлении

4. **Каналы уведомлений (Android 8.0+):**
   - Для Android 8.0 и выше необходимо создавать каналы уведомлений
   - Каждый канал имеет свои настройки (важность, звук, вибрация)
   - Пользователь может управлять настройками каналов в системных настройках

### Вопрос 2: Как с помощью программы возможно отследить была ли push нотификация доставлена пользователю?

**Ответ:**
Отследить доставку push-нотификации можно несколькими способами:

1. **Использование BroadcastReceiver:**
   - Регистрация `BroadcastReceiver` для события `NotificationManager.ACTION_NOTIFICATION_LISTENER_SETTINGS`
   - Отслеживание статуса доставки через системные события

2. **Использование NotificationListenerService (требует специальных разрешений):**
   - Создание сервиса, наследующего `NotificationListenerService`
   - Переопределение метода `onNotificationPosted()` для отслеживания показанных уведомлений
   - Требует разрешения `BIND_NOTIFICATION_LISTENER_SERVICE` и явного включения пользователем в настройках

3. **Логирование и аналитика:**
   - Логирование времени создания и отправки уведомления
   - Использование аналитических сервисов (Firebase Analytics, Google Analytics)
   - Отслеживание открытий уведомлений через `PendingIntent`

4. **Использование Firebase Cloud Messaging (FCM):**
   - FCM предоставляет callback'и для отслеживания доставки
   - `FirebaseMessagingService.onMessageSent()` - уведомление отправлено
   - `FirebaseMessagingService.onSendError()` - ошибка отправки

**Пример с NotificationListenerService:**
```kotlin
class MyNotificationListenerService : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        // Уведомление было показано
        Log.d("Notification", "Notification posted: ${sbn.notification}")
    }
}
```

### Вопрос 3: Как изменить разметку отображения push-нотификации?

**Ответ:**
Изменить разметку push-нотификации можно следующими способами:

1. **Использование RemoteViews:**
   - Создание кастомного layout XML файла
   - Использование `RemoteViews` для создания кастомного view
   - Установка через `NotificationCompat.Builder.setCustomContentView()`, `setCustomBigContentView()`, `setCustomHeadsUpContentView()`

**Пример:**
```kotlin
val remoteViews = RemoteViews(packageName, R.layout.custom_notification)
remoteViews.setTextViewText(R.id.title, "Заголовок")
remoteViews.setTextViewText(R.id.text, "Текст")

val builder = NotificationCompat.Builder(this, CHANNEL_ID)
    .setSmallIcon(R.mipmap.ic_launcher)
    .setCustomContentView(remoteViews) // Для обычного размера
    .setCustomBigContentView(remoteViews) // Для развернутого вида
```

2. **Использование стилей уведомлений:**
   - `NotificationCompat.BigTextStyle` - для длинного текста
   - `NotificationCompat.BigPictureStyle` - для больших изображений
   - `NotificationCompat.InboxStyle` - для списка элементов
   - `NotificationCompat.MessagingStyle` - для сообщений чата

**Пример:**
```kotlin
val bigTextStyle = NotificationCompat.BigTextStyle()
    .bigText("Очень длинный текст уведомления...")

val builder = NotificationCompat.Builder(this, CHANNEL_ID)
    .setSmallIcon(R.mipmap.ic_launcher)
    .setStyle(bigTextStyle)
```

**Класс:** `RemoteViews` для полностью кастомной разметки, или стили `NotificationCompat.*Style` для стандартных расширенных уведомлений.

### Вопрос 4: Push-нотификация всегда должна отображаться на экране пользователя или возможно использование невидимых push-нотификаций?

**Ответ:**
Push-нотификации **не всегда** должны отображаться на экране. Возможны следующие варианты:

1. **Видимые уведомления:**
   - Отображаются в панели уведомлений
   - Пользователь видит иконку, заголовок, текст
   - Используются для важной информации, требующей внимания пользователя

2. **Невидимые/Фоновые уведомления:**
   - Можно создать уведомление с минимальным приоритетом (`PRIORITY_MIN`)
   - Уведомление может быть "тихим" (без звука и вибрации)
   - Используется для фоновой синхронизации, обновления данных
   - В Android 8.0+ можно использовать "тихие" каналы уведомлений

3. **Скрытые уведомления:**
   - Уведомление создается, но не показывается пользователю
   - Используется для внутренней логики приложения
   - Можно установить `setShowWhen(false)` и минимальный приоритет

**Пример невидимого уведомления:**
```kotlin
val builder = NotificationCompat.Builder(this, CHANNEL_ID)
    .setSmallIcon(R.mipmap.ic_launcher)
    .setContentTitle("Фоновая синхронизация")
    .setPriority(NotificationCompat.PRIORITY_MIN) // Минимальный приоритет
    .setSilent(true) // Без звука
```

**Важно:** Начиная с Android 8.0, система может ограничивать показ невидимых уведомлений для экономии батареи.

### Вопрос 5: Перечислите, что нужно иметь разработчику, чтобы начать использование push-нотификаций.

**Ответ:**
Для начала использования push-нотификаций разработчику необходимо:

1. **Базовые компоненты Android:**
   - `NotificationManager` - для управления уведомлениями
   - `NotificationCompat.Builder` - для создания уведомлений (из библиотеки AndroidX)
   - `PendingIntent` - для действий при нажатии на уведомление

2. **Разрешения в AndroidManifest.xml:**
   ```xml
   <uses-permission android:name="android.permission.POST_NOTIFICATIONS" /> <!-- Android 13+ -->
   <uses-permission android:name="android.permission.VIBRATE" /> <!-- Для вибрации -->
   ```

3. **Каналы уведомлений (Android 8.0+):**
   - Создание `NotificationChannel` с уникальным ID
   - Настройка важности канала
   - Регистрация канала через `NotificationManager.createNotificationChannel()`

4. **Зависимости в build.gradle:**
   ```kotlin
   implementation("androidx.core:core-ktx:1.10.1")
   implementation("androidx.appcompat:appcompat:1.6.1")
   ```

5. **Для облачных push-уведомлений (FCM):**
   - Проект в Firebase Console
   - `google-services.json` файл в проекте
   - Зависимость `com.google.firebase:firebase-messaging`
   - Сервер для отправки уведомлений (или использование Firebase Console)

6. **Минимальные требования:**
   - Минимальный SDK версии, поддерживающей нужные функции
   - Тестовое устройство или эмулятор для проверки

**Минимальный пример:**
```kotlin
// Создание канала (Android 8.0+)
val channel = NotificationChannel(CHANNEL_ID, "Channel", NotificationManager.IMPORTANCE_DEFAULT)
val notificationManager = getSystemService(NotificationManager::class.java)
notificationManager.createNotificationChannel(channel)

// Создание уведомления
val builder = NotificationCompat.Builder(this, CHANNEL_ID)
    .setSmallIcon(R.mipmap.ic_launcher)
    .setContentTitle("Заголовок")
    .setContentText("Текст")

// Показ уведомления
notificationManager.notify(NOTIFY_ID, builder.build())
```

---

## Примечания

- Все примеры кода реализованы в проекте
- Для тестирования уведомлений на Android 13+ необходимо запросить разрешение `POST_NOTIFICATIONS` во время выполнения
- Каналы уведомлений создаются один раз и остаются до переустановки приложения

