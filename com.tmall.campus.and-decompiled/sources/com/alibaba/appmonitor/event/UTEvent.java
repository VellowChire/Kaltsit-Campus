package com.alibaba.appmonitor.event;

import com.alibaba.appmonitor.pool.Reusable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class UTEvent implements Reusable {
    public String arg1;
    public String arg2;
    public String arg3;
    public Map<String, String> args;
    public int eventId;
    public String page;

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        this.page = null;
        this.eventId = 0;
        this.arg1 = null;
        this.arg2 = null;
        this.arg3 = null;
        Map<String, String> map = this.args;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        if (this.args == null) {
            this.args = new HashMap();
        }
    }
}
