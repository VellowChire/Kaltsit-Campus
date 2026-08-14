package com.kwad.components.core.request;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.config.C14966b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.request.model.C15128e;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15553ah;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15621i;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.request.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C13945h {
    private static final AtomicBoolean sHasInit = new AtomicBoolean();
    private static volatile boolean ajH = false;
    private static final List<a> ajI = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.kwad.components.core.request.h$a */
    public interface a {
        /* JADX INFO: renamed from: d */
        void mo64640d(@NonNull SdkConfigData sdkConfigData);

        /* JADX INFO: renamed from: vZ */
        void mo64641vZ();
    }

    /* JADX INFO: renamed from: com.kwad.components.core.request.h$b */
    public interface b extends a {
        /* JADX INFO: renamed from: wa */
        void mo64642wa();
    }

    public static /* synthetic */ boolean access$102(boolean z) {
        ajH = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m64626a(a aVar) {
        C14994c.m68247d("ConfigRequestManager", "init config");
        if (sHasInit.get()) {
            C14994c.m68247d("ConfigRequestManager", "config request manager has init");
        } else {
            ajI.add(aVar);
            C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.request.h.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    Context contextM70651Ud = ServiceProvider.m70651Ud();
                    C15554ai.m70955l(contextM70651Ud, C15554ai.m70934dq(contextM70651Ud) + 1);
                    C14969e.m68214bN(contextM70651Ud);
                    C13945h.m64633vV();
                    C13945h.m64632vU();
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m64628b(a aVar) {
        try {
            ajI.add(aVar);
            if (C14969e.isLoaded()) {
                aVar.mo64641vZ();
            }
            if (ajH) {
                aVar.mo64640d(C14969e.m68124JS());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: vU */
    public static void m64632vU() {
        C14994c.m68247d("ConfigRequestManager", "requestConfig");
        new AbstractC15096l<C13944g, SdkConfigData>() { // from class: com.kwad.components.core.request.h.2
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m64636bh(str);
            }

            @NonNull
            /* JADX INFO: renamed from: bh */
            private static SdkConfigData m64636bh(String str) {
                SdkConfigData sdkConfigData = new SdkConfigData();
                try {
                    C15554ai.m70914as(ServiceProvider.m70651Ud(), str);
                    sdkConfigData.parseJson(new JSONObject(str));
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
                return sdkConfigData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: vY, reason: merged with bridge method [inline-methods] */
            public C13944g createRequest() {
                GlobalThreadPools.m69226Oi().execute(new Runnable() { // from class: com.kwad.components.core.request.h.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C15128e.m68765Nv();
                        } catch (Throwable unused) {
                        }
                    }
                });
                return new C13944g();
            }
        }.request(new AbstractC15099o<C13944g, SdkConfigData>() { // from class: com.kwad.components.core.request.h.3
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m64639c((SdkConfigData) baseResultData);
            }

            /* JADX INFO: renamed from: c */
            private static void m64639c(@NonNull SdkConfigData sdkConfigData) {
                try {
                    C14994c.m68243W("ConfigRequestManager", "load config success");
                    C14966b.m68074bL(ServiceProvider.m70651Ud());
                    C14969e.m68217f(sdkConfigData);
                    C13945h.access$102(true);
                    C13945h.m64627a(sdkConfigData);
                    C15553ah.m70846Va();
                    C15553ah.m70840UU();
                    C15554ai.m70955l(ServiceProvider.m70651Ud(), 0);
                    if (C15554ai.m70871Vh() != C14969e.m68155KG()) {
                        C15554ai.m70945f(ServiceProvider.m70651Ud(), C14969e.m68155KG());
                    }
                    C13945h.sHasInit.set(true);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13944g c13944g, int i, String str) {
                super.onError(c13944g, i, str);
                C14994c.m68247d("ConfigRequestManager", "onError errorCode=" + i + " errorMsg=" + str);
                C13945h.m64630q(i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vV */
    public static void m64633vV() {
        Iterator<a> it = ajI.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo64641vZ();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m64627a(@NonNull SdkConfigData sdkConfigData) {
        Iterator<a> it = ajI.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo64640d(sdkConfigData);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static void m64630q(int i, String str) {
        for (a aVar : ajI) {
            try {
                if (aVar instanceof b) {
                    ((b) aVar).mo64642wa();
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }
}
