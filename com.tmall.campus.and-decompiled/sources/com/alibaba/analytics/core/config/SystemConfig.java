package com.alibaba.analytics.core.config;

import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.TableName;

/* JADX INFO: loaded from: classes2.dex */
@TableName("utap_system")
public class SystemConfig extends Entity {

    @Column("key")
    public String key;

    @Column("value")
    public String value;
}
