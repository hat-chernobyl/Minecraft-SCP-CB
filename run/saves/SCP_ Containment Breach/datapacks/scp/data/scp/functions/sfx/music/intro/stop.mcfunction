execute if entity @e[tag=MusicHold,tag=!intro] run function scp:sfx/music/intro/run

execute if score Music IntroMusic matches 2740.. run function scp:sfx/music/intro/run

scoreboard players add Music IntroMusic 1