# Home energy monitor (STM32)

A system that measures home electricity use and controls appliances from a touch screen or an Android app.

## How it works

```
PZEM meter -> STM32F407 <-> UART <-> Raspberry Pi Zero <-> Firebase <-> Android app
                  |
             Touch screen
```

- The STM32F407 reads voltage, current, power, energy and frequency from a PZEM meter.
- It shows the values on an ILI9341 touch screen and keeps time with a DS3231 clock. The firmware uses FreeRTOS.
- The Raspberry Pi Zero sends readings to Firebase and sends device commands and the threshold back to the STM32.
- The Android app shows the readings and controls three devices.

## Files

| Path | Content |
|---|---|
| `CODE STM32/STM32_PZEM/` | STM32F407VE firmware (STM32CubeMX, IAR) |
| `CODE RASPBERRY ZERO/UART.py` | Sends meter readings to Firebase |
| `CODE RASPBERRY ZERO/UART2.py` | Sends device commands to the STM32 |
| `CODE APP/ENERGYHOME/` | Android app |

## Settings

Create a Firebase project with a Realtime Database, then:

1. Copy the example file and fill in your own values. The copy is ignored by Git.

   ```bash
   cp "CODE RASPBERRY ZERO/firebase_config.example.py" "CODE RASPBERRY ZERO/firebase_config.py"
   ```

2. Download `google-services.json` from Firebase and put it in `CODE APP/ENERGYHOME/app/`.

## Run

- **STM32:** open `CODE STM32/STM32_PZEM/EWARM/Project.eww` in IAR Embedded Workbench, then build and flash.
- **Raspberry Pi:** install the packages, then run `UART.py` and `UART2.py`.

  ```bash
  pip install pyserial pyrebase
  ```

- **Android app:** open `CODE APP/ENERGYHOME` in Android Studio.
