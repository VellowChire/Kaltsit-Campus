package com.kwad.components.core.innerEc.local;

import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.local.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13752a {
    private static final CancelInfo aaE = new CancelInfo();

    /* JADX INFO: renamed from: bo */
    public static boolean m63898bo(int i) {
        C14994c.m68247d("LoginLocalCounter", "checkEnableInnerEc maxCount: " + i);
        return i <= 0 || aaE.getCancelCount() < i;
    }

    public static int getCancelCount() {
        return aaE.getCancelCount();
    }

    /* JADX INFO: renamed from: f */
    public static void m63899f(AdTemplate adTemplate, String str) {
        C14994c.m68247d("LoginLocalCounter", "onAuthFail: " + str);
        aaE.checkAndAdd();
        m63896aO(adTemplate);
    }

    /* JADX INFO: renamed from: g */
    public static void m63900g(AdTemplate adTemplate, String str) {
        C14994c.m68247d("LoginLocalCounter", "onAuthCancel: " + str);
        aaE.checkAndAdd();
        m63896aO(adTemplate);
    }

    /* JADX INFO: renamed from: aQ */
    public static void m63897aQ(String str) {
        C14994c.m68247d("LoginLocalCounter", "onAuthSuccess: " + str);
        aaE.reset();
    }

    /* JADX INFO: renamed from: aO */
    private static void m63896aO(AdTemplate adTemplate) {
        AdTemplate.isInnerEcCancelDowngrade = !m63898bo(C15133b.m69134ey(adTemplate));
    }
}
