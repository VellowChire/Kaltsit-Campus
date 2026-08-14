package com.byazt.p765xf;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xf.w */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10703w {
    JSONObject getCustomLocalConfig();

    boolean getHttps();

    Map<String, Object> getLocalExtra();

    InterfaceC10700mj getMediationConfigUserInfoForSegment();

    String getOpensdkVer();

    String getPublisherDid();

    boolean isOpenAdnTest();

    boolean isSupportH265();

    boolean isSupportSplashZoomout();

    boolean isWxInstalled();

    String wxAppId();
}
