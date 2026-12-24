#!/usr/bin/env bash
# Подготовка машины GitHub Codespaces для занятия «Т5.Б1.2 Состояние и жизненный цикл».
# Запускается один раз при создании машины (postCreateCommand в devcontainer.json).
# Скрипт скачивает Android SDK и принимает его лицензию: https://developer.android.com/studio/terms
set -euo pipefail
cd "$(dirname "$0")/.."
PROJECT="ПР_Состояние/pokrytie-app"
SDK="${ANDROID_HOME:?не задана переменная ANDROID_HOME}"
ARCHIVE="commandlinetools-linux-17093898_latest.zip"
SHA1="004febf4fc1c08a429c3a8bb9811ce5b48c69652"

if [ ! -x "$SDK/cmdline-tools/latest/bin/sdkmanager" ]; then
  echo "Скачивание инструментов Android SDK..."
  TMP="$(mktemp -d)"
  curl -fsSL -o "$TMP/$ARCHIVE" "https://dl.google.com/android/repository/$ARCHIVE"
  echo "$SHA1  $TMP/$ARCHIVE" | sha1sum -c -
  unzip -q "$TMP/$ARCHIVE" -d "$TMP"
  mkdir -p "$SDK/cmdline-tools"
  mv "$TMP/cmdline-tools" "$SDK/cmdline-tools/latest"
fi

echo "Установка платформы Android..."
# «yes» завершается с ошибкой, когда sdkmanager закрывает ввод, поэтому pipefail здесь отключен
( set +o pipefail; yes | "$SDK/cmdline-tools/latest/bin/sdkmanager" --licenses > /dev/null )
"$SDK/cmdline-tools/latest/bin/sdkmanager" "platforms;android-37.2" "build-tools;36.0.0" "platform-tools" > /dev/null

echo "Первая сборка: скачиваются библиотеки, это занимает несколько минут..."
cd "$PROJECT"
# После загрузки репозитория из Windows файл gradlew теряет право на запуск и может получить чужие концы строк
sed -i 's/\r$//' gradlew
chmod +x gradlew
./gradlew assembleDebug

echo
echo "Готово. Перейдите в папку проекта: cd \"$PROJECT\", затем проверьте первое задание: ./gradlew z1"
