package com.kwad.components.p890ad.p894c.p895a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.video.C14010k;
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

/* JADX INFO: renamed from: com.kwad.components.ad.c.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13040a {
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static boolean m59050a(@NonNull AdTemplate adTemplate, final AdVideoPreCacheConfig adVideoPreCacheConfig, final InterfaceC13041b interfaceC13041b) {
        String str;
        String strM68775M = C15132a.m68775M(C15136e.m69168eO(adTemplate));
        if (TextUtils.isEmpty(strM68775M)) {
            m59049a(interfaceC13041b, "字段为null");
            return false;
        }
        final long adVideoPreCacheSize = ((long) adVideoPreCacheConfig.getAdVideoPreCacheSize()) * 1024;
        boolean zM68330a = true;
        if (adVideoPreCacheSize > 0) {
            long j = adVideoPreCacheConfig.isContinueLoadingAll() ? -1L : adVideoPreCacheSize;
            C15072a.a aVar = new C15072a.a();
            C15197f c15197fM69351cm = C15190a.m69351cm(ServiceProvider.getContext());
            if (c15197fM69351cm.m69385fy(strM68775M)) {
                m59048a(interfaceC13041b);
            } else {
                zM68330a = c15197fM69351cm.m69382a(strM68775M, j, aVar, new AdHttpResponseListener() { // from class: com.kwad.components.ad.c.a.a.1

                    /* JADX INFO: renamed from: cr */
                    private boolean f54971cr = false;

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final void onResponseEnd() {
                    }

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final void onResponseStart() {
                    }

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final boolean onReadProgress(long j2, long j3) {
                        if ((j2 >= adVideoPreCacheSize || j2 >= j3) && !this.f54971cr) {
                            this.f54971cr = true;
                            C13040a.m59048a(interfaceC13041b);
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
            String str2 = "";
            if (adVideoPreCacheSize < 0) {
                File fileM68332cO = C15000a.m68327Lx().m68332cO(strM68775M);
                if (!C15637y.m71444Q(fileM68332cO)) {
                    C15072a.a aVar2 = new C15072a.a();
                    zM68330a = C15000a.m68327Lx().m68330a(strM68775M, aVar2);
                    str2 = aVar2.msg;
                }
                adTemplate.setDownloadSize(fileM68332cO != null ? fileM68332cO.length() : 0L);
                if (zM68330a) {
                    m59048a(interfaceC13041b);
                }
            } else {
                m59048a(interfaceC13041b);
            }
            str = str2;
        }
        if (zM68330a) {
            C14010k.m64919n(strM68775M, adVideoPreCacheConfig.getAdVideoPreCacheSize());
        } else {
            m59049a(interfaceC13041b, str);
        }
        return zM68330a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m59048a(InterfaceC13041b interfaceC13041b) {
        if (interfaceC13041b == null) {
            return;
        }
        interfaceC13041b.mo59052ai();
    }

    /* JADX INFO: renamed from: a */
    private static void m59049a(InterfaceC13041b interfaceC13041b, String str) {
        if (interfaceC13041b == null) {
            return;
        }
        interfaceC13041b.mo59053aj();
    }
}
