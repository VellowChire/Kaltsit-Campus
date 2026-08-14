package com.beizi.fusion;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.beizi.fusion.oq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6477oq {

    /* JADX INFO: renamed from: a */
    private Context f25609a;

    /* JADX INFO: renamed from: b */
    private Class f25610b;

    /* JADX INFO: renamed from: c */
    private Object f25611c;

    /* JADX INFO: renamed from: d */
    private Method f25612d;

    public C6477oq(Context context) {
        this.f25609a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f25610b = cls;
            this.f25611c = cls.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.f25612d = this.f25610b.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private String m23548a(Context context, Method method) {
        Object obj = this.f25611c;
        if (obj == null || method == null) {
            return null;
        }
        try {
            return (String) method.invoke(obj, context);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m23549a() {
        return m23548a(this.f25609a, this.f25612d);
    }
}
