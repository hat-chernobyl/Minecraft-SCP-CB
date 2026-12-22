scoreboard players set @a smallmedkit 0
execute if entity @p[scores={HP=100}] run title @p actionbar "You do not need to use the first aid kit."
execute if entity @p[scores={HP=..99}] run function scp173:items/use/medkit/small/recover
execute if entity @p[scores={HP=100}] run title @p actionbar "You use the first aid kit. You fully recover."
execute if entity @p[scores={HP=..99}] run title @p actionbar "You use the first aid kit. feel better"