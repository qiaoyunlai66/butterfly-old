package com.domain.json.annotations;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public class TestMixin {

    private Game game;

    public TestMixin(Game game) {
        this.game = game;
    }

    public TestMixin() {
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public static void main(String[] args) {
        try {
            new TestMixin().testMixin();
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private void testMixin() throws JsonProcessingException {

        List<Data> dataList = new ArrayList<>();
        dataList.add(new Data("data1") );
        dataList.add(new Data("data2") );
        dataList.add(new Data("data3") );


        System.out.println(toJackJson(new TestMixin(new Game("game1",1,new GameData(new Data("data0"),dataList,"gameData1"))),GameData.class));

    }

    public static String toJackJson(Object obj,Class ignoreClass) throws JsonProcessingException {
        if(obj == null){
            return null;
        }
        ObjectMapper mapper=new ObjectMapper();
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        mapper.addMixIn(ignoreClass,MyMixInForIgnoreType.class);
        String serialized = mapper.writeValueAsString(obj);
        return serialized;
    }

    public class Game{
         private String name;
         private int index;
         private GameData gameData;

        public Game(String name, int index, GameData gameData) {
            this.name = name;
            this.index = index;
            this.gameData = gameData;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getIndex() {
            return index;
        }

        public void setIndex(int index) {
            this.index = index;
        }

        public GameData getGameData() {
            return gameData;
        }

        public void setGameData(GameData gameData) {
            this.gameData = gameData;
        }
    }

    public class GameData{
        private Data data;
        private List<Data> dataList;

        private String gameName;

        public GameData(Data data, String gameName) {
            this.data = data;
            this.gameName = gameName;
        }

        public GameData(Data data, List<Data> dataList, String gameName) {
            this.data = data;
            this.dataList = dataList;
            this.gameName = gameName;
        }

        public GameData(Data data) {
            this.data = data;
        }

        public String getGameName() {
            return gameName;
        }

        public void setGameName(String gameName) {
            this.gameName = gameName;
        }

        public List<Data> getDataList() {
            return dataList;
        }

        public void setDataList(List<Data> dataList) {
            this.dataList = dataList;
        }

        public Data getData() {
            return data;
        }

        public void setData(Data data) {
            this.data = data;
        }
    }

    public class Data{

        private String data;

        public Data(String data) {
            this.data = data;
        }

        public String getData() {
            return data;
        }

        public void setData(String data) {
            this.data = data;
        }
    }


    public abstract static class MyMixInForIgnoreType {
        @JsonIgnore
        private List<Data> dataList;
    }

}