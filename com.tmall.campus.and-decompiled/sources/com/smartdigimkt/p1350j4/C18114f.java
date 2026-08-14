package com.smartdigimkt.p1350j4;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.j4.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18114f implements InterfaceC18117i {

    /* JADX INFO: renamed from: a */
    public final Context f67147a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f67148b;

    /* JADX INFO: renamed from: c */
    public final C18109a f67149c;

    public C18114f(Context context) {
        context = context instanceof Activity ? context.getApplicationContext() : context;
        this.f67147a = context;
        this.f67148b = new ConcurrentHashMap();
        this.f67149c = new C18109a(context);
    }

    @Override // com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final C18086d mo77198a(C18085c c18085c) {
        InterfaceC18117i interfaceC18117iM77204a;
        if (this.f67147a == null || c18085c == null) {
            return null;
        }
        try {
            C18109a c18109a = this.f67149c;
            C18086d c18086dMo77198a = c18109a != null ? c18109a.mo77198a(c18085c) : null;
            return ((c18086dMo77198a == null || !c18086dMo77198a.f67099d) && (interfaceC18117iM77204a = m77204a(this.f67147a, c18085c)) != null) ? interfaceC18117iM77204a.mo77198a(c18085c) : c18086dMo77198a;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    @Override // com.smartdigimkt.p1350j4.InterfaceC18117i
    /* JADX INFO: renamed from: a */
    public final void mo77199a(C18085c c18085c, C18086d c18086d) {
        if (this.f67147a == null || c18085c == null) {
            return;
        }
        try {
            C18109a c18109a = this.f67149c;
            if (c18109a != null) {
                c18109a.mo77199a(c18085c, c18086d);
            }
            InterfaceC18117i interfaceC18117iM77204a = m77204a(this.f67147a, c18085c);
            if (interfaceC18117iM77204a != null) {
                interfaceC18117iM77204a.mo77199a(c18085c, c18086d);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC18117i m77204a(Context context, C18085c c18085c) {
        ConcurrentHashMap concurrentHashMap;
        InterfaceC18117i c18110b = null;
        if (c18085c == null || (concurrentHashMap = this.f67148b) == null) {
            return null;
        }
        String str = c18085c.f67094a;
        InterfaceC18117i interfaceC18117i = (InterfaceC18117i) concurrentHashMap.get(str);
        if (interfaceC18117i != null) {
            return interfaceC18117i;
        }
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    str.getClass();
                    switch (str) {
                        case "app_strategy":
                            c18110b = new C18110b(context);
                            break;
                        case "eu_traffic":
                            c18110b = new C18113e(context);
                            break;
                        case "get_area":
                            c18110b = new C18111c(context);
                            break;
                    }
                    if (c18110b != null) {
                        this.f67148b.put(str, c18110b);
                    }
                }
            } finally {
            }
        }
        return c18110b;
    }
}
