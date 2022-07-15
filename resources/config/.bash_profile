#export JAVA_HOME=$(/usr/libexec/java_home)
export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk1.8.0_281.jdk/Contents/Home
export M2_HOME=/Users/joeqiao/Public/Library/maven-3.2.2
SCRIPT="/Users/joeqiao/projects/butterfly/resources/script"
export PATH=/usr/local/bin:/usr/bin:/bin:/usr/sbin:/sbin:$JAVA_HOME/bin:$M2_HOME/bin:$SCRIPT:$SCRIPT/helper:$SCRIPT/bin
export CLASSPATH=/Users/joeqiao/.m2/repository/org/quartz-scheduler/quartz/2.3.0/quartz-2.3.0.jar
#export JAVA_TOOL_OPTIONS=-Djoe.qiao.email=qiaoyunlai66@gmail.com
alias ll="ls -la"
alias asadmin="/Users/joeqiao/Public/glassfish5/glassfish/bin/asadmin"
chown -R joeqiao:staff $SCRIPT/helper
chown -R joeqiao:staff $SCRIPT/bin
chmod -R 755 $SCRIPT
