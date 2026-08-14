package mtopsdk.network;

import mtopsdk.network.domain.Response;

/* JADX INFO: loaded from: classes8.dex */
public interface NetworkCallback {
    void onCancel(Call call);

    void onFailure(Call call, Exception exc);

    void onResponse(Call call, Response response);
}
