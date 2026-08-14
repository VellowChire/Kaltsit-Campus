package com.kwad.sdk.api.loader;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.api.C14399c;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.loader.C14429s;
import com.kwad.sdk.api.p1082a.AbstractRunnableC14397b;
import com.kwad.sdk.api.p1082a.C14396a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.aa */
/* JADX INFO: loaded from: classes5.dex */
public final class C14409aa {
    private static final AtomicBoolean aIM = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public static void m66437a(final Context context, final IKsAdSDK iKsAdSDK) {
        if (C14399c.m66374Hv()) {
            return;
        }
        AtomicBoolean atomicBoolean = aIM;
        if (atomicBoolean.get() || context == null || iKsAdSDK == null) {
            return;
        }
        atomicBoolean.set(true);
        C14396a.m66372a(new AbstractRunnableC14397b() { // from class: com.kwad.sdk.api.loader.aa.1
            @Override // com.kwad.sdk.api.p1082a.AbstractRunnableC14397b
            public final void doTask() {
                try {
                    if (Math.abs(System.currentTimeMillis() - C14412b.m66451r(context, "lastUpdateTime")) < C14412b.m66451r(context, "interval") * 1000) {
                        return;
                    }
                    C14429s.m66524HK().mo66525a(new InterfaceC14410ab() { // from class: com.kwad.sdk.api.loader.aa.1.1
                        @Override // com.kwad.sdk.api.loader.InterfaceC14410ab
                        public final Context getContext() {
                            return context;
                        }

                        @Override // com.kwad.sdk.api.loader.InterfaceC14410ab
                        /* JADX INFO: renamed from: HM */
                        public final String mo66439HM() {
                            return C14409aa.m66436HL();
                        }

                        @Override // com.kwad.sdk.api.loader.InterfaceC14410ab
                        /* JADX INFO: renamed from: HN */
                        public final IKsAdSDK mo66440HN() {
                            return iKsAdSDK;
                        }
                    }, new C14429s.c<Boolean>() { // from class: com.kwad.sdk.api.loader.aa.1.2
                        /* JADX INFO: renamed from: d */
                        private static void m66441d(Boolean bool) {
                        }

                        @Override // com.kwad.sdk.api.loader.C14429s.c
                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ void mo66442m(Boolean bool) {
                            m66441d(bool);
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: bv */
    public static void m66438bv(Context context) {
        C14419i.m66472s(context, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: HL */
    public static String m66436HL() {
        String strM66381cV = C14399c.m66381cV("https://open.e.kuaishou.com/rest/e/v3/open/sdk2");
        return !TextUtils.isEmpty(strM66381cV) ? strM66381cV : "https://open.e.kuaishou.com/rest/e/v3/open/sdk2";
    }
}
