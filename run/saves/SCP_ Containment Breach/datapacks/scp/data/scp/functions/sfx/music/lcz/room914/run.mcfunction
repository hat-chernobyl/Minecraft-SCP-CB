function scp:sfx/music/stop
tag @e[tag=MusicHold] add 914music

scoreboard players set Music 914Music 0

playsound scp:music.914 master @a ~ ~ ~ 1 1 1