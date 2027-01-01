#!/usr/bin/env bash
# Instala el APK en el emulador, recorre las tres pantallas y falla si la app se cierra.
set -euo pipefail

app=io.github.rodrigomonje_app.cielo
mkdir -p capturas

adb install -r -g apk/*.apk
adb emu geo fix -70.65 -33.45
adb logcat -c
adb shell am start -W -n "$app/com.kylecorry.trail_sense.main.MainActivity"

# Toca el centro del primer elemento cuyo texto coincide; no falla si no esta.
tocar() {
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1 || return 1
  local zona
  zona=$(adb shell cat /sdcard/ui.xml | tr '>' '\n' | grep -iE "text=\"($1)\"" | tail -1 \
    | sed -nE 's/.*bounds="\[([0-9]+),([0-9]+)\]\[([0-9]+),([0-9]+)\]".*/\1 \2 \3 \4/p')
  [ -n "$zona" ] || return 1
  read -r a b c d <<<"$zona"
  adb shell input tap $(((a + c) / 2)) $(((b + d) / 2))
}

capturar() {
  adb exec-out screencap -p >"capturas/$1.png"
  if ! adb shell pidof "$app" >/dev/null; then
    echo "::error::La app se cerro en: $1"
    adb logcat -d >capturas/registro.txt
    grep -A 40 'FATAL EXCEPTION' capturas/registro.txt || true
    exit 1
  fi
}

# El cielo se redibuja sin parar y uiautomator puede no lograr leerlo: en ese caso toca por posicion.
pestana() {
  tocar "$1" && return 0
  read -r ancho alto <<<"$(adb shell wm size | sed -nE 's/.*: ([0-9]+)x([0-9]+).*/\1 \2/p' | tail -1)"
  adb shell input tap $((ancho * $2 / 6)) $((alto * 917 / 1000))
}

sleep 12
capturar 1-inicio
for _ in 1 2 3; do
  tocar 'OK|I agree|Got it' && sleep 2 || break
done
sleep 5
capturar 2-cielo

pestana 'Astronomy' 3
sleep 6
capturar 3-astronomia

pestana 'Settings' 5
sleep 4
capturar 4-ajustes

pestana 'Sky' 1
sleep 5
capturar 5-cielo-de-vuelta

adb logcat -d >capturas/registro.txt
if grep -q 'FATAL EXCEPTION' capturas/registro.txt; then
  grep -A 40 'FATAL EXCEPTION' capturas/registro.txt
  exit 1
fi
adb shell dumpsys gfxinfo "$app" | head -30 >capturas/fluidez.txt
