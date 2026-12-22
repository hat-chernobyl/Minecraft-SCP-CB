#sdoor
execute if block ~ ~ ~ scp:sdoor[facing=north,open=false] run function scp:scps/door/049/sdoor/open/north
execute if block ~ ~ ~ scp:sdoor[facing=south,open=false] run function scp:scps/door/049/sdoor/open/north
execute if block ~ ~ ~ scp:sdoor[facing=east,open=false] run function scp:scps/door/049/sdoor/open/east
execute if block ~ ~ ~ scp:sdoor[facing=west,open=false] run function scp:scps/door/049/sdoor/open/east

#hdoor
execute if block ~ ~ ~ scp:hdoor[facing=north,open=false] run function scp:scps/door/049/hdoor/open/north
execute if block ~ ~ ~ scp:hdoor[facing=south,open=false] run function scp:scps/door/049/hdoor/open/north
execute if block ~ ~ ~ scp:hdoor[facing=east,open=false] run function scp:scps/door/049/hdoor/open/east
execute if block ~ ~ ~ scp:hdoor[facing=west,open=false] run function scp:scps/door/049/hdoor/open/east