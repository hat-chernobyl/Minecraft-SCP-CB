execute as @p at @s run tp @s ~ ~ ~-8

setblock ~-8 ~ ~-7 scp:sdoor[facing=north,open=false,half=lower] destroy
setblock ~-8 ~1 ~-7 scp:sdoor[facing=north,open=false,half=upper] destroy