scoreboard players set Zone InZone 12

execute if score Event 1123EventTime matches 0.. run execute positioned as @e[tag=officerpos2] run tp @e[tag=officer] ~ ~ ~ facing entity @p

execute if score Event 1123EventTime matches 160 run playsound scp:1123.officer3 master @a ~ ~ ~ 1 1 1

execute if score Event 1123EventTime matches 540 run function scp:events/1123/finish