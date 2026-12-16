# Version 1.3

Update to Animal Pens 2.6.0.

- Every animal shows what it drops when attacked, or that it is protected.
- Interactions are ordered like vanilla animals: feeding, products, extras, attack, ambient sound.
- Each interaction is in its own file (`animal_interactions/<entity>/<interaction>.json`), so datapacks can override a single interaction.
- Gummy Bear feeding, Sweetish Fish bucketing and the Primordial Frog froglight are only listed for the matching mob variant.
- Trilocarises, Sea Pigs and Gossamer Worms rest still on the aquarium floor instead of swimming in the middle.
- Mob animations are registered through the Animal Pen addon API.
- Works with Alex's Caves Continued as well as the original Alex's Caves.
- Fixed Gummy Bear potion digesting giving only one jelly bean when it is dropped on the ground.
