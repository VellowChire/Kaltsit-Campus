package com.taobao.falco;

import com.taobao.falco.FalcoLoadActionSpan;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoViewNavigator {

    public static class FalcoViewInfo {
        public boolean isHomePage;
        public int pageCode;
        public String pageName;
        public String pageUrl;
        public String transitionType;
    }

    void beginTransitionWithViewInfo(FalcoViewInfo falcoViewInfo);

    void finishTransitionWithViewInfo(FalcoViewInfo falcoViewInfo);

    void getViewLoadActionSpan(FalcoViewInfo falcoViewInfo, FalcoLoadActionSpan.SpanCallback spanCallback);
}
