package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.Ingore;
import com.alibaba.analytics.core.p032db.annotation.TableName;

/* JADX INFO: loaded from: classes2.dex */
@TableName("onlineconfig")
public class UTDBConfigEntity extends Entity {

    @Column("groupname")
    public String mGroupname = null;

    @Column("content")
    public String mContent = null;

    @Column("timestamp")
    public long mConfTimestamp = 0;

    @Ingore
    public boolean mIs304 = false;

    public String getGroupname() {
        return this.mGroupname;
    }

    public void setConfContent(String str) {
        this.mContent = str;
    }

    public void setGroupname(String str) {
        this.mGroupname = str;
    }

    public String getConfContent() {
        return this.mContent;
    }

    public long getConfTimestamp() {
        return this.mConfTimestamp;
    }

    public void setConfTimestamp(long j) {
        this.mConfTimestamp = j;
    }

    public void set304Flag() {
        this.mIs304 = true;
    }

    public boolean is304() {
        return this.mIs304;
    }
}
