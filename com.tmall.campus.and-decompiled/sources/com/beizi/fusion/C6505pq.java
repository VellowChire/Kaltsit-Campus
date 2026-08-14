package com.beizi.fusion;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.beizi.fusion.pq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6505pq {

    /* JADX INFO: renamed from: a */
    private Context f25795a;

    /* JADX INFO: renamed from: b */
    private Class f25796b;

    /* JADX INFO: renamed from: c */
    private Object f25797c;

    /* JADX INFO: renamed from: d */
    private Method f25798d;

    public C6505pq(Context context) {
        this.f25795a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f25796b = cls;
            this.f25797c = cls.newInstance();
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
        try {
            this.f25798d = this.f25796b.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            AbstractC6556rm.m24193a(e2);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m23812a(Context context, Method method) {
        Object obj = this.f25797c;
        if (obj == null || method == null) {
            return null;
        }
        try {
            return (String) method.invoke(obj, context);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m23813a() {
        return m23812a(this.f25795a, this.f25798d);
    }
}
