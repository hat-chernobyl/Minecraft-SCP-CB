execute if score Intro IntroP matches 1 run execute if entity @a[nbt={SelectedItem:{id:"minecraft:written_book"}}] run scoreboard players set Intro IntroP 2

execute if score Intro IntroP matches 2.. run scoreboard players add Intro IntroPTime 1

execute if score Intro IntroP matches 2..9 run function scp:events/intro/breach/start/otherescort

execute if score Intro IntroPTime matches 60 run playsound scp:character.ulgrin.1 master @a ~ ~ ~ 1 1 1

execute if score Intro IntroPTime matches 288 run function scp:events/intro/breach/start/cell

execute if score Intro IntroP matches 3 run function scp:events/intro/breach/start/guards/cell

execute if entity @e[tag=Escort2,tag=go] run execute if score Intro IntroP matches 4..9 run function scp:events/intro/breach/start/escort

execute if score @e[tag=Escort2,limit=1] IntroP matches 6..9 run function scp:events/intro/breach/start/playercheck

execute if score @e[tag=Escort2,limit=1] IntroP matches 10 run function scp:events/intro/breach/start/proceed

execute if score @e[tag=Escort2,limit=1] IntroP matches 11..15 run function scp:events/intro/breach/start/arrived

execute if score Intro IntroP matches 12 run execute positioned 5 29 -27 run execute if entity @p[dx=1.25,dz=1.25] run function scp:events/intro/breach/start/chamber173/enter

execute if score Intro IntroP matches 13..15 run execute as @e[tag=PropGuard3] at @s run tp @s ~ ~ ~ facing entity @p

execute if score Intro IntroP matches 13 run function scp:events/intro/breach/start/chamber173/franklin

execute if score Intro IntroP matches 14 run function scp:events/intro/breach/start/chamber173/franklintime

execute if score Intro IntroP matches 15..16 run function scp:events/intro/breach/start/chamber173/breach






#0.13775