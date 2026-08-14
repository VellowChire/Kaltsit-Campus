package com.alipay.sdk.p048m.p057e;

import com.alipay.sdk.p048m.p059f.C3688a;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.alipay.C25678a;
import org.json.alipay.C25679b;

/* JADX INFO: renamed from: com.alipay.sdk.m.e.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C3679e {

    /* JADX INFO: renamed from: a */
    public static List<InterfaceC3683i> f4970a;

    static {
        ArrayList arrayList = new ArrayList();
        f4970a = arrayList;
        arrayList.add(new C3686l());
        f4970a.add(new C3678d());
        f4970a.add(new C3677c());
        f4970a.add(new C3682h());
        f4970a.add(new C3685k());
        f4970a.add(new C3676b());
        f4970a.add(new C3675a());
        f4970a.add(new C3681g());
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m2507a(Object obj, Type type) {
        T t;
        for (InterfaceC3683i interfaceC3683i : f4970a) {
            if (interfaceC3683i.mo2505a(C3688a.m2512a(type)) && (t = (T) interfaceC3683i.mo2504a(obj, type)) != null) {
                return t;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m2508a(String str, Type type) {
        Object c25679b;
        if (str == null || str.length() == 0) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("[") && strTrim.endsWith("]")) {
            c25679b = new C25678a(strTrim);
        } else {
            if (!strTrim.startsWith("{") || !strTrim.endsWith(C3781i.f5608d)) {
                return m2507a((Object) strTrim, type);
            }
            c25679b = new C25679b(strTrim);
        }
        return m2507a(c25679b, type);
    }
}
