# 5. Қосымшаға қол қою

## Keystore жасау (бір рет)
```
keytool -genkeypair -v -keystore notes-release.jks -alias notes ^
  -keyalg RSA -keysize 2048 -validity 10000
```
(Android Studio: Build -> Generate Signed App Bundle / APK -> Create new... арқылы да болады.)

Сосын `keystore.properties.example` файлын `keystore.properties` деп көшіріп, толтырыңыз.

## Upload key мен App signing key айырмашылығы (Play App Signing)
- **App signing key** - қосымшаны пайдаланушыларға жеткізетін НЕГІЗГІ кілт. Оны Google өзі сақтайды.
- **Upload key** - сіздің кілтіңіз: онымен Google-ге жүктейтін файлға қол қоясыз, Google оны тексеріп, өз кілтімен қайта қол қояды.
- Upload key жоғалса: Play Console арқылы Google-ден жаңа upload key-ді тіркеуді сұрауға болады, қосымшаны жаңартуға болады.
- Play App Signing ҚОСЫЛМАҒАН болып, кілт жоғалса: қосымшаны ЖАҢАРТУ МҮМКІН ЕМЕС - жаңа applicationId-мен жаңа қосымша ретінде шығару керек, пайдаланушылар жоғалады.

## Keystore қайда сақталады
- Жұмыс компьютерінде репозиторийден тыс папкада (мысалы `C:\keys\`), `.gitignore`-да `*.jks` тұр.
- Резервтік көшірме: құпия сөз менеджері + шифрланған флешка / жеке бұлт.
- CI-де: base64 түрінде GitHub Secrets ішінде (`KEYSTORE_BASE64`).
