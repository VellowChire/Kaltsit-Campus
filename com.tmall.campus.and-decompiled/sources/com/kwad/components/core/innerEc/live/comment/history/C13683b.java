package com.kwad.components.core.innerEc.live.comment.history;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.components.core.innerEc.live.p999i.C13718e;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.comment.history.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13683b {

    /* JADX INFO: renamed from: TP */
    private final Set<a> f59085TP = new HashSet();

    /* JADX INFO: renamed from: TQ */
    private final AdTemplate f59086TQ;

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.comment.history.b$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo63566c(HistoryCommentsResponse historyCommentsResponse);

        /* JADX INFO: renamed from: rC */
        void mo63567rC();
    }

    public C13683b(AdTemplate adTemplate) {
        this.f59086TQ = adTemplate;
    }

    /* JADX INFO: renamed from: a */
    public final void m63703a(a aVar) {
        this.f59085TP.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m63704b(a aVar) {
        this.f59085TP.remove(aVar);
    }

    /* JADX INFO: renamed from: rA */
    public final void m63705rA() {
        new AbstractC15096l<C13682a, HistoryCommentsResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m63706aH(str);
            }

            @NonNull
            /* JADX INFO: renamed from: aH */
            private static HistoryCommentsResponse m63706aH(String str) {
                JSONObject jSONObject = new JSONObject(str);
                HistoryCommentsResponse historyCommentsResponse = new HistoryCommentsResponse();
                historyCommentsResponse.parseJson(jSONObject);
                return historyCommentsResponse;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: rB, reason: merged with bridge method [inline-methods] */
            public C13682a createRequest() {
                return new C13682a(C13675b.m63679rv().m63682aD(C13718e.m63762aM(C13683b.this.f59086TQ)).m63681aC(C13718e.m63763aN(C13683b.this.f59086TQ)).m63683aE(C13718e.getKwaiUserId()), C13637f.m63463rj());
            }
        }.request(new AbstractC15099o<C13682a, HistoryCommentsResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13682a c13682a, @NonNull final HistoryCommentsResponse historyCommentsResponse) {
                super.onSuccess(c13682a, historyCommentsResponse);
                C14994c.m68247d("HistoryCommentsService", "fetchHistoryComments success");
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13683b.this.m63698a(historyCommentsResponse);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13682a c13682a, int i, final String str) {
                super.onError(c13682a, i, str);
                C14994c.m68247d("HistoryCommentsService", "fetchHistoryComments error: " + str);
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.2.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C14994c.m68246c("HistoryCommentsService", "fetchHistoryComments error", str);
                        C13683b.this.m63702f(new Throwable(str));
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63698a(HistoryCommentsResponse historyCommentsResponse) {
        m63701b(historyCommentsResponse);
    }

    /* JADX INFO: renamed from: b */
    private void m63701b(HistoryCommentsResponse historyCommentsResponse) {
        Iterator<a> it = this.f59085TP.iterator();
        while (it.hasNext()) {
            it.next().mo63566c(historyCommentsResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m63702f(Throwable th) {
        Iterator<a> it = this.f59085TP.iterator();
        while (it.hasNext()) {
            it.next().mo63567rC();
        }
    }
}
