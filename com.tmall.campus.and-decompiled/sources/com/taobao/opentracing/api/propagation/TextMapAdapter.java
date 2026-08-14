package com.taobao.opentracing.api.propagation;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TextMapAdapter extends TextMapExtractAdapter implements TextMap {
    public TextMapAdapter(Map<String, String> map) {
        super(map);
    }

    @Override // com.taobao.opentracing.api.propagation.TextMapInject
    public void put(String str, String str2) {
        this.map.put(str, str2);
    }
}
