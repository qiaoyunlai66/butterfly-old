package com.joe.qiao.model;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;

/**
 * @author Joe Qiao
 * @Date 20/04/2018.
 */
@MappedSuperclass
public abstract class EntityObject implements java.io.Serializable{
  //  @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_modified_time")
    @UpdateTimestamp
    private Date lastModifiedDate;
    
    /**
     * only update once
     */
    @Column(name="creation_time",updatable = false)
    @CreationTimestamp
   // @Temporal(TemporalType.TIMESTAMP)
    private Date creationTime;
    
    public abstract long getId();
    public abstract void setId(long id);

    public Date getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Date lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public Date getCreationTime() {
        return creationTime;
    }

    public void setCreationTime(Date creationTime) {
        this.creationTime = creationTime;
    }
    
    
    /*
    only used in jpa
    @PreUpdate
    @PrePersist
    protected void beforeUpdate() {
        long time = System.currentTimeMillis();
        if(getId() == 0) creationTime = 0;
        if(creationTime == 0) creationTime =time;
        lastModifiedDate = new Date(time);
    }
    */
}
