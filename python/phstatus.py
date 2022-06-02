try:
    import subprocess, os, sys, string, time, decimal, getopt, errno, signal
    import pwd, grp
except:
    print()

def sigint_handler(signal, frame):
    print("Interrupted")
    sys.exit(1)

#signal.SIGINT：Interrupt from keyboard (CTRL + C).
signal.signal(signal.SIGINT, sigint_handler)

showAll = False
try:
    opts, args = getopt.getopt(sys.argv[1:], 'ad:', ['all'])
except getopt.GetoptError:
    print("usage: phstatus [-a|--all] [-d 1]")
    sys.exit(-1)

processes = ''

processes += "Redis"
processes += "\nNode.js-exporter"
processes += "\nNode.js-jsreport"
processes += "\nAppSvr"

procList = processes.split()

procToId = {}
procToUpTime = {}


# linux : commandStr = r"ps h -ewo pid,etime,user,cmd"

# mac
# ps -e -w -o pid,etime,ruser,time,lstart,vsize,%cpu,nice,comm
#- j: List information for keywords: user, pid, ppid, pgid, sess, jobc, state, tt, time, and command.
# ps -ewo pid,etime,ruser,command|grep -E "bin/java|PID"|grep -E "glassfish|PID"|grep -v grep
commandStr = r"ps -ewo pid,etime,ruser,command"
commandOutput = subprocess.getoutput(commandStr)
lines = commandOutput.split("\n")

for name in procList:
    output = ""
    if name == "Redis":
        for line in lines:
            if "6666" in line and "redis-server" in line:
                output = line.lstrip()
                break
    elif name == "Node.js-jsreport":
        for line in lines:
            if "jsreport.js" in line and "node" in line:
                output = line.lstrip()
                break
    elif name == "Node.js-exporter":
        for line in lines:
            if "exporter.js" in line and "/usr/local/bin/node" in line:
                output = line.lstrip()
                break
    elif name == "AppSvr":
        for line in lines:
            if "/bin/java " in line and "/glassfish" in line and "AdminMain" in line:
                output = line.lstrip()
                break
    else:
        # nameStr = "/opt/phoenix/bin/%s" % (name,)
        # for line in lines:
        #     line = line.lstrip()
        #     columns = line.split(maxsplit=5)
        #     if len(columns) < 4:
        #         continue
        #     if columns[3] in (name, nameStr):
        #         output = line
                break
    if output:
        splitted = output.split()
        pid = splitted[0]
        uptime = splitted[1]
        #print "debug, proc name (%s), pid(%s), uptime(%s)" % (name, pid, uptime)
        procToId[name] = pid
        procToUpTime[name] = uptime

header = "PROCESS".ljust(25) + "UPTIME".ljust(15) + r"CPU%".ljust(15) + "VIRT_MEM".ljust(15) + "RES_MEM".ljust(15)

print(header)



for name in procList:
    if name not in procToId:
        procToUpTime[name] = "DOWN"
    UPTIME = procToUpTime[name]
    if UPTIME == "DOWN":
        print(name.ljust(25) + procToUpTime[name].ljust(15))
    else:
        print(name.ljust(25) + procToUpTime[name].ljust(15))
try:
    sys.stdout.close()
except:
    pass
try:
    sys.stderr.close()
except:
    pass




