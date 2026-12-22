#randomly generate first
execute store result score Room GenerateRoom run random value 1..2

#summon our victim.
summon minecraft:armor_stand ~ ~ ~ {Tags:["TempRoomDeterminer","go"]}

#now, it will decide what it will be depending on the rooms adjacent to it. to exist, or to not
execute if entity @e[dz=-400,tag=de,dx=-400,tag=a,tag=north] run tag @e[tag=TempRoomDeterminer] add deadendnorth
execute if entity @e[dz=400,tag=de,dx=-400,tag=a,tag=south] run tag @e[tag=TempRoomDeterminer] add deadendsouth
execute positioned ~ ~ ~1 run execute if entity @e[tag=chw,tag=south,dz=400,dx=-400,tag=a] run tag @e[tag=TempRoomDeterminer] add deadendsouth
execute positioned ~ ~ ~-1 run execute if entity @e[tag=chw,tag=north,dz=-400,dx=-400,tag=a] run tag @e[tag=TempRoomDeterminer] add deadendnorth
execute if entity @e[tag=de,tag=south,dz=400,dx=-400,tag=a] run tag @e[tag=TempRoomDeterminer] add deadendsouth
execute if entity @e[tag=de,tag=north,dz=-400,dx=-400,tag=a] run tag @e[tag=TempRoomDeterminer] add deadendnorth
execute if entity @e[tag=LCZRow5,distance=..2] run tag @e[tag=TempRoomDeterminer] add deadendnorth
execute if entity @e[tag=LCZRow5Left,distance=..2] run tag @e[tag=TempRoomDeterminer] add deadendsouth
execute if entity @e[tag=4hw,dz=-18] run tag @e[tag=TempRoomDeterminer] remove go
execute if entity @e[tag=4hw,dz=18] run tag @e[tag=TempRoomDeterminer] remove go
execute if entity @e[tag=3hw,tag=north,dz=18] run tag @e[tag=TempRoomDeterminer] remove go
execute if entity @e[tag=3hw,tag=south,dz=-18] run tag @e[tag=TempRoomDeterminer] remove go

execute if entity @e[tag=LCZRow5,distance=..2] run tag @e[tag=TempRoomDeterminer] add endfound
execute if entity @e[tag=LCZRow5Left,distance=..2] run tag @e[tag=TempRoomDeterminer] add endfound

execute if entity @e[tag=LCZRow4,distance=..2] run tag @e[tag=TempRoomDeterminer] add endfound
execute if entity @e[tag=LCZRow4Left,distance=..2] run tag @e[tag=TempRoomDeterminer] add endfound

execute if entity @e[tag=3hw,tag=north,dz=-18] run tag @e[tag=TempRoomDeterminer] add delete
execute if entity @e[tag=3hw,tag=south,dz=18] run tag @e[tag=TempRoomDeterminer] add delete
execute if entity @e[tag=chw,tag=westnorth,dz=-18] run tag @e[tag=TempRoomDeterminer] add delete
execute if entity @e[tag=chw,tag=westsouth,dz=18] run tag @e[tag=TempRoomDeterminer] add delete

execute if entity @e[tag=RoomMarker,distance=..1] run tag @e[tag=TempRoomDeterminer] add skip

#choose its fate
execute if entity @e[tag=TempRoomDeterminer,tag=!go] run scoreboard players set Room GenerateRoom 2
execute if entity @e[tag=TempRoomDeterminer,tag=!go,tag=!endfound,tag=!deadendnorth] run scoreboard players set Room GenerateRoom 2
execute if entity @e[tag=TempRoomDeterminer,tag=!go,tag=!endfound,tag=deadendnorth] run scoreboard players set Room GenerateRoom 2
execute if entity @e[tag=TempRoomDeterminer,tag=!go,tag=!endfound,tag=!deadendsouth] run scoreboard players set Room GenerateRoom 2
execute if entity @e[tag=TempRoomDeterminer,tag=!go,tag=!endfound,tag=deadendsouth] run scoreboard players set Room GenerateRoom 2
execute if entity @e[tag=TempRoomDeterminer,tag=go,tag=!delete,tag=!skip,tag=deadendnorth,tag=!endfound] run execute store result score Room GenerateRoom run random value 1..3
execute if entity @e[tag=TempRoomDeterminer,tag=go,tag=!delete,tag=!skip,tag=deadendsouth,tag=!endfound] run execute store result score Room GenerateRoom run random value 1..3
execute if entity @e[tag=TempRoomDeterminer,tag=go,tag=!delete,tag=!skip,tag=deadendsouth,tag=!endfound] run execute if score Room GenerateRoom matches 3 run scoreboard players set Room GenerateRoom 4

execute if entity @e[tag=TempRoomDeterminer,tag=!go,tag=!delete,tag=!skip,tag=deadendnorth,tag=!endfound] run execute store result score Room GenerateRoom run random value 2..3
execute if entity @e[tag=TempRoomDeterminer,tag=!go,tag=!delete,tag=!skip,tag=deadendsouth,tag=!endfound] run execute store result score Room GenerateRoom run random value 2..3
execute if entity @e[tag=TempRoomDeterminer,tag=!go,tag=!delete,tag=!skip,tag=deadendsouth,tag=!endfound] run execute if score Room GenerateRoom matches 3 run scoreboard players set Room GenerateRoom 4

execute if entity @e[tag=deadendnorth,tag=endfound] run scoreboard players set Room GenerateRoom 3
execute if entity @e[tag=deadendsouth,tag=endfound] run scoreboard players set Room GenerateRoom 4
execute if entity @e[tag=TempRoomDeterminer,tag=skip,tag=!endfound] run scoreboard players set Room GenerateRoom 5

execute if entity @e[tag=TempRoomDeterminer,tag=delete] run scoreboard players set Room GenerateRoom 0