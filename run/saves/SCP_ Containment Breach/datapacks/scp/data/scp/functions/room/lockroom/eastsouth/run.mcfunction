particle minecraft:smoke ~-7 ~ ~-7 0 -0.5 0 1 20
particle minecraft:smoke ~-3 ~ ~-3 0 -0.5 0 1 20
particle minecraft:smoke ~-3 ~ ~-7 0 -0.5 0 1 20
particle minecraft:smoke ~-7 ~ ~-3 0 -0.5 0 1 20

execute if block ~ ~-1 ~ oak_wood run function scp:room/lockroom/eastsouth/on

execute unless block ~ ~1 ~ oak_wood run execute positioned ~-5 ~ ~-5 run function scp:scps/spawn/spawns/173

execute positioned ~-2 ~ ~-2 run function scp:room/lockroom/eastsouth/detect