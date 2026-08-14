package com.taobao.mtop;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SsrRequest {
    public final Map<String, String> extProperties;
    public final Map<String, String> headers;
    public final String method;
    public String seqNo;
    public final int timeout;
    public final String url;

    public SsrRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers;
        this.extProperties = builder.extProperties;
        this.timeout = builder.timeout;
    }

    public String toString() {
        return "SsrRequest{url='" + this.url + DinamicTokenizer.TokenSQ + ", method='" + this.method + DinamicTokenizer.TokenSQ + ", headers=" + this.headers + ", extProperties=" + this.extProperties + ", timeoutMills=" + this.timeout + ", seqNo='" + this.seqNo + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    public static class Builder {
        public String url;
        public String method = "GET";
        public Map<String, String> headers = new HashMap();
        public Map<String, String> extProperties = new HashMap();
        public int timeout = 60000;

        public Builder url(String str) {
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.url = str;
            return this;
        }

        public Builder headers(Map<String, String> map) {
            this.headers.clear();
            if (map != null) {
                this.headers.putAll(map);
            }
            return this;
        }

        public Builder method(String str) {
            this.method = str;
            return this;
        }

        public SsrRequest build() {
            if (this.url == null) {
                throw new IllegalStateException("url == null");
            }
            return new SsrRequest(this);
        }
    }
}
