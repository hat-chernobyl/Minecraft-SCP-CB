execute positioned as @e[tag=survroomkeycardeast,tag=!forceopen] run function scp:room/survroom/east/keycard
execute positioned as @e[tag=survroomkeycardupeast,tag=!forceopen] run function scp:room/survroom/east/keycard

#it is reverse because the keycard entity's direction is correspondant to the room, not their assigned door's direction
execute as @e[tag=survroomkeycardeast,tag=forceopen] at @s run execute positioned ~ ~-1 ~ run function scp:door/open/north
execute as @e[tag=survroomkeycardupeast,tag=forceopen] at @s run execute positioned ~ ~-1 ~ run function scp:door/open/north

execute if block ~7 ~5 ~-1 scp:scplever[powered=true] run function scp:room/survroom/lever/on
execute if block ~7 ~5 ~-1 scp:scplever[powered=false] run function scp:room/survroom/lever/off