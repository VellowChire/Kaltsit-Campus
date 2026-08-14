package mtopsdk.ssrcore.network.impl;

import android.content.Context;
import mtopsdk.network.Call;
import mtopsdk.network.domain.Request;

/* JADX INFO: loaded from: classes8.dex */
public class SsrNetworkCallFactory implements Call.Factory {
    private Context mContext;

    public SsrNetworkCallFactory(Context context) {
        this.mContext = context;
    }

    @Override // mtopsdk.network.Call.Factory
    public Call newCall(Request request) {
        return new SsrNetworkCallImpl(request, this.mContext);
    }
}
