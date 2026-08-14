package com.kwad.sdk.core.request.model;

import android.content.Context;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15580bf;

/* JADX INFO: renamed from: com.kwad.sdk.core.request.model.d */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15127d extends C15131a {
    public String aXo;
    public String aXp;
    public int aXq;
    public int operatorType;

    /* JADX INFO: renamed from: Nt */
    public static C15127d m68763Nt() {
        C15127d c15127d = new C15127d();
        try {
            Context contextM70651Ud = ServiceProvider.m70651Ud();
            c15127d.aXo = C15580bf.m71105dQ(contextM70651Ud);
            c15127d.aXp = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70118Fy();
            c15127d.aXq = C15562aq.m70993dB(contextM70651Ud);
            c15127d.operatorType = C15562aq.m70995e(contextM70651Ud, C15580bf.m71108dT(contextM70651Ud), C15579be.useNetworkStateDisable());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return c15127d;
    }

    /* JADX INFO: renamed from: Nu */
    public static C15127d m68764Nu() {
        C15127d c15127d = new C15127d();
        c15127d.aXq = C15562aq.m70993dB(ServiceProvider.getContext());
        return c15127d;
    }
}
