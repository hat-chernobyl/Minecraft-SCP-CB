item replace entity @a weapon.mainhand from block -27 -60 8 container.0
scoreboard players add @a HP 30
scoreboard players remove @a BleedingSev 2
execute if entity @p[scores={HP=100}] run title @p actionbar "You use the first aid kit. You fully recover."
execute if entity @p[scores={HP=..99}] run title @p actionbar "You use the first aid kit. feel better"
