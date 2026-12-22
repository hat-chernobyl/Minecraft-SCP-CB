#tag rooms with rooms to the left/right
execute as @e[tag=2hw,tag=generic] at @s run function scp:generate/order/lcz/rooms/2hw/tag/tag

#storeroom
execute as @e[tag=2hw,tag=generic,tag=!NoBigRoom,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/970/clear

#970
execute as @e[tag=2hw,tag=generic] at @s run function scp:generate/order/lcz/rooms/2hw/tag/find
execute as @e[tag=2hw,tag=generic,tag=!NoBigRoom,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/storeroom/clear

#surv
execute as @e[tag=2hw,tag=generic] at @s run function scp:generate/order/lcz/rooms/2hw/tag/find
execute as @e[tag=2hw,tag=generic,tag=!NoBigRoom,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/surv/clear

#hallway 0
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/hallway0/clear

#hallway 1
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/hallway1/clear

#hallway 2
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/hallway2/clear

#hallway 3
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/hallway3/clear

#hallway 4
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/hallway4/clear

#hallway 5
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/hallway5/clear

#light testing chamber
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/lighttestingchamber/clear

#containment room 5
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/cont5/clear

#scp 1123
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/1123/clear

#storage chamber
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/storage/clear

#012
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/012/clear

#teslacoil (at least one!)
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/teslacoil/clear

#security gateway (at least one!)
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/securitygate/clear

#last 3 rooms (1)
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/random/run

#last 3 rooms (2)
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/random/run

#last 3 rooms (3)
execute as @e[tag=2hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/2hw/random/run