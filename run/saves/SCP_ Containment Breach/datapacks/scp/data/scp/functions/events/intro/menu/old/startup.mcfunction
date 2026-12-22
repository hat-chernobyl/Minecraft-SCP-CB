place template scp:menu/dark 6 -60 6
setblock 8 -61 25 stone
tp @a 8 -51 8
playsound scp:intro.fall master @a ~ ~ ~ 1 1 1
schedule function scp:events/intro/menu/impact 33t replace

schedule function scp:events/intro/menu/title/1 92t replace

schedule function scp:events/intro/menu/title/2 142t replace

schedule function scp:events/intro/menu/title/3 232t replace

scoreboard players set Zone InZone 0