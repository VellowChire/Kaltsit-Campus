package com.alibaba.android.ultron.engine.protocol;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Data extends BaseProtocol {
    public Map<String, Component> components;

    private Data(Map<String, Component> map) {
        this.components = map;
    }

    /* JADX INFO: renamed from: of */
    public static Data m1886of(Map<String, Component> map) {
        return new Data(map);
    }
}
