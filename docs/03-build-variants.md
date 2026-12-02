# 3-4. Жинақ нұсқалары және оңтайландыру

| Нұсқа | applicationId | API мекенжайы | Белгіше түсі |
|-------|---------------|---------------|--------------|
| debug | kz.lab.notesrelease.debug | dev.example.com | қызыл |
| staging | kz.lab.notesrelease.staging | staging.example.com | сары |
| release | kz.lab.notesrelease | api.example.com | көк |

Үш нұсқаны бір телефонға бір мезгілде орнатуға болады (applicationId әртүрлі).

Құпиялар `keystore.properties` файлында (репозиторийде жоқ) не CI Secrets-те сақталады.

## R8 нәтижесін салыстыру
Команда: `gradle :app:assembleDebug :app:assembleRelease` (қол қоймай-ақ жиналады)

| | Debug | Release (R8) |
|---|-------|--------------|
| APK өлшемі | ___ MB | ___ MB |

(Android Studio: Build -> Analyze APK арқылы өлшемді көріңіз; өз сандарыңызды жазыңыз.)

`mapping.txt` орны: `app/build/outputs/mapping/release/mapping.txt` - әр релизден кейін сақтаңыз
(Crashlytics-ке не архивке), әйтпесе крэш стектрейсін оқу мүмкін емес.
