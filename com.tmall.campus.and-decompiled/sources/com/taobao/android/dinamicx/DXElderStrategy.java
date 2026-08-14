package com.taobao.android.dinamicx;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXElderStrategy {
    private final Map<Float, Float> cacheMap = new ConcurrentHashMap(512);
    private IDXElderTextSizeStrategy elderTextSizeStrategy;

    public DXElderStrategy(IDXElderTextSizeStrategy iDXElderTextSizeStrategy) {
        this.elderTextSizeStrategy = iDXElderTextSizeStrategy;
    }

    public Float convertTextSize(DXRuntimeContext dXRuntimeContext, Float f) {
        if (dXRuntimeContext != null) {
            IDXElderTextSizeStrategy iDXElderTextSizeStrategy = this.elderTextSizeStrategy;
            if (iDXElderTextSizeStrategy instanceof IDXElderSizeStrategy) {
                return Float.valueOf(((IDXElderSizeStrategy) iDXElderTextSizeStrategy).convertSize(dXRuntimeContext, f.floatValue()));
            }
        }
        return convertTextSize(f);
    }

    public Float convertTextSize(Float f) {
        if (this.cacheMap.containsKey(f)) {
            return this.cacheMap.get(f);
        }
        IDXElderTextSizeStrategy iDXElderTextSizeStrategy = this.elderTextSizeStrategy;
        if (iDXElderTextSizeStrategy == null) {
            return f;
        }
        float fConvertTextSize = iDXElderTextSizeStrategy.convertTextSize(f.floatValue());
        this.cacheMap.put(f, Float.valueOf(fConvertTextSize));
        return Float.valueOf(fConvertTextSize);
    }
}
