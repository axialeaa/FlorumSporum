<!--suppress HtmlDeprecatedAttribute -->
<div align=center>

![Juvenile spore blossom in a lush caves biome, watermark saying "Alexia"](https://raw.githubusercontent.com/axialeaa/Axialeaa-BrandingAssets/refs/heads/main/MODS/FlorumSporum/cover.png)

<!-- FAPI -->
<a href=https://modrinth.com/mod/fabric-api>
<img alt="fabric-api" height="64" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/requires/fabric-api_vector.svg">
</a>

<!-- GitHub -->
<a href=https://github.com/axialeaa/FlorumSporum>
<img alt="github" height="64" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/available/github_vector.svg">
</a>

<!-- Gallery -->
<a href=https://modrinth.com/mod/florum-sporum/gallery>
<img alt="modrinth-gallery" height="64" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/documentation/modrinth-gallery_vector.svg">
</a>

<!-- Ko-Fi -->
<a href=https://ko-fi.com/axialeaa>
  <img alt="kofi-singular" height="64" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy-minimal/donate/kofi-singular_vector.svg">
</a>

<!-- Discord -->
<a href=https://discord.gg/hfVmpeQhe8>
  <img alt="discord-singular" height="64" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy-minimal/social/discord-singular_vector.svg">
</a>

# 📝 Features

</div>
<div align=left>

- Spore Blossoms can anchor to any supporting surface, including on walls and floors.
- Spore Blossoms have 4 growth stages. They slowly grow when anchored to a Moss Block, 
  but can be forcefully accelerated with Bone Meal.
  - Using Bone Meal on the final growth stage drops a new one.
- Just like Big Dripleaves, Spore Blossom petals recoil when an entity comes into contact
  with them. After some time, they will begin to unfurl.
- Spore particles have more advanced restrictions for being emitted: they must have an
  unblocked line-of-sight to the Spore Blossom itself.
- Spore Blossoms can be crafted into Pink Dye, or cut on a cutting board in [Farmer's Delight](https://modrinth.com/mod/farmers-delight-refabricated).
- Spore Blossoms can be reduplicated using Bone Meal at their final growth stage.

</div>
<div align=center>

## 🎨 Customization

There are a number of gamerules for you to use to make your playthroughs just as you'd like
them to be! They each must be prefixed with the namespace `florum-sporum` in commands.

|          Registry Identifier          | Description                                                                                                                                                           | Default Value | Value Bounds |
|:-------------------------------------:|:----------------------------------------------------------------------------------------------------------------------------------------------------------------------|:-------------:|:------------:|
| `spore_blossom_entity_check_interval` | Spore blossom unfurling time after entity leaves. Time (in ticks) from when an entity stops touching the spore blossom, to when it begins unfurling.                  |      60       |    1...∞     |                                                 
|     `spore_blossom_growth_chance`     | Spore blossom growth chance per random-tick. Requires support from a block in tag `#florum-sporum:spore_blossom_can_grow_on`. Set to 0 to disable random-tick growth. |      0.1      |  0.0...1.0   |                                                                  
|    `spore_blossom_unfurl_interval`    | Time between spore blossom unfurling stages. Time (in ticks) between each of the 4 unfurling stages.                                                                  |      10       |    1...∞     |
|      `spore_particle_raycasting`      | Spore particles require unblocked raycast. Spores will only be emitted from the spore blossom if the path outward from the spore blossom is completely unblocked.     |     true      | true, false  |

<img src="https://raw.githubusercontent.com/axialeaa/Axialeaa-BrandingAssets/refs/heads/main/MODS/no%20ai.png" width="20%" alt="Proudly 100% Human"/>

</div>