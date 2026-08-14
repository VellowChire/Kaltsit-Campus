package com.alibaba.analytics.core.p032db;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.p032db.annotation.Column;

/* JADX INFO: loaded from: classes2.dex */
public class Entity {

    @Column("_id")
    public long _id = -1;

    public void store() {
        Variables.getInstance().getDbMgr().insert(this);
    }

    public void delete() {
        Variables.getInstance().getDbMgr().delete(this);
    }
}
