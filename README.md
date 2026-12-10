# Super Enchants — 30 зачарований (Minecraft Java 26.3, NeoForge)

## Как получить .jar (через GitHub, без программ на ПК)
1. Зарегистрируйся на github.com и создай новый репозиторий (New repository).
2. Распакуй архив. В репозитории нажми "uploading an existing file" и перетащи **всё содержимое** папки superenchants (включая папку .github). Нажми Commit changes.
3. Открой вкладку **Actions** и дождись зелёной галочки (несколько минут).
4. Открой этот запуск, внизу в Artifacts скачай **superenchants-jar** и распакуй.
5. Положи .jar в папку `.minecraft/mods` (Win+R → `%appdata%\.minecraft`). NeoForge для 26.3: версия 26.3.0.100 или новее.

Если на вкладке Actions пусто: Add file → Create new file, имя `.github/workflows/build.yml`, вставь содержимое этого файла из архива.
Если сборка красная: открой запуск, скопируй текст ошибки и пришли в чат.

## Как получить зачарования
Стол зачарований, жители, сундуки или команда (нужны читы):
`/enchant @s superenchants:excavator_6x6`

Shift во время копания — ломать только один блок.

| Название | Предмет | Макс. | Что делает | ID |
|---|---|---|---|---|
| Бур 3x3 | Кирка | I | копает 3x3 | `superenchants:excavator_3x3` |
| Бур 6x6 | Кирка | I | копает 6x6 | `superenchants:excavator_6x6` |
| Жилокоп | Кирка | I | ломает всю рудную жилу (до 64 блоков) | `superenchants:vein_miner` |
| Экскаватор | Лопата | I | лопата копает 3x3 | `superenchants:shovel_3x3` |
| Дровосек | Топор | I | рубит всё дерево (до 128 брёвен) | `superenchants:lumberjack` |
| Турбо | Кирка | V | копает быстрее | `superenchants:haste` |
| Длинная рука | Кирка | III | ломает и ставит блоки дальше | `superenchants:long_arm` |
| Учёный | Кирка | III | больше опыта из руды | `superenchants:scholar` |
| Ночное зрение | Шлем | I | постоянное ночное зрение | `superenchants:night_eye` |
| Подводный шахтёр | Шлем | III | быстрее копает под водой | `superenchants:deep_miner` |
| Жабры | Шлем | III | дольше дышишь под водой | `superenchants:gills` |
| Живучесть | Нагрудник | V | +2 сердца за уровень | `superenchants:vitality` |
| Бастион | Нагрудник | III | больше защиты | `superenchants:bulwark` |
| Закалка | Нагрудник | III | больше твёрдости брони | `superenchants:hardened` |
| Огнеупорность | Нагрудник | I | защита от огня и лавы | `superenchants:fire_ward` |
| Регенерация | Нагрудник | II | здоровье восстанавливается | `superenchants:regrowth` |
| Якорь | Нагрудник | IV | меньше отбрасывает | `superenchants:anchor` |
| Великан | Нагрудник | III | ты становишься больше | `superenchants:giant` |
| Гном | Нагрудник | II | ты становишься меньше | `superenchants:dwarf` |
| Стремительность | Поножи | III | быстрее бег | `superenchants:swiftness` |
| Тихая поступь | Поножи | III | быстрее крадёшься | `superenchants:shadow_step` |
| Силач | Поножи | III | больше урона | `superenchants:titan` |
| Везунчик | Поножи | III | больше удачи | `superenchants:lucky` |
| Прыгун | Ботинки | III | выше прыжки | `superenchants:leaper` |
| Мягкая посадка | Ботинки | IV | меньше урона от падения (на 4 уровне нет вовсе) | `superenchants:soft_landing` |
| Альпинист | Ботинки | I | заходишь на блок без прыжка | `superenchants:climber` |
| Мороз | Меч | III | замедляет врага | `superenchants:frost` |
| Яд | Меч | III | отравляет врага | `superenchants:venom` |
| Гром | Меч | I | удар молнии по врагу | `superenchants:thunder` |
| Ярость | Меч | III | быстрее удары | `superenchants:frenzy` |
