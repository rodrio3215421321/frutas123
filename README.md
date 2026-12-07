# One Piece Devil Fruits (Fabric 1.21.4)

Build:        ./gradlew build        (jar in build/libs)
Test client:  ./gradlew runClient

Requires JDK 21. If a dependency version does not resolve, copy the current values for 1.21.4
from https://fabricmc.net/develop (loom, loader, fabric-api, yarn) into build.gradle.kts.

## Playing
- Get a fruit: creative tab (Food & Drinks / Combat), or `/give @s onepiece_fruits:gomu_gomu_fruit`
  (also mera_mera_fruit, goro_goro_fruit, hie_hie_fruit, yami_yami_fruit), or `/fruit set gomu_gomu` (op).
- Right-click to eat it. One fruit per player.
- Keys (rebindable): K = list abilities, G = cycle selected ability, R = use selected ability,
  V = use the ultimate, F = toggle the strongest form. Pressing a toggle/channel ability again turns it off.
- Debug commands (op): `/fruit mastery <0-100>`, `/fruit clear`, `/fruit set <fruit>`.
- Water weakens fruit users (Weakness/Slowness/Mining Fatigue + stamina drain). Ice Floor (Hie Hie) negates it.

## Notes
- Data is saved to <world>/onepiece_fruits.dat on server stop.
- All projectiles share one entity type (onepiece_fruits:fruit_projectile) with no model; visuals are particles.
- Textures are generated placeholders; replace assets/onepiece_fruits/textures/*.
