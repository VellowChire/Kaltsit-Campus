package com.anythink.core.common.p191u.p192a.p194b.p195a.p196a;

import com.anythink.core.common.p202v.C5200n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b.a.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5141c extends C5140b {

    /* JADX INFO: renamed from: k */
    private int f17306k;

    public C5141c() {
        this.f17304f = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(this.f17304f);
        this.f17299a = C5200n.m14597a(sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m13978a() {
        try {
            return new JSONObject(this.f17303e);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m13980b() {
        return this.f17306k;
    }

    /* JADX INFO: renamed from: a */
    public final void m13979a(int i) {
        this.f17306k = i;
    }
}
