function scp:sfx/music/stop
tag @e[tag=MusicHold] add storage

scoreboard players set Music 939Music 0

playsound scp:music.storage master @a ~ ~ ~ 1 1 1