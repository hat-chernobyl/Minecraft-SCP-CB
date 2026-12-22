scoreboard players set Event 1123EventP 3
function scp:events/1123/blind
execute positioned as @e[tag=1123tpfinal] run tp @a ~ ~ ~
playsound scp:1123.gunshot master @a ~ ~ ~ 1 1 1
scoreboard players set Zone InZone 0