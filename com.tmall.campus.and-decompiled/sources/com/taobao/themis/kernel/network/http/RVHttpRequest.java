package com.taobao.themis.kernel.network.http;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class RVHttpRequest {
    public Map<String, String> extParams;
    public Map<String, String> headers;
    public String method;
    public byte[] requestData;
    public String url;

    public static Builder newBuilder() {
        return new Builder();
    }

    public RVHttpRequest() {
        this.extParams = new HashMap();
    }

    public static class Builder {
        public RVHttpRequest httpRequest = new RVHttpRequest();

        public Builder url(String str) {
            this.httpRequest.url = str;
            return this;
        }

        public Builder method(String str) {
            this.httpRequest.method = str;
            return this;
        }

        public Builder headers(@NonNull Map<String, String> map) {
            this.httpRequest.headers = map;
            return this;
        }

        public Builder requestData(byte[] bArr) {
            this.httpRequest.requestData = bArr;
            return this;
        }

        public RVHttpRequest build() {
            return this.httpRequest;
        }
    }
}
