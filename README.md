# Жазбалар (NotesRelease)
№8 зертханалық жұмыс: «Мобильді қосымшаларды жариялау және сүйемелдеу».
Қарапайым қосымша: жазба қосу / жою. Негізгі мақсат - жариялау циклін көрсету.

## Іске қосу (Android Studio)
1. File -> Open -> `NotesRelease` папкасын таңдаңыз.
2. Sync аяқталғанша күтіңіз (интернет керек). Android Studio Gradle/AGP нұсқасын жаңартуды ұсынса - келісіңіз (Update).
3. Жоғарыдағы Run батырмасы арқылы іске қосыңыз.
4. Build variants: сол жақ төменгі Build Variants панелінен debug / staging / release таңдаңыз.

## Қандай файл қай тапсырмаға жатады
| Тапсырма | Қайда |
|----------|-------|
| 1 Аудит | docs/01-release-checklist.md |
| 2 Нұсқалау | app/build.gradle (verMajor...), docs/02-versioning.md |
| 3 Build variants | app/build.gradle, docs/03-build-variants.md, app/src/debug|staging/res |
| 4 R8 | app/build.gradle (minifyEnabled), app/proguard-rules.pro |
| 5 Қол қою | app/build.gradle (signingConfigs), keystore.properties.example, docs/05-signing.md |
| 6 AAB/APK | docs/06-delivery-formats.md |
| 7 Жариялау | өзіңіз: Play Console / RuStore / GitHub Releases (скриншот) |
| 8 Карточка | docs/08-store-listing.md, docs/privacy-policy.md |
| 9 Changelog | CHANGELOG.md, fastlane/metadata |
| 10 CI | .github/workflows/ci.yml |
| 11 CD | .github/workflows/release.yml |
| 12 Staged rollout | Play Console (скриншот), сипаттама есепте |
| 13 Мониторинг | docs/13-monitoring.md |
| 14 Hotfix | docs/14-hotfix.md |
| 15 Қолдау | docs/15-support.md |

## Командалар
```
gradle :app:assembleDebug      # debug APK
gradle :app:assembleRelease    # release APK (R8)
gradle :app:bundleRelease      # AAB
```
(Android Studio-да: Build -> Generate Signed App Bundle / APK.)
