#execute if entity @e[tag=lighttestingchamberkeycardnorth] run execute positioned ~2 ~1 ~6 run function scp:room/lighttestingchamber/north/keycard
#execute if entity @e[tag=lighttestingchamberkeycardeast] run execute positioned ~-6 ~1 ~2 run function scp:room/lighttestingchamber/east/keycard

execute positioned as @e[tag=lighttestingchamberkeycardnorth] run function scp:room/lighttestingchamber/north/keycard
execute positioned as @e[tag=lighttestingchamberkeycardeast] run function scp:room/lighttestingchamber/east/keycard

execute if entity @e[tag=SCP173,tag=glass] run function scp:events/lighttestingchamber/run