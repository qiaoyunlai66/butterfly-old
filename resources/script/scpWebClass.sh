#!/bin/bash
#this script is used to scp class file to server
#Usage : scpClass [javaFilePath] serverIp
# ex : javaFilePath = /Users/joeqiao/stackoverflow/projects/FSIEM/phoenix/src/java/phoenix-domain
# /src/main/java/com/ph/phoenix/service/notify/template/TicketDetailReportTemplate.java
# ex : serverIp = 172.30.57.37
# Target : /opt/glassfish5/glassfish/domains/domain1/applications/phoenix/phoenix-domain-1.0_jar/com/ph/phoenix/service/notify/template/

if [ $# -lt 2 ]; then

            echo 1>&2 Usage : scpClass [javaFilePath] [serverIp]

            exit 22

fi

javaFilePath=$1

serverIp=$2

replaceFrom="\/java\/phoenix-web\/src\/main\/java"

replaceTo="\/java\/phoenix-web\/target\/classes"

echo "javaFilePath = $javaFilePath"

# replace /Users/joeqiao/stackoverflow/projects/FSIEM/phoenix/src/java/phoenix-domain/src   to
#         /Users/joeqiao/stackoverflow/projects/FSIEM/phoenix/src/java/phoenix-domain/target
sourcePath=$(echo $javaFilePath | sed -e "s/$replaceFrom/$replaceTo/g")

# replace TicketDetailReportTemplate.java to TicketDetailReportTemplate*
sourcePath=$(echo $sourcePath | sed -e "s/\.java/*/g")

echo "sourcePath = $sourcePath"

# Use "#" or "##" to cut header to get tail, use "%" or "%%" cut tail to get header
#  "#" means fist one from left "##" means last one from left
#  "%" means last one from left "%%" means first one from left
headerCut=${javaFilePath##*\/src\/main\/java\/}

tailCut=${headerCut%\/*}

echo "tailCut = $tailCut"

targetPath="/opt/glassfish8/glassfish/domains/domain1/applications/phoenix/phoenix-web-1.0_war/WEB-INF/classes/$tailCut/"

echo "targetPath = $targetPath"

echo scp $sourcePath root@$serverIp:$targetPath

scp $sourcePath root@$serverIp:$targetPath

#ssh root@$serverIp /tmp
