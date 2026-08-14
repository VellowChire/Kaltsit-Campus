package com.anythink.core.common.p186s;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p186s.C5124c;
import com.anythink.core.common.p186s.p189b.C5119b;
import com.anythink.core.common.p186s.p189b.C5121d;
import com.anythink.core.common.p186s.p189b.C5122e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.s.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5117b {

    /* JADX INFO: renamed from: a */
    public static final int f17167a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f17168b = 1;

    /* JADX INFO: renamed from: c */
    private static volatile C5117b f17169c;

    /* JADX INFO: renamed from: d */
    private final Map<String, InterfaceC5100a> f17170d = new ConcurrentHashMap();

    private C5117b() {
    }

    /* JADX INFO: renamed from: a */
    public static C5117b m13825a() {
        if (f17169c == null) {
            synchronized (C5117b.class) {
                try {
                    if (f17169c == null) {
                        f17169c = new C5117b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17169c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC5100a m13832b(Context context, String str) {
        return m13829c(context, str);
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC5100a m13829c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return new C5119b();
        }
        if (context instanceof Activity) {
            context = context.getApplicationContext();
        }
        InterfaceC5100a interfaceC5100a = this.f17170d.get(str);
        if (interfaceC5100a != null) {
            return interfaceC5100a;
        }
        InterfaceC5100a interfaceC5100aM13830d = m13830d(context, str);
        this.f17170d.put(str, interfaceC5100aM13830d);
        return interfaceC5100aM13830d;
    }

    /* JADX INFO: renamed from: d */
    private static InterfaceC5100a m13830d(Context context, String str) {
        return C5121d.m13841c(new C5124c.a().m13860a(context).m13861a(str).m13863b(1).m13859a(1).m13862a());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m13827a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.endsWith(C4570t.a.f11842n) || str.endsWith(C4570t.a.f11841m);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m13828b(String str) {
        return !m13827a(str);
    }

    /* JADX INFO: renamed from: a */
    private void m13826a(Context context) {
        String[] strArr = {C4570t.b.f11855a, C4570t.b.f11857c, C4570t.b.f11858d, C4570t.b.f11860f, C4570t.b.f11862h, C4570t.b.f11863i, C4570t.b.f11864j, C4570t.b.f11865k, C4570t.b.f11866l, C4570t.b.f11867m, C4570t.b.f11868n, C4570t.b.f11869o, C4570t.b.f11870p, "anythink_app_pl_cl_retry", C4570t.b.f11859e};
        for (int i = 0; i < 15; i++) {
            InterfaceC5100a interfaceC5100aM13829c = m13829c(context, strArr[i]);
            if (interfaceC5100aM13829c instanceof C5122e) {
                ((C5122e) interfaceC5100aM13829c).m13849c();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5100a m13831a(Context context, String str) {
        return m13829c(context, str);
    }
}
