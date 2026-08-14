package com.kwad.sdk.service;

import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.components.core.internal.api.C13759d;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.internal.api.VideoPlayConfigImpl;
import com.kwad.components.core.p1032q.C13933b;
import com.kwad.components.core.p1034s.p1035a.C13954a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.core.page.C13846a;
import com.kwad.components.core.page.C13871g;
import com.kwad.components.p890ad.feed.FeedDownloadActivityProxy;
import com.kwad.components.p890ad.fullscreen.KsFullScreenLandScapeVideoActivityProxy;
import com.kwad.components.p890ad.fullscreen.KsFullScreenVideoActivityProxy;
import com.kwad.components.p890ad.reward.KSRewardLandScapeVideoActivityProxy;
import com.kwad.components.p890ad.reward.KSRewardVideoActivityProxy;
import com.kwad.components.p890ad.reward.retryReward.C13454a;
import com.kwad.framework.filedownloader.services.FileDownloadServiceProxy;
import com.kwad.sdk.collector.p1087b.C14451a;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.service.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15534c {
    private static final Map<Class<?>, Class<?>> bnV = new HashMap(128);
    private static final Map<Class<?>, Class<?>> bnW = new HashMap();
    private static boolean bnX = false;
    private static boolean bnY = false;

    public static void init() {
        m70658TY();
        m70660Ua();
    }

    /* JADX INFO: renamed from: TY */
    private static synchronized void m70658TY() {
        if (bnX) {
            return;
        }
        m70659TZ();
        bnX = true;
    }

    @ForInvoker(methodId = "initComponentProxyForInvoker")
    /* JADX INFO: renamed from: TZ */
    private static void m70659TZ() {
        FeedDownloadActivityProxy.register();
        KsFullScreenLandScapeVideoActivityProxy.register();
        KsFullScreenVideoActivityProxy.register();
        KSRewardLandScapeVideoActivityProxy.register();
        KSRewardVideoActivityProxy.register();
        C13846a.register();
        AdWebViewActivityProxy.register();
        AdWebViewVideoActivityProxy.register();
        C13871g.register();
        C13954a.register();
        FileDownloadServiceProxy.register();
        C14451a.register();
        C15522a.register();
    }

    public static void putComponentProxy(Class<?> cls, Class<?> cls2) {
        bnV.put(cls, cls2);
    }

    /* JADX INFO: renamed from: g */
    public static Class<?> m70663g(Class<?> cls) {
        m70658TY();
        return bnV.get(cls);
    }

    /* JADX INFO: renamed from: Ua */
    private static synchronized void m70660Ua() {
        if (bnY) {
            return;
        }
        m70661Ub();
        bnY = true;
    }

    @ForInvoker(methodId = "initModeImplForInvoker")
    /* JADX INFO: renamed from: Ub */
    private static void m70661Ub() {
        C13454a.register();
        KSAdVideoPlayConfigImpl.register();
        C13759d.register();
        VideoPlayConfigImpl.register();
        C13933b.register();
        SceneImpl.register();
    }

    /* JADX INFO: renamed from: a */
    public static void m70662a(Class cls, Class cls2) {
        bnW.put(cls, cls2);
    }

    /* JADX INFO: renamed from: h */
    public static Class<?> m70664h(Class<?> cls) {
        m70660Ua();
        return bnW.get(cls);
    }
}
