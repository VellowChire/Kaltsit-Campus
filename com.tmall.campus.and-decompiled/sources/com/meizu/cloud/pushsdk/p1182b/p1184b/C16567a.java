package com.meizu.cloud.pushsdk.p1182b.p1184b;

import java.util.HashMap;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16567a {

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, Class<?>> f61555a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public Class<?> f61556b;

    /* JADX INFO: renamed from: c */
    public String f61557c;

    /* JADX INFO: renamed from: d */
    public Object f61558d;

    public C16567a(Object obj) {
        this.f61558d = obj;
    }

    public C16567a(String str) {
        this.f61557c = str;
    }

    /* JADX INFO: renamed from: a */
    public static C16567a m72409a(Object obj) {
        return new C16567a(obj);
    }

    /* JADX INFO: renamed from: a */
    public static C16567a m72410a(String str) {
        return new C16567a(str);
    }

    /* JADX INFO: renamed from: a */
    public C16568b m72411a(Class<?>... clsArr) {
        return new C16568b(this, clsArr);
    }

    /* JADX INFO: renamed from: a */
    public C16569c m72412a(String str, Class<?>... clsArr) {
        return new C16569c(this, str, clsArr);
    }

    /* JADX INFO: renamed from: a */
    public Class<?> m72413a() throws ClassNotFoundException {
        Class<?> cls = this.f61556b;
        if (cls != null) {
            return cls;
        }
        Object obj = this.f61558d;
        if (obj != null) {
            return obj.getClass();
        }
        HashMap<String, Class<?>> map = f61555a;
        Class<?> cls2 = map.get(this.f61557c);
        if (cls2 == null) {
            cls2 = Class.forName(this.f61557c);
            map.put(this.f61557c, cls2);
        }
        return cls2;
    }
}
