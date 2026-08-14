package com.taobao.mtop;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SsrResponse {
    public final int code;
    public final Map<String, String> extProperties;
    public final Map<String, List<String>> headers;
    public final String message;
    public final String retCode;

    public SsrResponse(Builder builder) {
        this.code = builder.code;
        this.retCode = builder.retCode;
        this.message = builder.message;
        this.headers = builder.headers;
        this.extProperties = builder.extProperties;
    }

    public String toString() {
        return "SsrResponse{code=" + this.code + ", retCode='" + this.retCode + DinamicTokenizer.TokenSQ + ", message='" + this.message + DinamicTokenizer.TokenSQ + ", headers=" + this.headers + ", extProperties=" + this.extProperties + DinamicTokenizer.TokenRBR;
    }

    public static class Builder {
        public int code = -1;
        public Map<String, String> extProperties;
        public Map<String, List<String>> headers;
        public String message;
        public String retCode;

        public Builder code(int i) {
            this.code = i;
            return this;
        }

        public Builder retCode(String str) {
            this.retCode = str;
            return this;
        }

        public Builder message(String str) {
            this.message = str;
            return this;
        }

        public Builder headers(Map<String, List<String>> map) {
            this.headers = map;
            return this;
        }

        public SsrResponse build() {
            return new SsrResponse(this);
        }
    }
}
