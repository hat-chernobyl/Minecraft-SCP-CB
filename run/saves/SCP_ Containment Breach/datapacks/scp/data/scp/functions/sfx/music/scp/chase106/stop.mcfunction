execute if entity @e[tag=MusicHold,tag=!106chasemusic] run function scp:sfx/music/scp/chase106/run

execute if score Music 106ChaseMusic matches 616.. run function scp:sfx/music/scp/chase106/run

scoreboard players add Music 106ChaseMusic 1