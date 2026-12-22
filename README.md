# Kolintar — Horror Mod

Хоррор мод для Minecraft **1.21.1** на **Fabric API** с **Geckolib**.

## Возможности

- 👻 **Беспокойный дух** (Ghost) — существо с Geckolib-анимациями (idle / walk / attack), охотится на игрока
- 😈 **Демон Колинтар** (Demon) — более сильный противник (40 HP, броня)
- 😱 **Система jump scare** — ночью или в темноте с вероятностью раз в 10 секунд:
  - страшный звук (wither / ghast / ender dragon)
  - частицы `sculk_soul` и пепел
  - эффект **Dread** (Ужас) на 10 секунд
  - с шансом 40% рядом появляется дух
- 🌫️ **Естественный спавн** обоих существ в любых биомах в темноте
- 🎵 **Проклятая шкатулка** (Cursed Music Box) — предмет, при использовании которого вызывается дух
- 🌐 Локализация: English + Русский

## Требования

- Minecraft 1.21.1
- Fabric Loader 0.16+
- Fabric API 0.116.12+1.21.1
- Geckolib 4.9.2 (fabric)
- Java 21+

## Сборка

```bash
# Нужен Gradle 9.x (wrapper будет сгенерирован командой ниже один раз)
gradle wrapper
./gradlew build
```

Готовый мод: `build/libs/kolintar-1.0.0.jar` — закиньте в папку `mods` клиент с Fabric.

Запуск клиента для разработки:

```bash
./gradlew runClient
```

## Структура

```
src/main/java/net/eristkeineapple/kolintar/
├── KolintarMod.java            # главный класс мода
├── KolintarModClient.java      # клиентская инициализация (рендеры)
├── entity/
│   ├── ModEntities.java        # регистрация существ
│   ├── custom/                 # GhostEntity, DemonEntity (Geckolib)
│   ├── model/                  # GeoModel для существ
│   └── renderer/               # GeoEntityRenderer
├── event/HorrorEvents.java     # jump scare система и спавн
├── effect/ModEffects.java      # эффект Dread
└── item/                       # Cursed Music Box
src/main/resources/assets/kolintar/
├── geo/                        # Geckolib-модели (.geo.json)
├── animations/                 # анимации (.animation.json)
├── textures/                   # текстуры (заглушки, можно заменить)
└── lang/                       # локализация
```

## Кастомизация

- **Текстуры** — замените `textures/entity/ghost.png`, `demon.png` (64×64) и `textures/item/cursed_music_box.png` (16×16) своими.
- **Модели и анимации** — редактируйте JSON в `geo/` и `animations/` (удобно через Blockbench с плагином Geckolib).
- **Звуки** — мод использует ванильные звуки Minecraft. Для своих добавьте `.ogg` в `assets/kolintar/sounds/` и зарегистрируйте `SoundEvent`.
- **Баланс** — характеристики существ в `createGhostAttributes()` / `createDemonAttributes()`, частота jump scare — `SCARE_INTERVAL_TICKS` и шанс в `HorrorEvents`.
