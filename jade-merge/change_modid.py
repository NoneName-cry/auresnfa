"""Usage: python change_modid.py YOUR_MOD_ID
Renames the namespace of the jade content if your mod id is not 'superenchants'."""
import os, sys
old, new = "superenchants", sys.argv[1]
for root, dirs, files in os.walk("."):
    for f in files:
        if f.endswith((".json", ".java")):
            p = os.path.join(root, f)
            t = open(p, encoding="utf-8").read()
            if old in t:
                open(p, "w", encoding="utf-8").write(t.replace(old, new))
for base in ("src/main/resources/assets", "src/main/resources/data"):
    a, b = os.path.join(base, old), os.path.join(base, new)
    if os.path.isdir(a) and not os.path.exists(b):
        os.rename(a, b)
print("done")
