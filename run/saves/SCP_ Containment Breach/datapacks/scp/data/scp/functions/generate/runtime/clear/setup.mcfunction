say Clearing...

fill 60 23 -41 88 38 -1 air
execute positioned 60 23 -41 run kill @e[dx=28,dy=16,dz=40]

execute positioned as @e[tag=saveslotmarker,tag=room3storage_1] run execute unless entity @e[tag=thisentityexiststoprotectsomething,distance=..5] run fill ~ ~ ~ ~47 ~17 ~64 air
execute positioned as @e[tag=saveslotmarker,tag=room3storage_1] run execute unless entity @e[tag=thisentityexiststoprotectsomething,distance=..5] run execute positioned ~-1 ~-1 ~-1 run kill @e[dx=48,dy=18,dz=65]

fill 80 41 -1 88 9 173 air
fill 80 41 -23 88 9 -185 air

summon minecraft:armor_stand 187 9 168 {Tags:["lczdeath","death"]}
#summon minecraft:marker x 9 168 {Tags:["hczdeath","death"]}
#summon minecraft:marker x 9 168 {Tags:["ezdeath","death"]}

scoreboard players set Event 049SL 0
scoreboard players set Event 049SLTime 0
tag @a remove 012d
tag @a remove 205d

kill @e[tag=SCP049]
tp @e[tag=SCP173] 23 -60 23