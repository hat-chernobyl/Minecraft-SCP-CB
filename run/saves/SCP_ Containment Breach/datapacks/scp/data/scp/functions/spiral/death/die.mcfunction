tag @a remove tpdeathmarker
tag @e[tag=SCP106] remove 106activated

scoreboard players set Intro BreachAlarm 999999
scoreboard players set Zone InZone 0
stopsound @a
title @a times 0 99999 5
title @a title {"text":"\uE000"}
tp @a 8 -63.125 8

execute unless score Difficulty Difficulty matches 3 run schedule function scp:spiral/load/run 200t
execute if score Difficulty Difficulty matches 3 run schedule function scp:spiral/load/keter 200t

playsound minecraft:ambient.nether_wastes.mood master @a ~ ~ ~ 1 1 1

effect clear @a minecraft:blindness