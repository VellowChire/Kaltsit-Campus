package com.taobao.falco;

import com.taobao.analysis.p1452v3.FalcoSpan;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoTouchActionSpan extends FalcoSpan {

    public interface SpanCallback {
        void onTouchActionSpan(FalcoTouchActionSpan falcoTouchActionSpan);
    }

    String getPageName();

    String getPageUrl();

    long getRecentTouchTime();

    long getTouchUpTime();

    public static class Point {

        /* JADX INFO: renamed from: x */
        public float f71289x;

        /* JADX INFO: renamed from: y */
        public float f71290y;

        public Point(float f, float f2) {
            this.f71289x = f;
            this.f71290y = f2;
        }
    }
}
