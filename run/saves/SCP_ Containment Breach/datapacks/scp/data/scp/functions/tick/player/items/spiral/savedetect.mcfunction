execute store result score SaveNumberHave SaveNumberHave run clear @a minecraft:warped_fungus_on_a_stick 0
execute if score SaveNumberHave SaveNumberHave matches 0 run give @a[tag=!savecooldown] minecraft:warped_fungus_on_a_stick{display:{Name:"\"Save\""}}
execute if score SaveNumberHave SaveNumberHave matches 2.. run function scp:tick/player/items/spiral/save