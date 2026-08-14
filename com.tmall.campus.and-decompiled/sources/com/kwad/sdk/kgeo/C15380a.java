package com.kwad.sdk.kgeo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.request.C13939b;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.kgeo.C15382c;
import com.kwad.sdk.service.ServiceProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.kgeo.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15380a {
    private static String bhx;
    private static KGeoInfo bhy;
    private static final AtomicBoolean bhz = new AtomicBoolean();

    /* JADX INFO: renamed from: fc */
    public static void m70190fc(int i) {
        if (i == 0) {
            return;
        }
        if (i == 1) {
            m70187RC();
        } else if (i == 2) {
            C13939b.m64620vQ().m64621a(new C13939b.a() { // from class: com.kwad.sdk.kgeo.a.1
                @Override // com.kwad.components.core.request.C13939b.a
                /* JADX INFO: renamed from: vS */
                public final void mo64624vS() {
                    C13939b.m64620vQ().m64622b(this);
                    C15380a.m70187RC();
                }
            });
        }
    }

    @Nullable
    /* JADX INFO: renamed from: Fy */
    public static String m70185Fy() {
        return bhx;
    }

    @Nullable
    /* JADX INFO: renamed from: RB */
    public static KGeoInfo m70186RB() {
        return bhy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: RC */
    public static void m70187RC() {
        try {
            if (bhz.getAndSet(true)) {
                return;
            }
            C15382c.m70196a(ServiceProvider.m70651Ud(), new C15382c.a() { // from class: com.kwad.sdk.kgeo.a.2
                @Override // com.kwad.sdk.kgeo.C15382c.a
                public final void onSuccess(String str) {
                    String unused = C15380a.bhx = str;
                    C15380a.m70188RD();
                }

                @Override // com.kwad.sdk.kgeo.C15382c.a
                /* JADX INFO: renamed from: rc */
                public final void mo70193rc() {
                    C15380a.m70188RD();
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: RD */
    public static void m70188RD() {
        try {
            new AbstractC15096l<InterfaceC15086f, KGeoResultData>() { // from class: com.kwad.sdk.kgeo.a.3
                @Override // com.kwad.sdk.core.network.AbstractC15096l
                @NonNull
                public final /* synthetic */ BaseResultData parseData(String str) {
                    return m70194gO(str);
                }

                @NonNull
                /* JADX INFO: renamed from: gO */
                private static KGeoResultData m70194gO(String str) {
                    KGeoResultData kGeoResultData = new KGeoResultData();
                    kGeoResultData.parseJson(new JSONObject(str));
                    return kGeoResultData;
                }

                @Override // com.kwad.sdk.core.network.AbstractC15071a
                @NonNull
                public final InterfaceC15086f createRequest() {
                    return new C15381b();
                }
            }.request(new AbstractC15099o<InterfaceC15086f, KGeoResultData>() { // from class: com.kwad.sdk.kgeo.a.4
                @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
                public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                    m70195a((KGeoResultData) baseResultData);
                }

                /* JADX INFO: renamed from: a */
                private static void m70195a(@NonNull KGeoResultData kGeoResultData) {
                    KGeoInfo unused = C15380a.bhy = kGeoResultData.kGeoInfo;
                }
            });
        } catch (Throwable unused) {
        }
    }
}
