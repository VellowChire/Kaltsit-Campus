package com.xiaomi.push;

import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.Iterator;
import java.util.LinkedList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.cy */
/* JADX INFO: loaded from: classes8.dex */
public class C24239cy implements Comparable<C24239cy> {

    /* JADX INFO: renamed from: a */
    public int f76269a;

    /* JADX INFO: renamed from: a */
    public long f76270a;

    /* JADX INFO: renamed from: a */
    public String f76271a;

    /* JADX INFO: renamed from: a */
    public final LinkedList<C24229co> f76272a;

    public C24239cy() {
        this(null, 0);
    }

    public C24239cy(String str) {
        this(str, 0);
    }

    public C24239cy(String str, int i) {
        this.f76272a = new LinkedList<>();
        this.f76270a = 0L;
        this.f76271a = str;
        this.f76269a = i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C24239cy c24239cy) {
        if (c24239cy == null) {
            return 1;
        }
        return c24239cy.f76269a - this.f76269a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C24239cy m84386a(JSONObject jSONObject) {
        this.f76270a = jSONObject.getLong(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP);
        this.f76269a = jSONObject.getInt("wt");
        this.f76271a = jSONObject.getString("host");
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f76272a.add(new C24229co().m84308a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public synchronized JSONObject m84387a() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            jSONObject.put(PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, this.f76270a);
            jSONObject.put("wt", this.f76269a);
            jSONObject.put("host", this.f76271a);
            JSONArray jSONArray = new JSONArray();
            Iterator<C24229co> it = this.f76272a.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m84309a());
            }
            jSONObject.put("ah", jSONArray);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m84388a(C24229co c24229co) {
        if (c24229co != null) {
            try {
                this.f76272a.add(c24229co);
                int iM84307a = c24229co.m84307a();
                if (iM84307a > 0) {
                    this.f76269a += c24229co.m84307a();
                } else {
                    int i = 0;
                    for (int size = this.f76272a.size() - 1; size >= 0 && this.f76272a.get(size).m84307a() < 0; size--) {
                        i++;
                    }
                    this.f76269a += iM84307a * i;
                }
                if (this.f76272a.size() > 30) {
                    this.f76269a -= this.f76272a.remove().m84307a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.f76271a + SymbolExpUtil.SYMBOL_COLON + this.f76269a;
    }
}
