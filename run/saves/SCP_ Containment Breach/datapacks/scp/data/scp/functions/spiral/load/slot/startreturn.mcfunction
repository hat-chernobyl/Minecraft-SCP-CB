execute store result score #items temp run data get entity @s data.Inventory
clear @a
execute if score #items temp matches 1.. positioned -7 -60 23 run function scp:spiral/load/slot/returnitem
kill @s
execute as @p at @s run function scp:spiral/save/storeinv