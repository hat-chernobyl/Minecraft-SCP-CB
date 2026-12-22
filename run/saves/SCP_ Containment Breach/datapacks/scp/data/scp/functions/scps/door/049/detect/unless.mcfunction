#sdoor
execute if block ~ ~ ~ scp:sdoor[facing=north,open=true] run function scp:scps/door/049/sdoor/closed/north
execute if block ~ ~ ~ scp:sdoor[facing=south,open=true] run function scp:scps/door/049/sdoor/closed/north
execute if block ~ ~ ~ scp:sdoor[facing=east,open=true] run function scp:scps/door/049/sdoor/closed/east
execute if block ~ ~ ~ scp:sdoor[facing=west,open=true] run function scp:scps/door/049/sdoor/closed/east

#hdoor
execute if block ~ ~ ~ scp:hdoor[facing=north,open=true] run function scp:scps/door/049/hdoor/closed/north
execute if block ~ ~ ~ scp:hdoor[facing=south,open=true] run function scp:scps/door/049/hdoor/closed/north
execute if block ~ ~ ~ scp:hdoor[facing=east,open=true] run function scp:scps/door/049/hdoor/closed/east
execute if block ~ ~ ~ scp:hdoor[facing=west,open=true] run function scp:scps/door/049/hdoor/closed/east