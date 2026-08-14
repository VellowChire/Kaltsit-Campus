package com.kwad.sdk.collector;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.collector.C14453d;
import com.kwad.sdk.collector.p1086a.C14448a;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15632t;

/* JADX INFO: renamed from: com.kwad.sdk.collector.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14452c {

    /* JADX INFO: renamed from: com.kwad.sdk.collector.c$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo66688b(AppStatusRules appStatusRules);

        /* JADX INFO: renamed from: x */
        void mo66689x(int i, String str);
    }

    /* JADX INFO: renamed from: a */
    public static void m66681a(final Context context, final a aVar) {
        if (context == null) {
            return;
        }
        C14453d.m66691a(context, new C14453d.a() { // from class: com.kwad.sdk.collector.c.1
            @Override // com.kwad.sdk.collector.C14453d.a
            public final void onLoaded() {
                C14452c.m66682b(context, aVar);
            }

            @Override // com.kwad.sdk.collector.C14453d.a
            /* JADX INFO: renamed from: dk */
            public final void mo66678dk(String str) {
                C14994c.m68249e("AppStatusFetchConfigManager", "onLoadError: " + str);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m66682b(final Context context, final a aVar) {
        new AbstractC15096l<C14448a, AppStatusRules>() { // from class: com.kwad.sdk.collector.c.2
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m66684dl(str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: HY, reason: merged with bridge method [inline-methods] */
            public C14448a createRequest() {
                if (!C15632t.m71425UK()) {
                    return new C14448a(null);
                }
                return new C14448a(C15594bt.m71250eD(context));
            }

            @NonNull
            /* JADX INFO: renamed from: dl */
            private static AppStatusRules m66684dl(String str) {
                return AppStatusRules.createFromJson(str);
            }
        }.request(new AbstractC15099o<C14448a, AppStatusRules>() { // from class: com.kwad.sdk.collector.c.3
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m66685a((AppStatusRules) baseResultData);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onStartRequest(@NonNull C14448a c14448a) {
                super.onStartRequest(c14448a);
            }

            /* JADX INFO: renamed from: a */
            private void m66685a(@NonNull AppStatusRules appStatusRules) {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo66688b(appStatusRules);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C14448a c14448a, int i, String str) {
                super.onError(c14448a, i, str);
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo66689x(i, str);
                }
            }
        });
    }
}
