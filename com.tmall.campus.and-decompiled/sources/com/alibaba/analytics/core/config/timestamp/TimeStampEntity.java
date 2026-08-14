package com.alibaba.analytics.core.config.timestamp;

import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.TableName;

/* JADX INFO: loaded from: classes2.dex */
@TableName("timestamp_config")
public class TimeStampEntity extends Entity {

    @Column("namespace")
    public String namespace;

    @Column("timestamp")
    public String timestamp;

    public TimeStampEntity() {
    }

    public TimeStampEntity(String str, String str2) {
        this.namespace = str;
        this.timestamp = str2;
    }
}
