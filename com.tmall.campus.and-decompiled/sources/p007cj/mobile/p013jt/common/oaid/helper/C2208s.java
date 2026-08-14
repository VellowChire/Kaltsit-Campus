package p007cj.mobile.p013jt.common.oaid.helper;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.helper.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2208s {

    /* JADX INFO: renamed from: a */
    public final Context f3119a;

    /* JADX INFO: renamed from: b */
    public final Class f3120b;

    /* JADX INFO: renamed from: c */
    public final Object f3121c;

    /* JADX INFO: renamed from: d */
    public final Method f3122d;

    public C2208s(Context context) {
        this.f3119a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f3120b = cls;
            this.f3121c = cls.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            this.f3122d = this.f3120b.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m1393a() {
        Context context = this.f3119a;
        Method method = this.f3122d;
        Object obj = this.f3121c;
        if (obj != null && method != null) {
            try {
                return (String) method.invoke(obj, context);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
