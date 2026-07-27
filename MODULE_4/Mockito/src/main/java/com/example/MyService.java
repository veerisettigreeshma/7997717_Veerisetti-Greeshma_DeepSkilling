package com.example;

public class MyService {

    private final ExternalApi externalApi;

    public MyService(ExternalApi externalApi) {
        this.externalApi = externalApi;
    }

    public String fetchData() {
        return externalApi.getData();
    }

    public String fetchDataById(String id) {
        return externalApi.getDataById(id);
    }

    public void doAction() {
        externalApi.performAction();
    }

    public void fetchThenAct() {
        externalApi.getData();
        externalApi.performAction();
    }
}