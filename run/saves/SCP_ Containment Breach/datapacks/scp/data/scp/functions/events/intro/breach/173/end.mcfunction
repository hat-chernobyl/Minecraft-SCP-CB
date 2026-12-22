tp @e[tag=173PropB] 76 33 -6 facing 78 33 -6
tp @e[tag=UlgrinB] 76 33 -6 facing 78 33 -6
tp @e[tag=FranklinB] 76 33 -6 facing 78 33 -6

setblock 88 24 -8 air

function scp:scps/spawn/run

tag @e[tag=IntroOffice] add introend

tag @e[tag=SCP106] add 106activated