package com.kwad.components.core.innerEc.live.like;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.components.core.innerEc.live.p999i.C13718e;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.like.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13721b {

    /* JADX INFO: renamed from: TQ */
    private final AdTemplate f59169TQ;

    /* JADX INFO: renamed from: Xh */
    private final Set<a> f59170Xh = new HashSet();

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.like.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo63669a(LikeResponse likeResponse);

        /* JADX INFO: renamed from: sz */
        void mo63670sz();
    }

    public C13721b(AdTemplate adTemplate) {
        this.f59169TQ = adTemplate;
    }

    /* JADX INFO: renamed from: a */
    public final void m63773a(a aVar) {
        this.f59170Xh.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m63775b(a aVar) {
        this.f59170Xh.remove(aVar);
    }

    /* JADX INFO: renamed from: aZ */
    public final void m63774aZ(final int i) {
        new AbstractC15096l<C13720a, LikeResponse>() { // from class: com.kwad.components.core.innerEc.live.like.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m63776aN(str);
            }

            @NonNull
            /* JADX INFO: renamed from: aN */
            private static LikeResponse m63776aN(String str) {
                JSONObject jSONObject = new JSONObject(str);
                LikeResponse likeResponse = new LikeResponse();
                likeResponse.parseJson(jSONObject);
                return likeResponse;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: sI, reason: merged with bridge method [inline-methods] */
            public C13720a createRequest() {
                return new C13720a(C13675b.m63679rv().m63682aD(C13718e.m63762aM(C13721b.this.f59169TQ)).m63685aV(i).m63680I(1L).m63681aC(C13718e.m63763aN(C13721b.this.f59169TQ)).m63683aE(C13718e.getKwaiUserId()), C13637f.m63463rj());
            }
        }.request(new AbstractC15099o<C13720a, LikeResponse>() { // from class: com.kwad.components.core.innerEc.live.like.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13720a c13720a, @NonNull final LikeResponse likeResponse) {
                super.onSuccess(c13720a, likeResponse);
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.like.b.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13721b.this.m63768a(likeResponse);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13720a c13720a, int i2, String str) {
                super.onError(c13720a, i2, str);
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.like.b.2.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13721b.this.m63772k(null);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63768a(LikeResponse likeResponse) {
        try {
            m63771b(likeResponse);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m63771b(LikeResponse likeResponse) {
        Iterator<a> it = this.f59170Xh.iterator();
        while (it.hasNext()) {
            it.next().mo63669a(likeResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m63772k(Throwable th) {
        try {
            Iterator<a> it = this.f59170Xh.iterator();
            while (it.hasNext()) {
                it.next().mo63670sz();
            }
        } catch (Throwable th2) {
            ServiceProvider.reportSdkCaughtException(th2);
        }
    }
}
