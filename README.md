# Equestria Villages (Forge 1.20.1 + GeckoLib)

Мод заменяет ВСЕХ жителей на пони: в деревнях, из яиц призыва, при лечении зомби-жителей.
Пони сохраняют всё поведение жителей (профессии, торговля, кровати, работа, размножение, раиды).

## Сборка
Нужна Java 17.

    ./gradlew build          (Windows: gradlew.bat build)

Готовый мод: `build/libs/equestria-1.0.0.jar` -> в папку `mods` рядом с GeckoLib 4.x для 1.20.1.
Тест из IDE/консоли: `./gradlew runClient`.

## Структура
- `entity/PonyVillager` - житель на GeckoLib (walk/idle), звуки, окрас по UUID (8 вариантов)
- `event/VillagerReplacer` - подмена ванильного жителя пони (сохраняет NBT: профессию, сделки, возраст)
- `client/*` - рендерер, модель, поворот головы
- `assets/equestria/geo|animations|textures` - 3D-модель, анимации, текстуры 64x64
- `assets/equestria/sounds*` - синтезированные звуки (7 голосов x 6 звуков), сейчас используется голос `pony`

## Заменить звуки / модель
Положите свои `.ogg` под теми же именами (`pony_idle.ogg` и т.д.) в `assets/equestria/sounds/entity/`.
Модель и текстуры можно открыть в Blockbench (формат Bedrock/GeckoLib) и доработать.
