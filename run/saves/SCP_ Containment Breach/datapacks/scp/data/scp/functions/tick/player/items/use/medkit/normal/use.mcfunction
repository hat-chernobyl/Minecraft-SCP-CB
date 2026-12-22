scoreboard players set @a medkit 0
execute if entity @p[scores={HP=100}] run title @p actionbar "You do not need to use the first aid kit."
execute if entity @p[scores={HP=..99}] run function scp173:items/use/medkit/normal/recover