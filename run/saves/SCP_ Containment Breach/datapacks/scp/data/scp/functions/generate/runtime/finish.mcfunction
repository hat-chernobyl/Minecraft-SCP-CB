#and finally, get rid of the markers (they suck)
kill @e[tag=RowMarker,tag=!x,tag=!Base]
kill @e[tag=RoomMarker,tag=!x,tag=!Base]

execute if entity @e[tag=luka] run say luka

tag @e[tag=SCP173] remove breakglass

place template scp:menu/start 5 -59 3

scoreboard players set @e[tag=BDoor] BDoorTime 64
scoreboard players set @e[tag=room2tesla_lcz] TeslaCoil 36