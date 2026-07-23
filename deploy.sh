#!/bin/bash

APP_NAME="ordinateurServlet"
SRC_DIR="src/main/java"
WEB_DIR="src/main/webapp"
BUILD_DIR="build"
LIB_DIR="lib"
TOMCAT_WEBAPPS="/home/aliah/Documents/apache-tomcat-9.0.104/webapps"
HTDOCS_DIR="/opt/lampp/htdocs/ordinateur"
SERVLET_API_JAR="$LIB_DIR/servlet-api.jar"
BASE_API="$LIB_DIR/postgresql-42.7.1.jar"

rm -rf $BUILD_DIR
mkdir -p $BUILD_DIR/WEB-INF/classes

javac -cp "$LIB_DIR/*:." -d $BUILD_DIR/WEB-INF/classes $(find $SRC_DIR -name "*.java")

cp -r $WEB_DIR/* $BUILD_DIR

mkdir -p $BUILD_DIR/WEB-INF/lib
cp $BASE_API $BUILD_DIR/WEB-INF/lib/
cp $LIB_DIR/jackson-databind-*.jar $BUILD_DIR/WEB-INF/lib/
cp $LIB_DIR/jackson-core-*.jar $BUILD_DIR/WEB-INF/lib/
cp $LIB_DIR/jackson-annotations-*.jar $BUILD_DIR/WEB-INF/lib/

cd $BUILD_DIR || exit
jar -cvf $APP_NAME.war *
cd ..

cp -f $BUILD_DIR/$APP_NAME.war $TOMCAT_WEBAPPS/

mkdir -p "$HTDOCS_DIR"
cp -f "$WEB_DIR/etat_form.php" "$HTDOCS_DIR/etat_form.php"
cp -f "$HTDOCS_DIR/../ordinateur/nombre.php" "$HTDOCS_DIR/nombre.php" 2>/dev/null || true

echo ""

echo "Déploiement terminé. Redémarrez Tomcat si nécessaire."
echo "etat_form.php synchronisé vers $HTDOCS_DIR"

echo ""