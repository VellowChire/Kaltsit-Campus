package com.p1580ut.mini.exposure;

import android.text.TextUtils;
import android.view.View;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class ExposureView {
    public static final int INITIAL = 0;
    public static final int SEEN = 1;
    public static final int UNSEEN = 2;
    public String block;
    public String tag;
    public View view;
    public Map<String, Object> viewData;
    public long beginTime = 0;
    public long endTime = 0;
    public long lastCalTime = 0;
    public int lastState = 0;
    public double area = 0.0d;

    public ExposureView(View view) {
        this.view = view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ExposureView)) {
            return TextUtils.equals(this.tag, ((ExposureView) obj).tag);
        }
        return false;
    }

    public int hashCode() {
        return this.tag.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.view.getClass().getSimpleName());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.tag);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(TextUtils.isEmpty(this.view.getContentDescription()) ? "" : this.view.getContentDescription());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(getState(this.lastState));
        return sb.toString();
    }

    private String getState(int i) {
        if (i == 1) {
            return "可见";
        }
        if (i == 2) {
            return "不可见";
        }
        return "初始值";
    }

    public boolean isSatisfyTimeRequired() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.beginTime;
        ExpLogger.m83309d(null, "tag", this.tag, "duration", Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis > ((long) ExposureConfigMgr.timeThreshold) && jCurrentTimeMillis < ((long) ExposureConfigMgr.maxTimeThreshold);
    }
}
