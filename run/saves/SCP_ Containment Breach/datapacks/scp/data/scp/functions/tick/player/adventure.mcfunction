#SPEED & BLOCK REACH
#
attribute @s[tag=!Sprinting] minecraft:generic.movement_speed base set 0.0638236605
attribute @s[tag=Sprinting,tag=HasStamina] minecraft:generic.movement_speed base set 0.1036294698
attribute @s[tag=Sprinting,tag=!HasStamina] minecraft:generic.movement_speed base set 0.0446765624
attribute @s forge:block_reach base set 2.5

#BLINK
scoreboard players add Blink BlinkTime 1
execute if entity @s[tag=!Blind] run function scp:tick/player/blink/notblind
execute if entity @s[tag=Blind] run function scp:tick/player/blink/blind

execute if score Intro IntroP matches 99.. run effect give @s minecraft:darkness infinite 1 true
effect give @s minecraft:jump_boost infinite 128 true
effect give @a minecraft:saturation infinite 255 true

tag @a add shock