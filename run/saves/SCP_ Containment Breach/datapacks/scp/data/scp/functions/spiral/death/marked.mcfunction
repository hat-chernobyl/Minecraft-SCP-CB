execute as @e[tag=106active] at @s run function scp:scps/scp106/despawn/leave
scoreboard players set @a Blink 100
tag @a add dead
clear @a minecraft:warped_fungus_on_a_stick
execute if entity @p[tag=notsaved] run scoreboard players set Difficulty Difficulty 3