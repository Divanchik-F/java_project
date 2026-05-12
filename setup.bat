@REM echo "Database init"
@REM mysql -u root -p < database/drop.sql
@REM mysql -u root -p < database/init.sql
@REM mysql -u root -p < database/data.sql

echo "builded app"
call mvn clean package

echo "Copy files"
xcopy /y target\online-shop.war C:\Tools\apache-tomcat9\webapps\online-shop.war

echo "Run webapp"
mvn tomcat7:run
