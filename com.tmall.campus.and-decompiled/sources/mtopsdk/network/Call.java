package mtopsdk.network;

import mtopsdk.network.domain.Request;
import mtopsdk.network.domain.Response;

/* JADX INFO: loaded from: classes8.dex */
public interface Call {

    public interface Factory {
        Call newCall(Request request);
    }

    void cancel();

    void enqueue(NetworkCallback networkCallback);

    Response execute() throws Exception;

    Request request();
}
