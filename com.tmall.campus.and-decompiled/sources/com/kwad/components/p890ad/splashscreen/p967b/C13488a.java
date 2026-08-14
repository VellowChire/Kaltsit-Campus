package com.kwad.components.p890ad.splashscreen.p967b;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.config.item.C14973d;
import com.kwad.sdk.core.config.item.C14981l;
import com.kwad.sdk.core.config.item.C14988s;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13488a {

    /* JADX INFO: renamed from: Hj */
    public static C14981l f57851Hj = new C14981l("splashTimeOutMilliSecond", 5000);

    /* JADX INFO: renamed from: Hk */
    public static C14988s f57852Hk = new C14988s("splashTimerTips", "");

    /* JADX INFO: renamed from: Hl */
    public static C14988s f57853Hl = new C14988s("splashBtnText", "点击跳转详情页或第三方应用");

    /* JADX INFO: renamed from: Hm */
    public static C14973d f57854Hm = new C14973d("splashCropNewSwitch", true);

    /* JADX INFO: renamed from: Hn */
    public static C14973d f57855Hn = new C14973d("splashAdLoadProcessChange", false);

    /* JADX INFO: renamed from: Ho */
    public static C14981l f57856Ho = new C14981l("splashMaterialDownloadTimeMs", 500);

    @InvokeBy(invokerClass = C14969e.class, methodId = "initConfigList")
    public static void init() {
    }
}
