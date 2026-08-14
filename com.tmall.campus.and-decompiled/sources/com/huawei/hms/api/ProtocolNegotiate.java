package com.huawei.hms.api;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ProtocolNegotiate {

    /* JADX INFO: renamed from: b */
    private static ProtocolNegotiate f53007b = new ProtocolNegotiate();

    /* JADX INFO: renamed from: a */
    private int f53008a = 1;

    public static ProtocolNegotiate getInstance() {
        return f53007b;
    }

    public int getVersion() {
        return this.f53008a;
    }

    public int negotiate(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            this.f53008a = 1;
            return 1;
        }
        if (list.contains(2)) {
            this.f53008a = 2;
        } else {
            this.f53008a = list.get(list.size() - 1).intValue();
        }
        return this.f53008a;
    }
}
