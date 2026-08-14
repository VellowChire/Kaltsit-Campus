package com.alipay.sdk.p048m.p057e;

import com.alipay.sdk.p048m.p059f.C3688a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.alipay.C25678a;
import org.json.alipay.C25679b;

/* JADX INFO: renamed from: com.alipay.sdk.m.e.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3680f {

    /* JADX INFO: renamed from: a */
    public static List<InterfaceC3684j> f4971a;

    static {
        ArrayList arrayList = new ArrayList();
        f4971a = arrayList;
        arrayList.add(new C3686l());
        f4971a.add(new C3678d());
        f4971a.add(new C3677c());
        f4971a.add(new C3682h());
        f4971a.add(new C3676b());
        f4971a.add(new C3675a());
        f4971a.add(new C3681g());
    }

    /* JADX INFO: renamed from: a */
    public static String m2509a(Object obj) {
        if (obj == null) {
            return null;
        }
        Object objM2510b = m2510b(obj);
        if (C3688a.m2513a(objM2510b.getClass())) {
            return C25679b.m86700c(objM2510b.toString());
        }
        if (Collection.class.isAssignableFrom(objM2510b.getClass())) {
            return new C25678a((Collection) objM2510b).toString();
        }
        if (Map.class.isAssignableFrom(objM2510b.getClass())) {
            return new C25679b((Map) objM2510b).toString();
        }
        throw new IllegalArgumentException("Unsupported Class : " + objM2510b.getClass());
    }

    /* JADX INFO: renamed from: b */
    public static Object m2510b(Object obj) {
        Object objMo2503a;
        if (obj == null) {
            return null;
        }
        for (InterfaceC3684j interfaceC3684j : f4971a) {
            if (interfaceC3684j.mo2505a(obj.getClass()) && (objMo2503a = interfaceC3684j.mo2503a(obj)) != null) {
                return objMo2503a;
            }
        }
        throw new IllegalArgumentException("Unsupported Class : " + obj.getClass());
    }
}
