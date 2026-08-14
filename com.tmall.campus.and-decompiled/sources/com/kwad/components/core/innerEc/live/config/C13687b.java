package com.kwad.components.core.innerEc.live.config;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.components.core.innerEc.live.config.net.C13694g;
import com.kwad.components.core.innerEc.live.config.net.C13695h;
import com.kwad.components.core.innerEc.live.config.net.LiveStartPlayResult;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p993c.C13680a;
import com.kwad.components.core.innerEc.live.p999i.C13717d;
import com.kwad.components.core.innerEc.live.p999i.C13718e;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.config.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13687b {

    /* JADX INFO: renamed from: TZ */
    private final Set<InterfaceC13686a> f59104TZ = new HashSet();

    /* JADX INFO: renamed from: Ua */
    public C13680a f59105Ua;

    /* JADX INFO: renamed from: Ub */
    private C13662b f59106Ub;
    private final AdTemplate mAdTemplate;

    public C13687b(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    /* JADX INFO: renamed from: a */
    public final void m63723a(InterfaceC13686a interfaceC13686a) {
        this.f59104TZ.add(interfaceC13686a);
    }

    /* JADX INFO: renamed from: b */
    public final void m63724b(InterfaceC13686a interfaceC13686a) {
        this.f59104TZ.remove(interfaceC13686a);
    }

    /* JADX INFO: renamed from: a */
    public final void m63722a(C13662b c13662b) {
        this.f59106Ub = c13662b;
        this.f59105Ua = c13662b.f58895UJ;
    }

    /* JADX INFO: renamed from: rE */
    public final void m63725rE() {
        new AbstractC15096l<C13695h, LiveStartPlayResult>() { // from class: com.kwad.components.core.innerEc.live.config.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m63726aJ(str);
            }

            @NonNull
            /* JADX INFO: renamed from: aJ */
            private static LiveStartPlayResult m63726aJ(String str) {
                C14994c.m68247d("LivePlayConfigService", "parseData dataBody: " + str);
                JSONObject jSONObject = new JSONObject(str);
                LiveStartPlayResult liveStartPlayResult = new LiveStartPlayResult();
                liveStartPlayResult.parseJson(jSONObject);
                return liveStartPlayResult;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: rF, reason: merged with bridge method [inline-methods] */
            public C13695h createRequest() {
                C14994c.m68247d("LivePlayConfigService", "createRequest call ");
                C13675b c13675bM63683aE = C13675b.m63679rv().m63682aD(C13718e.m63762aM(C13687b.this.mAdTemplate)).m63681aC(C13718e.m63763aN(C13687b.this.mAdTemplate)).m63683aE(C13718e.getKwaiUserId());
                C14994c.m68247d("LivePlayConfigService", "liveParam: " + c13675bM63683aE.toString());
                Map mapM63463rj = C13637f.m63463rj();
                if (mapM63463rj == null) {
                    mapM63463rj = new HashMap();
                }
                return new C13695h(c13675bM63683aE, mapM63463rj);
            }
        }.request(new AbstractC15099o<C13695h, LiveStartPlayResult>() { // from class: com.kwad.components.core.innerEc.live.config.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13695h c13695h, @NonNull final LiveStartPlayResult liveStartPlayResult) {
                super.onSuccess(c13695h, liveStartPlayResult);
                boolean zIsValid = liveStartPlayResult.mStartPlayConfig.isValid();
                C14994c.m68247d("LivePlayConfigService", "requestStartPlay success isValid: " + zIsValid + " liveEnd: " + liveStartPlayResult.mStartPlayConfig.m63732rH());
                if (zIsValid) {
                    C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.config.b.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C14994c.m68254i("LivePlayConfigService", "fetchDataSource success");
                            C13687b.this.m63719c(liveStartPlayResult.mStartPlayConfig);
                        }
                    });
                    return;
                }
                if (liveStartPlayResult.mStartPlayConfig.m63732rH()) {
                    C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.config.b.2.2
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C14994c.m68254i("LivePlayConfigService", "fetchDataSource success but live end");
                            C13687b.this.m63720d(liveStartPlayResult.mStartPlayConfig);
                        }
                    });
                    C14994c.m68247d("LivePlayConfigService", "requestStartPlay liveEnd");
                    C15085e c15085e = C15085e.aTe;
                    onError(c13695h, c15085e.errorCode, c15085e.msg);
                    return;
                }
                if (liveStartPlayResult.mStartPlayConfig.m63731rG()) {
                    C14994c.m68247d("LivePlayConfigService", "requestStartPlay isLiveError");
                    onError(c13695h, liveStartPlayResult.mStartPlayConfig.f59130Ut, "");
                } else {
                    C14994c.m68247d("LivePlayConfigService", "requestStartPlay success but newPlayConfig is null");
                    C15085e c15085e2 = C15085e.aTe;
                    onError(c13695h, c15085e2.errorCode, c15085e2.msg);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13695h c13695h, final int i, final String str) {
                super.onError(c13695h, i, str);
                C14994c.m68247d("LivePlayConfigService", "requestStartPlay error");
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.config.b.2.3
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C14994c.m68249e("LivePlayConfigService", "fetchDataSource error");
                        C13687b.this.m63721g(new ServerException(i, -1, str));
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m63719c(C13694g c13694g) {
        try {
            C13717d.m63761a(this.f59106Ub, c13694g, c13694g.isValid());
            for (InterfaceC13686a interfaceC13686a : this.f59104TZ) {
                if (c13694g.m63731rG()) {
                    interfaceC13686a.mo63512a(c13694g);
                } else {
                    interfaceC13686a.mo63513b(c13694g);
                }
            }
            if (c13694g.f59130Ut == 601) {
                this.f59106Ub.f58895UJ.m63694h(new ServerException(c13694g.f59130Ut, 0, "startPlay error"));
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m63720d(C13694g c13694g) {
        try {
            for (InterfaceC13686a interfaceC13686a : this.f59104TZ) {
                if (c13694g.m63731rG()) {
                    interfaceC13686a.mo63512a(c13694g);
                } else {
                    interfaceC13686a.mo63513b(c13694g);
                }
            }
            if (c13694g.f59130Ut == 601) {
                this.f59106Ub.f58895UJ.m63694h(new ServerException(c13694g.f59130Ut, 0, "startPlay error"));
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m63721g(Throwable th) {
        try {
            if (th instanceof ServerException) {
                ServerException serverException = (ServerException) th;
                if (serverException.errorCode == 601) {
                    this.f59106Ub.f58895UJ.m63694h(serverException);
                    return;
                } else {
                    C14994c.m68250e("LivePlayConfigService", "onStartPlayRequestError error", th);
                    return;
                }
            }
            C14994c.m68250e("LivePlayConfigService", "onStartPlayRequestError error", th);
        } catch (Throwable th2) {
            ServiceProvider.reportSdkCaughtException(th2);
        }
    }
}
