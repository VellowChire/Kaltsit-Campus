package com.alibaba.appmonitor.pool;

import com.alibaba.fastjson.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class ReuseJSONArray extends JSONArray implements Reusable {
    private static final long serialVersionUID = -4243576223670082606L;

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        for (Object obj : this) {
            if (obj instanceof Reusable) {
                BalancedPool.getInstance().offer((Reusable) obj);
            }
        }
        super.clear();
    }
}
