execute positioned as @e[tag=survroomkeycardnorth,tag=!forceopen] run function scp:room/survroom/north/keycard
execute positioned as @e[tag=survroomkeycardupnorth,tag=!forceopen] run function scp:room/survroom/north/keycard

#it is reverse because the keycard entity's direction is correspondant to the room, not their assigned door's direction
execute as @e[tag=survroomkeycardnorth,tag=forceopen] at @s run execute positioned ~ ~-1 ~ run function scp:door/open/east
execute as @e[tag=survroomkeycardupnorth,tag=forceopen] at @s run execute positioned ~ ~-1 ~ run function scp:door/open/east

execute if block ~-1 ~5 ~-7 scp:scplever[powered=true] run function scp:room/survroom/lever/on
execute if block ~-1 ~5 ~-7 scp:scplever[powered=false] run function scp:room/survroom/lever/off

execute if entity @e[tag=room2sl,tag=door] run function scp:room/survroom/door