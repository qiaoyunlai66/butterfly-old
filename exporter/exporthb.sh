#!/bin/bash
#Linux:PH_USER=admin
PH_USER=joeqiao

LOGDIR=/Users/joeqiao/log/nodejs/export.log
JSR_SERVER=/Users/joeqiao/projects/butterfly/jsreport/jsreport.js
EXP_SERVER=/Users/joeqiao/projects/butterfly/
exporter/exporter.js


JSR_PID=$( ps aux | grep node | grep server.js | grep -v grep | awk '{print $2}')

if [ -z "$JSR_PID" ]; then
    echo $(date)": Starting jsreport " >> $LOGDIR
    su - $PH_USER -c "/usr/local/bin/node $JSR_SERVER >> $LOGDIR &"
    #su - $PH_USER -c "/usr/local/bin/pm2 start /Users/joeqiao/projects/butterfly/jsreport/jsreport.js jsreport >> $LOGDIR &"

    sleep 5;
fi

# Start exporter if it's not running
EXP_PID=$( ps aux | grep node | grep exporter.js | grep -v grep | awk '{print $2}')
if [ -z "$EXP_PID" ]; then
    echo $(date)": Starting exporter " >> $LOGDIR
    su - $PH_USER -c "/usr/local/bin/node $EXP_SERVER >> $LOGDIR &"

    #su - $PH_USER -c "/usr/local/bin/pm2 start /Users/joeqiao/projects/butterfly/exporter/exporter.js exporter >> $LOGDIR &"

    sleep 5;
fi
