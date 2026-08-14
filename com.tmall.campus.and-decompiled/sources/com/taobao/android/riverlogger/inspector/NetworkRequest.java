package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkRequest {
    public Map<String, String> headers;
    public JSONObject otherInfo;
    public byte[] postData;
    public String url;
    public String method = "GET";
    public long timestamp = 0;
    public long wallTime = 0;

    public NetworkRequest(@NonNull String str) {
        this.url = str;
    }

    public NetworkRequest putHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        this.headers.put(str, str2);
        return this;
    }
}
