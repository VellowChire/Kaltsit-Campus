package android.taobao.windvane.extra.p001uc.prefetch;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ResourceRequest {
    public final Map<String, String> extProperties;
    public final Map<String, String> headers;
    public boolean isSsrPreRender;
    public final String method;
    public String seqNo;
    public final int timeout;
    public final String url;
    public Comparator<String> urlComparator;

    public ResourceRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers;
        this.extProperties = builder.extProperties;
        this.timeout = builder.timeout;
        this.urlComparator = builder.urlComparator;
        this.isSsrPreRender = builder.isSsrPreRender;
    }

    public String toString() {
        return "SsrRequest{url='" + this.url + DinamicTokenizer.TokenSQ + ", method='" + this.method + DinamicTokenizer.TokenSQ + ", headers=" + this.headers + ", extProperties=" + this.extProperties + ", timeoutMills=" + this.timeout + ", seqNo='" + this.seqNo + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    public static class Builder {
        public boolean isSsrPreRender;
        public String url;
        public Comparator<String> urlComparator;
        public String method = "GET";
        public Map<String, String> headers = new HashMap();
        public int timeout = 60000;
        public Map<String, String> extProperties = new HashMap();

        public Builder setUrl(String str) {
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.url = str;
            return this;
        }

        public Builder setHeader(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.headers.put(str, str2);
            }
            return this;
        }

        public Builder setMethod(String str) {
            this.method = str;
            return this;
        }

        public ResourceRequest build() {
            if (this.url == null) {
                throw new IllegalStateException("url == null");
            }
            return new ResourceRequest(this);
        }
    }
}
