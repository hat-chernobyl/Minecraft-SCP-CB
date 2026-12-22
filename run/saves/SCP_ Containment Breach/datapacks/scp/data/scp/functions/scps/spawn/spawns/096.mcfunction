execute as @p at @s run execute unless entity @e[tag=SCP096,distance=..34] run tag @s add spawnscp
execute if entity @p[tag=spawnscp] run tp @e[tag=SCP096,tag=Active] ~ ~ ~ facing ~1 ~ ~

tag @p remove spawnscp