@echo off
set /p clase=Escribe el nombre de la clase que quieres correr: 
java -cp ".;KarelJRobot.jar" %clase%
pause