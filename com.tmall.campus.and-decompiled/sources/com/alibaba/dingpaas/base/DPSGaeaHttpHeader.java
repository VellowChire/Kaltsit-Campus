package com.alibaba.dingpaas.base;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class DPSGaeaHttpHeader {
    public HashMap<String, String> headers;

    public DPSGaeaHttpHeader(HashMap<String, String> map) {
        this.headers = map;
    }

    public DPSGaeaHttpHeader() {
    }

    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public String toString() {
        return "DPSGaeaHttpHeader{headers=" + this.headers + C3781i.f5608d;
    }
}
