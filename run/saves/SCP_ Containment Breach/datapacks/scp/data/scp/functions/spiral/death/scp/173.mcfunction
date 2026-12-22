function scp:spiral/death/marked

title @a times 2 2 0
title @a title {"text":"\uE000"}

schedule function scp:spiral/death/die 3t
schedule function scp:spiral/death/message/statue 103t
tp @a ~ ~ ~ ~180 ~

playsound scp:statue_attack master @a ~ ~ ~ 1 1 1