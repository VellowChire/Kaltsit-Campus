package com.kwai.adclient.kscommerciallogger.snapshot;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.snapshot.c */
/* JADX INFO: loaded from: classes5.dex */
public class C15681c {
    private final String bvd;
    private final LinkedList<C15682d> bve;
    private int bvf;
    private final int bvg;
    private long bvh;

    public C15681c(String str) {
        this(str, 10);
    }

    public C15681c(String str, int i) {
        this.bvd = str == null ? "" : str;
        this.bve = new LinkedList<>();
        this.bvg = Math.min(i, 30);
        this.bvh = System.currentTimeMillis();
    }

    public final String getName() {
        return this.bvd;
    }

    /* JADX INFO: renamed from: iN */
    public synchronized JSONObject mo71638iN(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<C15682d> it = this.bve.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().mo71639Yr());
                }
                jSONObject.put("session_id", str);
                jSONObject.put("segment_name", this.bvd);
                jSONObject.put("spans", jSONArray);
                this.bvh = System.currentTimeMillis();
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: iM */
    public synchronized C15682d mo71637iM(String str) {
        C15682d c15682d;
        try {
            if (this.bve.size() >= this.bvg) {
                this.bve.removeFirst();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("_");
            int i = this.bvf;
            this.bvf = i + 1;
            sb.append(i);
            c15682d = new C15682d(sb.toString());
            this.bve.addLast(c15682d);
            this.bvh = System.currentTimeMillis();
        } catch (Throwable th) {
            throw th;
        }
        return c15682d;
    }

    /* JADX INFO: renamed from: Ys */
    public final synchronized long m71640Ys() {
        return this.bvh;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.bvd.equals(((C15681c) obj).bvd);
    }

    public int hashCode() {
        return Objects.hash(this.bvd);
    }
}
