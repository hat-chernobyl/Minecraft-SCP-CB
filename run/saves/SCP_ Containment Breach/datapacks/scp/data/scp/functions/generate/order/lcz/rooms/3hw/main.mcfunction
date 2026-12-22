#939
execute as @e[tag=3hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/3hw/939/clear

#pipes (depricated)
#execute store result score Room GenerateRoom run random value 1..2
#execute as @e[tag=3hw,tag=generic,limit=1,sort=random] at @s run function scp:generate/order/lcz/rooms/3hw/pipes/clear