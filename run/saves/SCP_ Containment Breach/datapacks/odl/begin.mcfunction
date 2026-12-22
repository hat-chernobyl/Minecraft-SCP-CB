scoreboard players set Difficulty Difficulty 0
gamerule doEntityDrops false
gamerule doTileDrops false
place template scp:menu/dark 6 -60 6
fillbiome 9 -57 9 7 -59 7 minecraft:crimson_forest
tp @p 8 -49 8
playsound scp:intro.fall master @a 8 -49 8 1 1 1
schedule function scp:events/intro/menu/order/fall 32t
kill @e[x=7,y=-59,z=7,dx=2,dy=2,dz=2,type=!minecraft:player]