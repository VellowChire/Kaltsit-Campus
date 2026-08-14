package com.huawei.hms.framework.network.grs.p851c;

import android.content.Context;
import android.net.Uri;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12579b {

    /* JADX INFO: renamed from: a */
    protected C12587f f53160a;

    /* JADX INFO: renamed from: b */
    private String f53161b;

    /* JADX INFO: renamed from: c */
    private InterfaceC12577a f53162c;

    /* JADX INFO: renamed from: d */
    private int f53163d;

    /* JADX INFO: renamed from: e */
    private Context f53164e;

    /* JADX INFO: renamed from: f */
    private String f53165f;

    /* JADX INFO: renamed from: g */
    private GrsBaseInfo f53166g;

    /* JADX INFO: renamed from: h */
    private C12568c f53167h;

    /* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.b$a */
    public enum a {
        GRSPOST,
        GRSGET,
        GRSDEFAULT
    }

    public C12579b(String str, int i, InterfaceC12577a interfaceC12577a, Context context, String str2, GrsBaseInfo grsBaseInfo, C12568c c12568c) {
        this.f53161b = str;
        this.f53162c = interfaceC12577a;
        this.f53163d = i;
        this.f53164e = context;
        this.f53165f = str2;
        this.f53166g = grsBaseInfo;
        this.f53167h = c12568c;
    }

    /* JADX INFO: renamed from: a */
    private String m56532a(String str) {
        return Uri.parse(str).getPath();
    }

    /* JADX INFO: renamed from: h */
    private a m56533h() {
        if (this.f53161b.isEmpty()) {
            return a.GRSDEFAULT;
        }
        String strM56532a = m56532a(this.f53161b);
        return strM56532a.contains("1.0") ? a.GRSGET : strM56532a.contains("2.0") ? a.GRSPOST : a.GRSDEFAULT;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC12577a m56534a() {
        return this.f53162c;
    }

    /* JADX INFO: renamed from: b */
    public Context m56535b() {
        return this.f53164e;
    }

    /* JADX INFO: renamed from: c */
    public String m56536c() {
        return this.f53161b;
    }

    /* JADX INFO: renamed from: d */
    public int m56537d() {
        return this.f53163d;
    }

    /* JADX INFO: renamed from: e */
    public String m56538e() {
        return this.f53165f;
    }

    /* JADX INFO: renamed from: f */
    public C12568c m56539f() {
        return this.f53167h;
    }

    /* JADX INFO: renamed from: g */
    public Callable<C12587f> m56540g() {
        if (a.GRSDEFAULT.equals(m56533h())) {
            return null;
        }
        return a.GRSGET.equals(m56533h()) ? new CallableC12590i(this.f53161b, this.f53163d, this.f53162c, this.f53164e, this.f53165f, this.f53166g) : new CallableC12591j(this.f53161b, this.f53163d, this.f53162c, this.f53164e, this.f53165f, this.f53166g, this.f53167h);
    }
}
