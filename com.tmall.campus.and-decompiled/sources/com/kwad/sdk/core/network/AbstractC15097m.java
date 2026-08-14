package com.kwad.sdk.core.network;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.core.network.InterfaceC15098n;
import com.kwad.sdk.core.network.NormalResultData;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.m */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15097m<R extends InterfaceC15098n, T extends NormalResultData> extends AbstractC15071a<R> {
    private static final String TAG = "NormalNetworking";

    @Nullable
    private InterfaceC15087g<R, T> mListener = null;

    public abstract T createResponseData();

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    public void fetchImpl() {
        C15081c c15081c;
        R rCreateRequest = createRequest();
        try {
            String url = rCreateRequest.getUrl();
            if (rCreateRequest.getMethod().equals("POST")) {
                c15081c = C15349h.m69943EG().doPost(url, rCreateRequest.getHeader(), rCreateRequest.getBody());
            } else {
                c15081c = C15349h.m69943EG().doGet(url, rCreateRequest.getHeader());
            }
            if (c15081c == null || c15081c.code != 200) {
                C14994c.m68247d(TAG, "normal request failed");
            } else {
                C14994c.m68247d(TAG, "normal request success:" + c15081c.code);
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            c15081c = 0 == 0 ? new C15081c() : null;
            c15081c.code = -1;
            c15081c.aSX = e;
        }
        onResponse((InterfaceC15098n) rCreateRequest, c15081c);
    }

    public void request(@NonNull InterfaceC15087g<R, T> interfaceC15087g) {
        try {
            onRequest(interfaceC15087g);
            fetch();
        } catch (Throwable th) {
            interfaceC15087g.onError(null, C15085e.aTj.errorCode, C15599by.m71284y(th));
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void onRequest(@NonNull InterfaceC15087g<R, T> interfaceC15087g) {
        this.mListener = interfaceC15087g;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    public void cancel() {
        super.cancel();
        this.mListener = null;
    }

    public void parseResponse(T t, C15081c c15081c) {
        t.parseResponse(c15081c);
    }

    @Override // com.kwad.sdk.core.network.AbstractC15071a
    public void onResponse(R r, C15081c c15081c) {
        if (this.mListener == null) {
            return;
        }
        if (c15081c.m68624Mf()) {
            NormalResultData normalResultDataCreateResponseData = createResponseData();
            parseResponse(normalResultDataCreateResponseData, c15081c);
            this.mListener.onSuccess(r, normalResultDataCreateResponseData);
        } else {
            InterfaceC15087g<R, T> interfaceC15087g = this.mListener;
            int i = c15081c.code;
            Exception exc = c15081c.aSX;
            interfaceC15087g.onError(r, i, exc != null ? exc.getMessage() : "");
        }
    }
}
