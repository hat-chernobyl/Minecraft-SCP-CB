function scp:sfx/music/stop
tag @e[tag=MusicHold] add 205music

scoreboard players set Music 205Music 0

playsound scp:music.205 master @a ~ ~ ~ 1 1 1