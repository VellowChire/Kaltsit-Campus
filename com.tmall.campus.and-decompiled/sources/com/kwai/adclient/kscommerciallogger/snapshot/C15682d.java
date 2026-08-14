package com.kwai.adclient.kscommerciallogger.snapshot;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.snapshot.d */
/* JADX INFO: loaded from: classes5.dex */
public class C15682d {
    private final String bvj;
    private final LinkedHashMap<String, String> bvk = new LinkedHashMap<>();
    private final long time = System.nanoTime();

    public C15682d(String str) {
        this.bvj = str;
    }

    /* JADX INFO: renamed from: Yr */
    public synchronized JSONObject mo71639Yr() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : this.bvk.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("time", this.time);
                jSONObject.put("span_name", this.bvj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }
}
