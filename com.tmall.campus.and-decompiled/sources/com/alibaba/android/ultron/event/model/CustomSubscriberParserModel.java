package com.alibaba.android.ultron.event.model;

import android.text.TextUtils;
import com.alibaba.android.ultron.vfw.instance.IUltronInstance;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class CustomSubscriberParserModel {
    public Map<String, Object> customMap = new HashMap();
    public IUltronInstance mInstance;

    public CustomSubscriberParserModel(IUltronInstance iUltronInstance) {
        this.mInstance = iUltronInstance;
    }

    public IUltronInstance getUltronInstance() {
        return this.mInstance;
    }

    public void addCustomValue(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.customMap.put(str, obj);
    }

    public <T> T getCustomValue(String str) {
        return (T) this.customMap.get(str);
    }
}
