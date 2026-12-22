execute positioned as @e[tag=1123keycardnorth] run execute unless entity @p[tag=keycard] run function scp:room/1123/north/keycard
execute positioned as @e[tag=1123keycardeast] run execute unless entity @p[tag=keycard] run function scp:room/1123/east/keycard

execute if entity @p[nbt={SelectedItem:{id:"scp:scp1123"}}] run function scp:events/1123/tag

execute if entity @e[tag=room1123,tag=run] run function scp:events/1123/start
execute if score Event 1123EventP matches 1 run function scp:events/1123/run
execute if score Event 1123EventP matches 2 run function scp:events/1123/final
execute if score Event 1123EventP matches 1..2 run scoreboard players add Event 1123EventTime 1