package com.joe.qiao.drreports.bean;



import javax.persistence.*;

public class CustomizeReport {
    /**
     * please defined root group template id here --Joe Qiao
     * Analytics_Report is -202
     */
    public static final long CUSTOMIZE_ROOT_REPORT_ID=-202l;
    
    private String name;

    private String template;

    private String description;

    private String exportName;
    
    private ItemType itemType; //GROUP,REPORT,REPORT_BUNDLE
    
    private Long itemId;    //group id,report id or report bundle id

    /**
     * groupId is a group id of the report when itemType is REPORT;
     */
    private Long groupId;
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public String getExportName() {
        return exportName;
    }

    public void setExportName(String exportName) {
        this.exportName = exportName;
    }

    public ItemType getItemType() {
        return itemType;
    }

    public void setItemType(ItemType itemType) {
        this.itemType = itemType;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }
}
