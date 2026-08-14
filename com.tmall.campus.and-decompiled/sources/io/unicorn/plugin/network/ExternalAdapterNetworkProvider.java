package io.unicorn.plugin.network;

import androidx.annotation.Keep;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public interface ExternalAdapterNetworkProvider {

    @Keep
    public static class Request {
        public static final int DEFAULT_TIMEOUT_MS = 3000;
        public String body;
        public String method;
        public Map<String, String> params;
        public int timeout = 3000;
        public String url;
    }

    @Keep
    public interface RequestListener {
        void onRequestFinish(int i, byte[] bArr);
    }

    @Keep
    void sendRequest(Request request, RequestListener requestListener);
}
