package com.kwad.components.core.innerEc.live.video.reconnect;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.base.C13675b;
import com.kwad.components.core.innerEc.live.p999i.C13718e;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILiveFetchCallback;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IPlayerReconnect;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.video.reconnect.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13729c implements IPlayerReconnect {

    /* JADX INFO: renamed from: Uz */
    private final String f59186Uz;

    /* JADX INFO: renamed from: XS */
    private final Set<Object> f59187XS = new HashSet();

    @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IPlayerReconnect
    public final void stopReconnect() {
    }

    public C13729c(String str) {
        this.f59186Uz = str;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IPlayerReconnect
    public final void fetchDataSource(int i, String str, String str2, ILiveFetchCallback iLiveFetchCallback) {
        try {
            m63786a(i, str, str2, iLiveFetchCallback);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m63786a(int i, final String str, final String str2, final ILiveFetchCallback iLiveFetchCallback) {
        C14994c.m68254i("LivePlayerReconnectManager", "fetchDataSource reason: " + i);
        new AbstractC15096l<C13728b, LiveGetPlayUrlResult>() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str3) {
                return m63792aP(str3);
            }

            @NonNull
            /* JADX INFO: renamed from: aP */
            private static LiveGetPlayUrlResult m63792aP(String str3) {
                JSONObject jSONObject = new JSONObject(str3);
                LiveGetPlayUrlResult liveGetPlayUrlResult = new LiveGetPlayUrlResult();
                liveGetPlayUrlResult.parseJson(jSONObject);
                return liveGetPlayUrlResult;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: sN, reason: merged with bridge method [inline-methods] */
            public C13728b createRequest() {
                C13675b c13675bM63683aE = C13675b.m63679rv().m63682aD(str).m63681aC(str2).m63683aE(C13718e.getKwaiUserId());
                Map mapM63463rj = C13637f.m63463rj();
                if (mapM63463rj == null) {
                    mapM63463rj = new HashMap();
                }
                return new C13728b(c13675bM63683aE, mapM63463rj);
            }
        }.request(new AbstractC15099o<C13728b, LiveGetPlayUrlResult>() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13728b c13728b, @NonNull final LiveGetPlayUrlResult liveGetPlayUrlResult) {
                super.onSuccess(c13728b, liveGetPlayUrlResult);
                C14994c.m68247d("LivePlayerReconnectManager", "requestStartPlay response: " + liveGetPlayUrlResult);
                if (liveGetPlayUrlResult.isResultOk()) {
                    C14994c.m68247d("LivePlayerReconnectManager", "requestStartPlay success");
                    C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            C13729c.this.m63787a(liveGetPlayUrlResult.mPlayUrlConfig, iLiveFetchCallback);
                        }
                    });
                } else {
                    C14994c.m68247d("LivePlayerReconnectManager", "requestStartPlay success but newPlayConfig is null");
                    C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2.2
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13729c c13729c = C13729c.this;
                            C15085e c15085e = C15085e.aTe;
                            new ServerException(c15085e.errorCode, 0, c15085e.msg);
                            C13729c.m63791sM();
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13728b c13728b, final int i2, final String str3) {
                super.onError(c13728b, i2, str3);
                C14994c.m68247d("LivePlayerReconnectManager", "requestStartPlay error, errorCode: " + i2 + ", errorMsg: " + str3);
                C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2.3
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13729c c13729c = C13729c.this;
                        new ServerException(i2, 0, str3);
                        C13729c.m63791sM();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63787a(C13727a c13727a, ILiveFetchCallback iLiveFetchCallback) {
        if (iLiveFetchCallback != null) {
            try {
                iLiveFetchCallback.onSucceed(c13727a.f59185XR);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
        }
        m63790sL();
    }

    /* JADX INFO: renamed from: sL */
    private static void m63790sL() {
        C14994c.m68254i("LivePlayerReconnectManager", "requestPlaySuccess");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sM */
    public static void m63791sM() {
        C14994c.m68254i("LivePlayerReconnectManager", "fetchDataSource error");
    }
}
