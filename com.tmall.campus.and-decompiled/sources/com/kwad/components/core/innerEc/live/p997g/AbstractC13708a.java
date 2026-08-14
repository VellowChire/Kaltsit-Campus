package com.kwad.components.core.innerEc.live.p997g;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.g.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13708a<T> implements SCMessageListener {
    private final String TAG = "BaseSCMessageListener";

    /* JADX INFO: renamed from: e */
    public abstract T mo63746e(byte[] bArr);

    /* JADX INFO: renamed from: g */
    public abstract void mo63565g(@NonNull T t);

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public boolean isSticky() {
        return false;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.longconnection.listener.SCMessageListener
    public void onMessageReceived(byte[] bArr) {
        try {
            C14994c.m68247d("BaseSCMessageListener", "onMessageReceived" + getPayloadType());
            T tMo63746e = mo63746e(bArr);
            if (tMo63746e != null) {
                mo63565g(tMo63746e);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
