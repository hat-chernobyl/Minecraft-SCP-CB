execute as @e[tag=keycardmarker] at @s run function scp:door/keycard/door/close/east/east
playsound scp:door.checkpoint_door master @a ~ ~ ~ 1 1 1

tag @p remove keyaccept
tag @p remove keydeny
tag @p remove keydeny1
tag @p remove keydeny2
tag @p remove keydeny3
tag @p remove keydeny4
tag @p remove keycard
tag @p remove holdkeycard
tag @p remove keyerror