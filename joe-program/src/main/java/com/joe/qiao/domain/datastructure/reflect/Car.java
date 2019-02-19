package com.joe.qiao.domain.datastructure.reflect;

/**
 * @author Joe Qiao
 * @Date 02/12/2019.
 */
public class Car {
    private String accountId;
    private String responsibleManagerEmail;
    private String ticketSystem;
    private String urlDate;
    private String ticketQueueId;

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getResponsibleManagerEmail() {
        return responsibleManagerEmail;
    }

    public void setResponsibleManagerEmail(String responsibleManagerEmail) {
        this.responsibleManagerEmail = responsibleManagerEmail;
    }

    public String getTicketSystem() {
        return ticketSystem;
    }

    public void setTicketSystem(String ticketSystem) {
        this.ticketSystem = ticketSystem;
    }

    public String getUrlDate() {
        return urlDate;
    }

    public void setUrlDate(String urlDate) {
        this.urlDate = urlDate;
    }

    public String getTicketQueueId() {
        return ticketQueueId;
    }

    public void setTicketQueueId(String ticketQueueId) {
        this.ticketQueueId = ticketQueueId;
    }
}
