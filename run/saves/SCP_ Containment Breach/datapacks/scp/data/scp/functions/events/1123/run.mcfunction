scoreboard players set Zone InZone 12

execute if score Event 1123EventTime matches 300 run execute positioned as @e[tag=1123door1] run fill ~ ~ ~ ~ ~1 ~ air

execute if score Event 1123EventTime matches 340 run playsound scp:1123.officer1 master @a ~ ~ ~ 1 1 1

execute if score Event 1123EventTime matches 380 run function scp:events/1123/blind
execute if score Event 1123EventTime matches 385 run execute positioned as @e[tag=1123tp] run tp @a ~ ~ ~

execute if score Event 1123EventTime matches 385.. run execute positioned as @e[tag=1123door2] run execute if block ~ ~ ~ scp:door860[open=true] run fill ~ ~ ~ ~ ~1 ~ air

execute positioned as @e[tag=1123door2] run execute if block ~ ~ ~ air run function scp:events/1123/officer