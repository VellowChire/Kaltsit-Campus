package com.alibaba.motu.tbrest.data;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class RestOrangeConfigure {
    public float allSample;
    public int dataSize;
    public final Map<String, Float> floatHashMap;
    public int messageCount;
    public boolean useOldLogic;

    public static class Holder {
        public static final RestOrangeConfigure INSTANCE = new RestOrangeConfigure();
    }

    public RestOrangeConfigure() {
        this.dataSize = 40960;
        this.allSample = 1.0f;
        this.floatHashMap = new ConcurrentHashMap();
        this.useOldLogic = false;
        this.messageCount = 50;
    }

    public static RestOrangeConfigure instance() {
        return Holder.INSTANCE;
    }

    public float getSampleByEventID(String str) {
        Float f = this.floatHashMap.get(str);
        if (f != null) {
            return Math.min(f.floatValue(), this.allSample);
        }
        return Math.min(1.0f, this.allSample);
    }

    public void setEventIDSample(String str, float f) {
        if (f >= 0.0f && f <= 1.0f) {
            this.floatHashMap.put(str, Float.valueOf(f));
        } else {
            this.floatHashMap.put(str, Float.valueOf(1.0f));
        }
    }

    public int getDataSize() {
        int i = this.dataSize;
        if (i <= 0 || i > 1048576) {
            return 40960;
        }
        return i;
    }

    public void setDataSize(int i) {
        if (i > 0 && i <= 1048576) {
            this.dataSize = i;
        } else {
            this.dataSize = 40960;
        }
    }

    public void setAllSample(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            this.allSample = f;
        } else {
            this.allSample = 1.0f;
        }
    }

    public boolean isUseOldLogic() {
        return this.useOldLogic;
    }

    public void setUseOldLogic(boolean z) {
        this.useOldLogic = z;
    }

    public int getMessageCount() {
        int i = this.messageCount;
        if (i <= 0 || i > 500) {
            return 50;
        }
        return i;
    }

    public void setMessageCount(int i) {
        if (i > 0 && i <= 500) {
            this.messageCount = i;
        } else {
            this.messageCount = 50;
        }
    }
}
