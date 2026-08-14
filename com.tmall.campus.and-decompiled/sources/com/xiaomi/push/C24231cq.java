package com.xiaomi.push;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.cq */
/* JADX INFO: loaded from: classes8.dex */
public class C24231cq {

    /* JADX INFO: renamed from: a */
    public String f76245a;

    /* JADX INFO: renamed from: a */
    public final ArrayList<C24230cp> f76246a = new ArrayList<>();

    public C24231cq() {
    }

    public C24231cq(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f76245a = str;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C24230cp m84333a() {
        for (int size = this.f76246a.size() - 1; size >= 0; size--) {
            C24230cp c24230cp = this.f76246a.get(size);
            if (c24230cp.m84325a()) {
                C24234ct.m84345a().m84357a(c24230cp.m84311a());
                return c24230cp;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C24231cq m84334a(JSONObject jSONObject) {
        this.f76245a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f76246a.add(new C24230cp(this.f76245a).m84310a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m84335a() {
        return this.f76245a;
    }

    /* JADX INFO: renamed from: a */
    public ArrayList<C24230cp> m84336a() {
        return this.f76246a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized JSONObject m84337a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put("host", this.f76245a);
            JSONArray jSONArray = new JSONArray();
            Iterator<C24230cp> it = this.f76246a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m84315a());
            }
            jSONObject.put("fbs", jSONArray);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84338a(C24230cp c24230cp) {
        int i = 0;
        while (true) {
            try {
                if (i >= this.f76246a.size()) {
                    break;
                }
                if (this.f76246a.get(i).m84326a(c24230cp)) {
                    this.f76246a.set(i, c24230cp);
                    break;
                }
                i++;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i >= this.f76246a.size()) {
            this.f76246a.add(c24230cp);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84339a(boolean z) {
        ArrayList<C24230cp> arrayList;
        try {
            for (int size = this.f76246a.size() - 1; size >= 0; size--) {
                C24230cp c24230cp = this.f76246a.get(size);
                if (z) {
                    if (c24230cp.m84332c()) {
                        arrayList = this.f76246a;
                        arrayList.remove(size);
                    }
                } else if (!c24230cp.mo84330b()) {
                    arrayList = this.f76246a;
                    arrayList.remove(size);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f76245a);
        sb.append("\n");
        Iterator<C24230cp> it = this.f76246a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }
}
