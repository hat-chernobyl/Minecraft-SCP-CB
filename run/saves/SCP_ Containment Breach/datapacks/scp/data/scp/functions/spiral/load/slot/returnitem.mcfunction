
execute store result score #slot temp run data get entity @s data.Inventory[0].Slot

data remove entity @s data.Inventory[0].Slot

data merge block ~ ~ ~ {Items:[]}

data modify block ~ ~ ~ Items append from entity @s data.Inventory[0]

execute as @p run function scp:spiral/load/slot/give_correct_slot

data remove entity @s data.Inventory[0]

scoreboard players remove #items temp 1

execute if score #items temp matches 1.. run function scp:spiral/load/slot/returnitem