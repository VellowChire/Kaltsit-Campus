package com.kwad.sdk.core.p1118h;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15621i;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.h.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15045a {
    private static a aYU;
    private static boolean aYV;
    private static final AtomicBoolean mHasInit = new AtomicBoolean(false);
    private static boolean aYW = true;

    /* JADX INFO: renamed from: com.kwad.sdk.core.h.a$a */
    @KsJson
    public static class a extends C15131a {
        public List<String> aYX;
        public int aYY;
        public List<String> aYZ;
        public List<String> aZa;
    }

    /* JADX INFO: renamed from: Ov */
    public static void m68518Ov() {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.h.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (C15045a.mHasInit.getAndSet(true)) {
                    return;
                }
                try {
                    a unused = C15045a.aYU = new a();
                    boolean unused2 = C15045a.aYV = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70153Gf();
                    String strMo70154Gg = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70154Gg();
                    if (C15045a.aYV && !TextUtils.isEmpty(strMo70154Gg)) {
                        C15045a.aYU.parseJson(new JSONObject(strMo70154Gg));
                        C15045a.m68519Ow();
                        return;
                    }
                    boolean unused3 = C15045a.aYW = C15045a.aYV;
                } catch (Throwable unused4) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ow */
    public static void m68519Ow() {
        aYW = true;
        if (aYU == null) {
            return;
        }
        m68526eI(m68520Ox());
        C15554ai.m70956l("ksadsdk_tk_switch", "tk_config", aYW);
    }

    /* JADX INFO: renamed from: eI */
    private static void m68526eI(int i) {
        for (int i2 = 0; i2 < Integer.toBinaryString(i).length(); i2++) {
            if (((1 << i2) & i) != 0) {
                aYW = false;
                m68527eJ(i2);
                if (aYW) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: eJ */
    private static void m68527eJ(int i) {
        if (i == 0) {
            if (aYU.aYZ.contains(C15594bt.m71228WN())) {
                return;
            }
            aYW = true;
        } else if (i == 1) {
            if (aYU.aYY < C15594bt.m71238WX()) {
                aYW = true;
            }
        } else if (i == 2) {
            if (aYU.aYX.contains(BuildConfig.VERSION_NAME)) {
                return;
            }
            aYW = true;
        } else if (i == 3 && !aYU.aZa.contains(C15594bt.m71227WM())) {
            aYW = true;
        }
    }

    /* JADX INFO: renamed from: Ox */
    private static int m68520Ox() {
        int i = !aYU.aYZ.isEmpty() ? 1 : 0;
        a aVar = aYU;
        int i2 = aVar.aYY != 0 ? 2 : 0;
        return ((i ^ i2) ^ (!aVar.aYX.isEmpty() ? 4 : 0)) ^ (aYU.aZa.isEmpty() ? 0 : 8);
    }

    /* JADX INFO: renamed from: Oy */
    public static boolean m68521Oy() {
        if (mHasInit.get()) {
            return aYW;
        }
        return C15554ai.m70958m("ksadsdk_tk_switch", "tk_config", true);
    }
}
