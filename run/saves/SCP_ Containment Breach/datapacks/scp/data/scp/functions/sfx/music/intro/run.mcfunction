function scp:sfx/music/stop
tag @e[tag=MusicHold] add intro

scoreboard players set Music IntroMusic 0

playsound scp:music.intro master @a ~ ~ ~ 1 1 1