scoreboard players set @a save 0

execute if entity @s[tag=!nosave] run function scp:spiral/save/run
execute if entity @s[tag=nosave] run title @a actionbar "Quick saving is disabled."