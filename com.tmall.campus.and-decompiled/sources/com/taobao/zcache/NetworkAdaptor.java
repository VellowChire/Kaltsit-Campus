package com.taobao.zcache;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class NetworkAdaptor {
    public Error error;

    public void close() {
    }

    public abstract String getHeaderField(String str);

    public abstract InputStream getInputStream();

    public abstract Map<String, List<String>> getOriginHeaderFields();

    public abstract int getStatusCode();

    public Map<String, String> getHeaderFields() {
        List<String> value;
        Map<String, List<String>> originHeaderFields = getOriginHeaderFields();
        if (originHeaderFields == null) {
            return null;
        }
        HashMap map = new HashMap(originHeaderFields.size());
        for (Map.Entry<String, List<String>> entry : originHeaderFields.entrySet()) {
            String key = entry.getKey();
            if (key != null && (value = entry.getValue()) != null && value.size() != 0) {
                map.put(key, value.get(0));
            }
        }
        return map;
    }

    public void setExceptionError(int i, Throwable th) {
        if (th != null) {
            this.error = new Error(i, th.toString());
        }
    }
}
