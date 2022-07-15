import redis from 'redis';
import cluster from 'cluster';
//import { getFile } from './getFile.js';

const commonChannel_client = redis.createClient(),
    childChannel_client = redis.createClient(),
    javaReplyChannel_client = redis.createClient(),

    // Messages
    COMPLETE_MSG = "complete",
    HEARTBEAT = "js_heartbeat",
    OBJECT_STATUS = "status",
    OBJECT_STORED = "object",

    // Channel names
    COMMON_CHANNEL = "jsreport_channel";

let assign_to = 0, numCPUs = 3;

// Prevent Node process from exiting
process.on('uncaughtException', err => console.error(err.stack));

commonChannel_client.on('error', err => {
    // Keep retrying to subscribe to the common channel
    commonChannel_client.subscribe(COMMON_CHANNEL);
});

if (cluster.isMaster) {
    // Master process - fork children
    for (let i = 0; i < numCPUs; i++) {
        let new_worker_env = {};
        new_worker_env["CHANNEL_NAME"] = "js_" + i;
        cluster.fork(new_worker_env);
    }
    // Parent subscribing to child channel
    commonChannel_client.subscribe(COMMON_CHANNEL);
    commonChannel_client.on("message", (channel, messagekey) => {
        console.log("Message received on " + channel + ": " + " Message key : " + messagekey);
        //childChannel_client.publish("js_" + assign_to, messagekey);
        if (assign_to === (numCPUs - 1)) {
            assign_to = 0;
        } else {
            assign_to = assign_to + 1;
        }
    });
} else {
    console.log("Child subscribing to " + process.env['CHANNEL_NAME']);
    process._debugPort = 9230 + cluster.worker.id;
    childChannel_client.subscribe(process.env['CHANNEL_NAME']); // Get the message relayed by master
    childChannel_client.on("message", (channel, messagekey) => {
        console.log("Message received on " + channel + ": " + " Message key : " + messagekey);

        // Send replies back to the app server
        if (messagekey === HEARTBEAT) {
            javaReplyChannel_client.set(messagekey, "js_ok");
            return;
        }
        javaReplyChannel_client.hget(mesJsagekey, OBJECT_STORED, (err, reply) => {
            if(err)
                console.error("Error:" + err)
            console.log("Done");
            // if (!err) {
            //     getFile(reply, (notifyFn) => {
            //         javaReplyChannel_client.hset(messagekey, OBJECT_STORED, notifyFn);
            //         javaReplyChannel_client.lpush(messagekey + "_" + OBJECT_STATUS, COMPLETE_MSG);
            //         javaReplyChannel_client.publish("js_channel", messagekey);
            //     });
            // } else console.log("Error: " + err);
        });
    });
}