@ECHO OFF
REM Mavundla S
REM Computer Science 2A 2025

REM Set path for JDK
SET JAVA_HOME="C:\jdk-21"
SET PATH=%JAVA_HOME%\bin;%PATH%

REM Set Variables
cd ..
set PRAC_BIN=.\bin
set PRAC_DOCS=.\docs
set PRAC_DATA=.\data
set PRAC_LIB=.\lib
set PRAC_SRC=.\src

REM Clean old class files in bin
if exist %PRAC_BIN%\*.class del /Q %PRAC_BIN%\*.class

REM Compiling code
ECHO Trying to compile
javac -d "%PRAC_BIN%" -sourcepath "%PRAC_SRC%" "%PRAC_SRC%\Main.java" "%PRAC_SRC%\acsse\csc2a\MorseCodeConverter.java"

REM Generate Javadoc 
echo ~~~ Generate JavaDoc for project ~~~
javadoc -sourcepath %PRAC_SRC% -classpath %PRAC_BIN%;%PRAC_LIB% -use -version -author -d %PRAC_DOCS%\JavaDoc -subpackages acsse


REM Running code
echo ~~~ Running project ~~~
java -cp %PRAC_BIN%;%PRAC_LIB% Main
PAUSE

REM Go back to docs folder
cd %PRAC_DOCS%

