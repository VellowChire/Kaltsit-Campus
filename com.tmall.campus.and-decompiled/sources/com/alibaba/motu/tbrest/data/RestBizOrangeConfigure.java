package com.alibaba.motu.tbrest.data;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class RestBizOrangeConfigure {
    public final Map<String, Float> floatHashMap;

    public static class Holder {
        public static final RestBizOrangeConfigure INSTANCE = new RestBizOrangeConfigure();
    }

    public RestBizOrangeConfigure() {
        this.floatHashMap = new ConcurrentHashMap();
    }

    public static RestBizOrangeConfigure instance() {
        return Holder.INSTANCE;
    }

    public float getSampleByBizID(String str) {
        Float f = this.floatHashMap.get(str);
        if (f != null) {
            return Math.min(f.floatValue(), 1.0f);
        }
        return 1.0f;
    }

    public void setBizIDSample(String str, float f) {
        if (f >= 0.0f && f <= 1.0f) {
            this.floatHashMap.put(str, Float.valueOf(f));
        } else {
            this.floatHashMap.put(str, Float.valueOf(1.0f));
        }
    }
}
