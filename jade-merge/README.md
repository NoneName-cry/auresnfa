# Jade content for your existing mod

1. Copy `src/` into your repo (merge folders). Java goes to `src/main/java/com/jaderpg/`.
2. If your mod id is not `superenchants`, run: `python change_modid.py YOUR_MOD_ID`
   (check the id in `@Mod("...")` and in `neoforge.mods.toml`). Do this before copying.
3. In the constructor of your main mod class add one line:
   `com.jaderpg.JadeContent.init(modBus);`
   (use the name of your IEventBus parameter).
4. Open `lang_to_merge/en_us.json` and `ru_ru.json` and paste their lines into your
   own `assets/<modid>/lang/en_us.json` and `ru_ru.json`.
5. Push to GitHub, the existing workflow builds the single jar.
