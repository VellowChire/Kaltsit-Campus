package com.kwad.components.core.innerEc.live.comment.sendcomment;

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
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.comment.sendcomment.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13685b {

    /* JADX INFO: renamed from: TQ */
    private final AdTemplate f59093TQ;

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.comment.sendcomment.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo63568a(LiveSendCommentResponse liveSendCommentResponse, C13675b c13675b);
    }

    public C13685b(AdTemplate adTemplate) {
        this.f59093TQ = adTemplate;
    }

    /* JADX INFO: renamed from: a */
    public final void m63710a(String str, final a aVar) {
        final C13675b c13675bM63683aE = C13675b.m63679rv().m63682aD(C13718e.m63762aM(this.f59093TQ)).m63681aC(C13718e.m63763aN(this.f59093TQ)).m63684aF(str).m63683aE(C13718e.getKwaiUserId());
        new AbstractC15096l<C13684a, LiveSendCommentResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str2) {
                return m63711aI(str2);
            }

            @NonNull
            /* JADX INFO: renamed from: aI */
            private static LiveSendCommentResponse m63711aI(String str2) {
                JSONObject jSONObject = new JSONObject(str2);
                LiveSendCommentResponse liveSendCommentResponse = new LiveSendCommentResponse();
                liveSendCommentResponse.parseJson(jSONObject);
                return liveSendCommentResponse;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: rD, reason: merged with bridge method [inline-methods] */
            public C13684a createRequest() {
                return new C13684a(c13675bM63683aE, C13637f.m63463rj());
            }
        }.request(new AbstractC15099o<C13684a, LiveSendCommentResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13684a c13684a, @NonNull final LiveSendCommentResponse liveSendCommentResponse) {
                super.onSuccess(c13684a, liveSendCommentResponse);
                C14994c.m68247d("LiveSendCommentService", "sendComment success");
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        aVar.mo63568a(liveSendCommentResponse, c13675bM63683aE);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13684a c13684a, final int i, final String str2) {
                super.onError(c13684a, i, str2);
                C14994c.m68247d("LiveSendCommentService", "sendComment error: " + str2);
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.2.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                    }
                });
            }
        });
    }
}
