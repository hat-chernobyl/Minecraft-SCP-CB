schedule clear scp:scps/z/367/lights
schedule clear scp:scps/z/367/door

scoreboard players set Difficulty Difficulty 3

function scp:spiral/death/marked

schedule function scp:spiral/death/die 2t
schedule function scp:spiral/death/message/suicide 102t

playsound scp:player.bodyhorror master @a ~ ~ ~ 1 1 1
