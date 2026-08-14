package com.taobao.falco;

import com.taobao.analysis.p1452v3.FalcoSpan;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoLoadActionSpan extends FalcoSpan {

    public interface SpanCallback {
        void onLoadActionSpan(FalcoLoadActionSpan falcoLoadActionSpan);
    }

    void bindSubLoadActionSpan(FalcoLoadActionSpan falcoLoadActionSpan);

    void containerInitStart(Long l);

    void copyPropsFromSpan(FalcoLoadActionSpan falcoLoadActionSpan);

    void firstLoad(boolean z);

    void fromPageName(String str);

    void fromPageUrl(String str);

    String getFalcoId();

    long getUserActionStart();

    void mainDocRequestEnd(Long l);

    void mainDocRequestStart(Long l);

    void pageCreateEnd(Long l);

    void pageCreateStart(Long l);

    void pageFFSPTime(Long l);

    void pageFcpTime(Long l);

    void pageFirstFrameRenderEnd(Long l);

    void pageFirstFrameRenderStart(Long l);

    void pageFspTime(Long l);

    void pageLevel(String str);

    void pageName(String str);

    void pageType(String str);

    void pageUrl(String str);

    void techStack(String str);

    void transitionType(String str);

    void userActionStart(Long l);
}
