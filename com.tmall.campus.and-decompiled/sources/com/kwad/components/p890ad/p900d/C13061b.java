package com.kwad.components.p890ad.p900d;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.video.C14010k;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.core.videocache.C15197f;
import com.kwad.sdk.core.videocache.p1131c.C15190a;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15637y;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.components.ad.d.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13061b {
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static boolean m59218a(@NonNull AdTemplate adTemplate, boolean z, final AdVideoPreCacheConfig adVideoPreCacheConfig, final InterfaceC13060a interfaceC13060a) {
        String str;
        String strM68775M = C15132a.m68775M(C15136e.m69168eO(adTemplate));
        if (TextUtils.isEmpty(strM68775M)) {
            return false;
        }
        final long adVideoPreCacheSize = ((long) adVideoPreCacheConfig.getAdVideoPreCacheSize()) * 1024;
        boolean zM68330a = true;
        if (adVideoPreCacheSize > 0) {
            long j = adVideoPreCacheConfig.isContinueLoadingAll() ? -1L : adVideoPreCacheSize;
            C15072a.a aVar = new C15072a.a();
            C15197f c15197fM69351cm = C15190a.m69351cm(ServiceProvider.getContext());
            if (c15197fM69351cm.m69385fy(strM68775M)) {
                m59216a(interfaceC13060a);
            } else {
                zM68330a = c15197fM69351cm.m69382a(strM68775M, j, aVar, new AdHttpResponseListener() { // from class: com.kwad.components.ad.d.b.1

                    /* JADX INFO: renamed from: cr */
                    private boolean f55083cr = false;

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final void onResponseEnd() {
                    }

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final void onResponseStart() {
                    }

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final boolean onReadProgress(long j2, long j3) {
                        if ((j2 >= adVideoPreCacheSize || j2 >= j3) && !this.f55083cr) {
                            this.f55083cr = true;
                            C13061b.m59216a(interfaceC13060a);
                            if (!adVideoPreCacheConfig.isContinueLoadingAll()) {
                                return true;
                            }
                        }
                        return false;
                    }
                });
            }
            str = aVar.msg;
        } else {
            str = "";
            if (adVideoPreCacheSize < 0) {
                File fileM68332cO = C15000a.m68327Lx().m68332cO(strM68775M);
                if (!C15637y.m71444Q(fileM68332cO)) {
                    C15072a.a aVar2 = new C15072a.a();
                    zM68330a = C15000a.m68327Lx().m68330a(strM68775M, aVar2);
                    str = aVar2.msg;
                }
                adTemplate.setDownloadSize(fileM68332cO != null ? fileM68332cO.length() : 0L);
                if (zM68330a) {
                    m59216a(interfaceC13060a);
                }
            } else {
                m59216a(interfaceC13060a);
            }
        }
        if (zM68330a) {
            C14010k.m64919n(strM68775M, adVideoPreCacheConfig.getAdVideoPreCacheSize());
        } else {
            C13350d.m61347a(z, adTemplate, str);
            C13349c.m61327a(z, adTemplate);
            m59217a(interfaceC13060a, str);
        }
        return zM68330a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m59216a(InterfaceC13060a interfaceC13060a) {
        if (interfaceC13060a == null) {
            return;
        }
        interfaceC13060a.mo59214ai();
    }

    /* JADX INFO: renamed from: a */
    private static void m59217a(InterfaceC13060a interfaceC13060a, String str) {
        if (interfaceC13060a == null) {
            return;
        }
        interfaceC13060a.mo59215aj();
    }
}
