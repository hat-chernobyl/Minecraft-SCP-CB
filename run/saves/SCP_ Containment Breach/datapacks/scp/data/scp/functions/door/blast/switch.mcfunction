tag @s add switch

execute if entity @s[tag=switch,tag=closed] run function scp:door/blast/tag/open

execute if entity @s[tag=switch,tag=open] run function scp:door/blast/tag/close

scoreboard players set @s BDoorTime 0