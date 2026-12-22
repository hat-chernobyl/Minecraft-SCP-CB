function scp:sfx/scp/scp049/idle/detect

function scp:scps/door/049/run

scoreboard players set @s SCP049See 0
execute as @p at @s facing entity @e[tag=SCP049] feet positioned ~ ~1.63 ~ positioned ^ ^ ^0.75 run function scp:scps/scp049/look/detect

execute if entity @p[tag=!dead,distance=..1,gamemode=adventure] run function scp:spiral/death/scp/049