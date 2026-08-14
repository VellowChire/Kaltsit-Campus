package mtopsdk.network.impl;

import android.content.Context;
import mtopsdk.network.Call;
import mtopsdk.network.domain.Request;

/* JADX INFO: loaded from: classes8.dex */
public class ANetworkCallFactory implements Call.Factory {
    private Context mContext;

    public ANetworkCallFactory(Context context) {
        this.mContext = context;
    }

    @Override // mtopsdk.network.Call.Factory
    public Call newCall(Request request) {
        if (request.streamMode) {
            return new ANetworkStreamCallImpl(request, this.mContext);
        }
        return new ANetworkCallImpl(request, this.mContext);
    }
}
