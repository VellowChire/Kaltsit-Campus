package com.kwad.sdk.core.p1104b.p1105a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.contentalliance.coupon.model.ActivityInfo;
import com.kwad.sdk.core.config.item.C14978i;
import com.kwad.sdk.core.config.item.C14980k;
import com.kwad.sdk.core.config.item.InstallActivateReminderConfigItem;
import com.kwad.sdk.core.response.model.C15141a;
import com.kwad.sdk.core.response.model.SdkConfigData;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.fg */
/* JADX INFO: loaded from: classes5.dex */
public final class C14698fg {
    @InvokeBy(invokerClass = C14757hl.class, methodId = "registerHolder")
    /* JADX INFO: renamed from: LS */
    public static void m67523LS() {
        C14757hl.m67636LT().put(C15141a.class, new C14836kj());
        C14757hl.m67636LT().put(SdkConfigData.TemplateConfigMap.class, new C14913nf());
        C14757hl.m67636LT().put(C14980k.a.class, new C14737gs());
        C14757hl.m67636LT().put(SdkConfigData.CouponActiveConfig.class, new C14647dj());
        C14757hl.m67636LT().put(ActivityInfo.class, new C14691f());
        C14757hl.m67636LT().put(InstallActivateReminderConfigItem.InstallActivateReminderConfig.class, new C14738gt());
        C14757hl.m67636LT().put(C14978i.a.class, new C14729gk());
    }
}
