package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkResponse {
    public Map<String, String> headers;
    public JSONObject otherInfo;
    public String url;
    public int status = 200;
    public boolean fromDiskCache = false;
    public long timestamp = 0;
    public long wallTime = 0;
    public boolean hasExtraInfo = false;

    public NetworkResponse(@NonNull String str) {
        this.url = str;
    }

    public NetworkResponse putHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        this.headers.put(str, str2);
        return this;
    }
}
