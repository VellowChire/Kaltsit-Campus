package com.taobao.android.dinamicx;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXResult<T> {
    public static final int NORMAL = 0;
    public static final int PRE_RENDER = 1;
    public static final int PRE_RENDER_X = 2;
    private DXError dxError;
    private DXPerformInfo dxPrefInfo;
    private int hitStatus = 0;
    private Map<String, String> perfromTrackData;
    public T result;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HitStatus {
    }

    public int getHitStatus() {
        return this.hitStatus;
    }

    public void setHitStatus(int i) {
        this.hitStatus = i;
    }

    public DXResult(T t) {
        this.result = t;
    }

    public DXResult(DXError dXError) {
        this.dxError = dXError;
    }

    public DXResult(T t, DXError dXError) {
        this.result = t;
        this.dxError = dXError;
    }

    public DXResult() {
    }

    public DXError getDxError() {
        return this.dxError;
    }

    public void setDxError(DXError dXError) {
        this.dxError = dXError;
    }

    public void setResult(T t) {
        this.result = t;
    }

    public boolean hasError() {
        DXError dXError = this.dxError;
        return dXError != null && dXError.dxErrorInfoList.size() > 0;
    }

    public DXPerformInfo getDxPrefInfo() {
        if (this.dxPrefInfo == null) {
            this.dxPrefInfo = new DXPerformInfo();
        }
        return this.dxPrefInfo;
    }

    public void setDxPrefInfo(DXPerformInfo dXPerformInfo) {
        this.dxPrefInfo = dXPerformInfo;
    }

    public Map<String, String> getPerfromTrackData() {
        return this.perfromTrackData;
    }

    public void setPerfromTrackData(Map<String, String> map) {
        this.perfromTrackData = map;
    }
}
