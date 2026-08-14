package com.alibaba.motu.crashreporter;

import com.alibaba.motu.crashreporter.Options;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Propertys extends Options<Property> {
    public Propertys() {
        super(true);
    }

    public static class Property extends Options.Option {
        public Property(String str, String str2, boolean z) {
            super(str, str2, z);
        }

        public Property(String str, String str2) {
            super(str, str2);
        }
    }

    @Override // com.alibaba.motu.crashreporter.Options
    public String getValue(String str) {
        return (String) super.getValue(str);
    }

    public void copyTo(Map<String, String> map) {
        for (String str : this.mData.keySet()) {
            Object obj = ((Property) this.mData.get(str)).value;
            if (obj instanceof String) {
                map.put(str, (String) obj);
            }
        }
    }
}
