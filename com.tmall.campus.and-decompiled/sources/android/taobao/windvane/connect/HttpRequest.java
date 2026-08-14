package android.taobao.windvane.connect;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HttpRequest {
    public byte[] postData;
    public Uri uri;
    public String method = "GET";
    public Map<String, String> headers = null;
    public boolean isRedirect = true;
    public int retryTime = 1;
    public int connectTimeout = 5000;
    public int readTimeout = 5000;
    public String httpsVerifyError = "NONE";

    public HttpRequest(String str) {
        if (str == null) {
            throw new NullPointerException("HttpRequest init error, url is null.");
        }
        this.uri = Uri.parse(str);
    }

    public Uri getUri() {
        return this.uri;
    }

    public void setUri(Uri uri) {
        if (uri != null) {
            this.uri = uri;
        }
    }

    public byte[] getPostData() {
        return this.postData;
    }

    public String getMethod() {
        return this.method;
    }

    public Map<String, String> getHeaders() {
        return this.headers;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public boolean isRedirect() {
        return this.isRedirect;
    }

    public int getRetryTime() {
        return this.retryTime;
    }
}
