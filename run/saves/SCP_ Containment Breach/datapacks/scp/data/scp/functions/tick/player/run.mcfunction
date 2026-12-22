#RUN
tag @s remove Sprinting
scoreboard players add @s[scores={sprint=0}] StaminaGain 1
tag @s[scores={Stamina=..1}] remove HasStamina
execute if score @s StaminaGain matches 2.. run function scp:tick/player/sprint/stamina/gain
execute if score @s sprint matches 1.. run function scp:tick/player/sprint/run

#ITEMS

tag @s[tag=dead] add savecooldown

function scp:tick/player/items/detect
function scp:tick/player/items/spiral/determine

execute store result score BlinkNumberHave BlinkNumberHave run clear @a minecraft:carrot_on_a_stick 0
execute if score BlinkNumberHave BlinkNumberHave matches 0 run give @a minecraft:carrot_on_a_stick{display:{Name:"\"Blink\""}}
execute if score BlinkNumberHave BlinkNumberHave matches 2.. run function scp:tick/player/items/spiral/blink
execute unless score Difficulty Difficulty matches 3 run function scp:tick/player/items/spiral/savedetect

#DEATH
execute as @p[tag=tpdeathmarker] at @s run tp @s @e[tag=DeathMarker,limit=1]

execute if entity @s[gamemode=!adventure] run function scp:tick/player/creative
execute if entity @s[gamemode=adventure] run function scp:tick/player/adventure
execute if entity @s[scores={save=1..}] run function scp:spiral/save/pre
execute if entity @s[tag=!dead,scores={blink=1..}] run function scp:tick/player/blink/blink