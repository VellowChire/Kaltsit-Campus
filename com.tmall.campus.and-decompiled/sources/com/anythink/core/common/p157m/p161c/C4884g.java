package com.anythink.core.common.p157m.p161c;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4874f;
import com.anythink.core.common.p157m.p160b.C4875g;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.m.c.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4884g implements InterfaceC4886i {

    /* JADX INFO: renamed from: a */
    private static final String f15020a = "HttpLoaderInterceptor";

    /* JADX INFO: renamed from: b */
    private final Context f15021b;

    /* JADX INFO: renamed from: c */
    private final Map<String, InterfaceC4886i> f15022c;

    /* JADX INFO: renamed from: d */
    private final C4878a f15023d;

    public C4884g(Context context) {
        context = context instanceof Activity ? context.getApplicationContext() : context;
        this.f15021b = context;
        this.f15022c = new ConcurrentHashMap();
        this.f15023d = new C4878a(context);
    }

    @Override // com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public final C4874f mo11705a(C4872d c4872d) {
        InterfaceC4886i interfaceC4886iM11716a;
        if (this.f15021b == null || c4872d == null) {
            return null;
        }
        try {
            C4878a c4878a = this.f15023d;
            C4874f c4874fMo11705a = c4878a != null ? c4878a.mo11705a(c4872d) : null;
            return ((c4874fMo11705a == null || !c4874fMo11705a.m11698e()) && (interfaceC4886iM11716a = m11716a(this.f15021b, c4872d)) != null) ? interfaceC4886iM11716a.mo11705a(c4872d) : c4874fMo11705a;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public final void mo11706a(C4874f c4874f, C4872d c4872d) {
        if (this.f15021b == null || c4874f == null || c4872d == null) {
            return;
        }
        try {
            C4878a c4878a = this.f15023d;
            if (c4878a != null) {
                c4878a.mo11706a(c4874f, c4872d);
            }
            InterfaceC4886i interfaceC4886iM11716a = m11716a(this.f15021b, c4872d);
            if (interfaceC4886iM11716a != null) {
                interfaceC4886iM11716a.mo11706a(c4874f, c4872d);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private InterfaceC4886i m11716a(Context context, C4872d c4872d) {
        byte b;
        InterfaceC4886i c4879b = null;
        if (c4872d == null || this.f15022c == null) {
            return null;
        }
        String strM11687b = c4872d.m11687b();
        InterfaceC4886i interfaceC4886i = this.f15022c.get(strM11687b);
        if (interfaceC4886i != null) {
            return interfaceC4886i;
        }
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(strM11687b)) {
                    switch (strM11687b.hashCode()) {
                        case 261237151:
                            b = !strM11687b.equals(C4875g.f14991f) ? (byte) -1 : (byte) 3;
                            break;
                        case 1051663406:
                            if (strM11687b.equals(C4875g.f14998m)) {
                                b = 4;
                                break;
                            }
                            break;
                        case 1584672721:
                            if (strM11687b.equals(C4875g.f14987b)) {
                                b = 0;
                                break;
                            }
                            break;
                        case 1899111790:
                            if (strM11687b.equals(C4875g.f14988c)) {
                                b = 1;
                                break;
                            }
                            break;
                        case 1976115158:
                            if (strM11687b.equals(C4875g.f14989d)) {
                                b = 2;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b == 0) {
                        c4879b = new C4879b(context);
                    } else if (b == 1) {
                        c4879b = new C4883f(context);
                    } else if (b == 2) {
                        c4879b = new C4880c(context);
                    } else if (b == 3) {
                        c4879b = new C4882e(context);
                    } else if (b == 4) {
                        c4879b = new C4887j(context);
                    }
                    if (c4879b != null) {
                        this.f15022c.put(strM11687b, c4879b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4879b;
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC4886i m11717a(Context context, String str) {
        InterfaceC4886i c4882e = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "get_cdn_domain":
                c4882e = new C4882e(context);
                break;
            case "user_dau_strategy":
                c4882e = new C4887j(context);
                break;
            case "app_strategy":
                c4882e = new C4879b(context);
                break;
            case "eu_traffic":
                c4882e = new C4883f(context);
                break;
            case "get_area":
                c4882e = new C4880c(context);
                break;
        }
        if (c4882e != null) {
            this.f15022c.put(str, c4882e);
        }
        return c4882e;
    }
}
