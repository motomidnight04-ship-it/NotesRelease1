# 13. Мониторинг (Firebase Crashlytics)

Қосу қадамдары:
1. https://console.firebase.google.com ішінде жоба жасап, Android қосымшасын `kz.lab.notesrelease` атымен тіркеңіз.
2. `google-services.json` файлын `app/` папкасына салыңыз (репозиторийге салмаңыз немесе жеке репозиторий қолданыңыз).
3. Android Studio: Tools -> Firebase -> Crashlytics -> "Add Crashlytics to your app" (плагиндер мен тәуелділіктерді өзі қосады).
4. Тестілік крэш: батырма немесе код `throw new RuntimeException("Test Crash");` - қосымшаны іске қосып, консольден табыңыз.
5. R8 қосулы кезде Crashlytics `mapping.txt` файлын автоматты жүктейді, стектрейс оқылатын болады.

Ескертулер (кемінде 2):
- crash-free users 99%-дан төмен түссе.
- Жаңа критикалық қате пайда болса.

Android Vitals (Play Console -> Quality -> Android vitals): ANR, іске қосылу уақыты, крэш көрсеткіштерін қараңыз.
