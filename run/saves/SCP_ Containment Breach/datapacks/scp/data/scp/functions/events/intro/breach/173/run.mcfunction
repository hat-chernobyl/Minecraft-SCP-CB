scoreboard players add Intro Breach173Time 1

execute if score Intro Breach173Time matches 1 run playsound scp:intro.what master @a ~ ~ ~ 1 1 1

execute if score Intro Breach173Time matches 10 run execute as @e[tag=UlgrinB] at @s run tp @s ~ ~ ~ facing entity @e[tag=173PropB,limit=1]

execute if score Intro Breach173Time matches 12.. run execute as @e[tag=173Escape] at @s run tp @s ~0.052 ~ ~ facing entity @e[tag=173PropB,limit=1]

execute if score Intro Breach173Time matches 80 run tag @a add Blind
execute if score Intro Breach173Time matches 80 run playsound scp:general.flicker master @a ~ ~ ~ 1 1 1
execute if score Intro Breach173Time matches 85 run tp @e[tag=173PropB] 76 25 -6 facing 78 25 -6
execute if score Intro Breach173Time matches 90 run tag @a remove Blind

execute if score Intro Breach173Time matches 240 run tag @a add Blind
execute if score Intro Breach173Time matches 240 run playsound scp:general.flicker master @a ~ ~ ~ 1 1 1
execute if score Intro Breach173Time matches 245 run function scp:events/intro/breach/173/end
execute if score Intro Breach173Time matches 250 run tag @a remove Blind

execute if score Intro Breach173Time matches 251.. run scoreboard players set Intro173 IntroP 101