package com.clickhouse;

import com.fasterxml.jackson.annotation.*;
import com.framework.logging.PhLogger;
import com.framework.logging.bean.LogMessage;
import commons.json.JSONHelper;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;

import java.io.IOException;
import java.util.*;

public class Payload {

    private Engine engine;

    private CHCluster cHCluster;

    private Map<String,String> zKCluster;

    private Set<String> ingests = new HashSet<>();

    private Set<String> querys = new HashSet<>();

    private Set<String> nodes = new HashSet<>();

    private static final PhLogger logger = PhLogger.getLogger(Payload.class);


    @JsonCreator
    public Payload(@JsonProperty("clickhouse_cluster") CHCluster cHCluster, @JsonProperty("engine") Engine engine,
                   @JsonProperty("zookeeper_cluster") Map<String,String> zKCluster) {
        if(cHCluster !=null){
            ingests.addAll(cHCluster.getIngests());
            querys.addAll(cHCluster.getQuerys());
            nodes.addAll(cHCluster.getNodes());
        }
        this.engine = engine;
        this.cHCluster = cHCluster;
        this.zKCluster = zKCluster;
    }

    public static boolean compare(String oriPayload, String curPayload) {

        if(StringUtils.isBlank(oriPayload)||StringUtils.isBlank(curPayload)){
            return false;
        }

        try {

            Payload payload = JSONHelper.fromJackJson(oriPayload,Payload.class);
            if(payload==null){
                return false;
            }
            return payload.equals(JSONHelper.fromJackJson(curPayload,Payload.class));

        } catch (IOException e) {
            logger.error(LogMessage.PH_APPSERVER_GENERIC_ERROR,e);
            return false;
        }


    }


    public String getEngine() {
        return engine!=null?engine.getValue():null;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public Set<String> getNodes() {
        return nodes;
    }

    public Set<String> getIngests() {
        return ingests;
    }


    public Set<String> getQuerys() {
        return querys;
    }

    public CHCluster getcHCluster() {
        return cHCluster;
    }

    public void setcHCluster(CHCluster cHCluster) {
        this.cHCluster = cHCluster;
    }

    @Override
    public boolean equals(Object obj) {

        if(obj==null||!(obj instanceof Payload)){
            return false;
        }

        Payload other = (Payload) obj;

        if(this.cHCluster ==null?other.cHCluster !=null:!this.cHCluster.equals(other.cHCluster)){
            return false;
        }

        if(this.zKCluster ==null?other.zKCluster !=null:!this.zKCluster.equals(other.zKCluster)){
            return false;
        }

        return true;

    }
}

@JsonRootName("clickhouse_cluster")
class CHCluster {

    private List<Shard> shards;

    private Set<String> ingests = new HashSet<>();

    private Set<String> querys = new HashSet<>();

    private Set<String> nodes = new HashSet<>();

    @JsonCreator
    public CHCluster(@JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
            @JsonProperty("shards") List<Shard> shards
                   ) {

        for (Shard shard : shards) {
            ingests.addAll(shard.getIngests());
            querys.addAll(shard.getQuerys());
            nodes.addAll(shard.getNodeIps());
        }
        this.shards = shards;

    }

    public List<Shard> getShards() {
        return shards;
    }

    public void setShards(List<Shard> shards) {
        this.shards = shards;
    }

    public Set<String> getNodes() {
        return nodes;
    }

    public Set<String> getIngests() {
        return ingests;
    }

    public Set<String> getQuerys() {
        return querys;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj==null||!(obj instanceof CHCluster)){
            return false;
        }

        CHCluster other = (CHCluster) obj;

        if(this.shards ==null?other.shards!=null:!this.shards.equals(other.shards)){
            return false;
        }

        return true;
    }
}

enum Engine {

    MERGE_TREE("MergeTree"),REPLICATED_MERGE_TREE("ReplicatedMergeTree");

    private String value;


    Engine(String value) {
        this.value=value;
    }

    @JsonValue
    public String getJsonValue(){
        return this.toString().toLowerCase();
    }

    public String getValue() {
        return value;
    }
}

class Shard {

    private Integer id;
    private List<Node> nodes;
    private Set<String> ingests = new HashSet<>();
    private Set<String> querys = new HashSet<>();
    private Set<String> nodeIps = new HashSet<>();



    @JsonProperty("nodes")
    public void parseNodes(List<Node> nodes){

        if(CollectionUtils.isNotEmpty(nodes)){
            for(Node node:nodes) {

                if (Boolean.TRUE.equals(node.getIngest())) {
                    ingests.add(node.getIp());
                }

                if (Boolean.TRUE.equals(node.getQuery())) {
                    querys.add(node.getIp());
                }

                nodeIps.add(node.getIp());

            }
        }

        this.nodes = nodes;
    }

    public Set<String> getNodeIps() {
        return nodeIps;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Set<String> getIngests() {
        return ingests;
    }

    public Set<String> getQuerys() {
        return querys;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj==null||!(obj instanceof Shard)){
            return false;
        }

        Shard other = (Shard) obj;

        if(this.id!=other.id){
            return false;
        }

        if(this.nodes ==null?other.nodes!=null:!this.nodes.equals(other.nodes)){
            return false;
        }

        return true;
    }
}

class Node{

    private Integer id;
    private String ip;
    private Boolean ingest;
    private Boolean query;
    private CHStorage storage;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public Boolean getIngest() {
        return ingest;
    }

    public void setIngest(Boolean ingest) {
        this.ingest = ingest;
    }

    public Boolean getQuery() {
        return query;
    }

    public void setQuery(Boolean query) {
        this.query = query;
    }

    @JsonProperty("storage_configuration")
    public void setStorage(CHStorage storage) {
        this.storage = storage;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj==null||!(obj instanceof Node)){
            return false;
        }

        Node other = (Node) obj;

        if(this.id!=other.id||!this.ip.equals(other.ip)){
            return false;
        }


        if(this.storage ==null?other.storage!=null:!this.storage.equals(other.storage)){
            return false;
        }

        return true;
    }

}

class CHStorage{

    private Map<String,String> hotMap = new HashMap<>();

    private Map<String,String> warmMap = new HashMap<>();

    public static String DISK = "disks";

    @JsonCreator
    public CHStorage(@JsonProperty("hot") Map<String,List<Map<String,String>>> hMap,
                     @JsonProperty("warm") Map<String,List<Map<String,String>>> wMap) {

        if(hMap!=null&&CollectionUtils.isNotEmpty(hMap.get(DISK))){

            for(Map m : hMap.get(DISK)){
                hotMap.putAll(m);
            }

        }

        if(wMap!=null&&CollectionUtils.isNotEmpty(wMap.get(DISK))){

            for(Map m : wMap.get(DISK)){
                warmMap.putAll(m);
            }

        }

    }


    @Override
    public boolean equals(Object obj) {

        if(obj==null||!(obj instanceof CHStorage)){

            return false;

        }
        CHStorage other = (CHStorage) obj;

        if(MapUtils.isEmpty(this.hotMap) ? MapUtils.isNotEmpty(other.hotMap):!this.hotMap.equals(other.hotMap)){

            return false;

        }

        if(MapUtils.isEmpty(this.warmMap) ? MapUtils.isNotEmpty(other.warmMap):!this.warmMap.equals(other.warmMap)){

            return false;

        }

        return true;

    }

}