package com.meizu.cloud.pushsdk.platform.p1214a;

import android.content.Context;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.p1195d.p1197b.p1198a.C16631b;
import com.meizu.cloud.pushsdk.platform.p1215b.C16727a;
import com.meizu.cloud.pushsdk.platform.p1215b.C16728b;
import com.meizu.cloud.pushsdk.platform.p1215b.C16730d;
import com.meizu.cloud.pushsdk.platform.p1215b.C16731e;
import com.meizu.cloud.pushsdk.platform.p1215b.C16732f;
import com.meizu.cloud.pushsdk.platform.p1215b.C16733g;
import java.io.File;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16725b {

    /* JADX INFO: renamed from: a */
    public static C16725b f62126a;

    /* JADX INFO: renamed from: b */
    public ScheduledExecutorService f62127b;

    /* JADX INFO: renamed from: c */
    public final Context f62128c;

    /* JADX INFO: renamed from: d */
    public final C16724a f62129d;

    /* JADX INFO: renamed from: e */
    public final C16728b f62130e;

    /* JADX INFO: renamed from: f */
    public final C16733g f62131f;

    /* JADX INFO: renamed from: g */
    public final C16732f f62132g;

    /* JADX INFO: renamed from: h */
    public final C16731e f62133h;

    /* JADX INFO: renamed from: i */
    public final C16730d f62134i;

    /* JADX INFO: renamed from: j */
    public final boolean f62135j;

    public C16725b(Context context, boolean z) {
        this(context, z, true);
    }

    public C16725b(Context context, boolean z, boolean z2) {
        Context applicationContext = context.getApplicationContext();
        this.f62128c = applicationContext;
        C16724a c16724a = new C16724a(applicationContext);
        this.f62129d = c16724a;
        if (z) {
            this.f62127b = (ScheduledExecutorService) C16631b.m72825a();
        }
        this.f62135j = z2;
        this.f62130e = new C16728b(applicationContext, c16724a, this.f62127b, z2);
        this.f62131f = new C16733g(applicationContext, c16724a, this.f62127b, z2);
        this.f62132g = new C16732f(applicationContext, c16724a, this.f62127b, z2);
        this.f62133h = new C16731e(applicationContext, c16724a, this.f62127b, z2);
        this.f62134i = new C16730d(applicationContext, c16724a, this.f62127b, z2);
    }

    /* JADX INFO: renamed from: a */
    public static C16725b m73227a(Context context) {
        if (f62126a == null) {
            synchronized (C16725b.class) {
                try {
                    if (f62126a == null) {
                        f62126a = new C16725b(context, true);
                    }
                } finally {
                }
            }
        }
        return f62126a;
    }

    /* JADX INFO: renamed from: a */
    public C16585c<String> m73228a(String str, String str2, String str3, File file) {
        return this.f62129d.m73217a(str, str2, str3, file);
    }

    /* JADX INFO: renamed from: a */
    public void m73229a(boolean z) {
        this.f62130e.m73268a(z);
        this.f62131f.m73268a(z);
        this.f62132g.m73268a(z);
        this.f62134i.m73268a(z);
        this.f62133h.m73268a(z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m73230a(String str) {
        C16727a c16727a = new C16727a(this.f62128c, this.f62127b, this.f62135j);
        c16727a.m73247a(0);
        c16727a.m73273d(str);
        return c16727a.m73277m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m73231a(String str, String str2) {
        C16727a c16727a = new C16727a(this.f62128c, this.f62127b, this.f62135j);
        c16727a.m73247a(2);
        c16727a.m73249a(str2);
        c16727a.m73273d(str);
        return c16727a.m73277m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m73232a(String str, String str2, String str3) {
        this.f62130e.m73270b(str);
        this.f62130e.m73272c(str2);
        this.f62130e.m73273d(str3);
        return this.f62130e.m73277m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m73233a(String str, String str2, String str3, String str4) {
        this.f62132g.m73270b(str);
        this.f62132g.m73272c(str2);
        this.f62132g.m73273d(str3);
        this.f62132g.m73302a(str4);
        this.f62132g.m73300a(2);
        return this.f62132g.m73277m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m73234a(String str, String str2, String str3, String str4, int i, boolean z) {
        this.f62132g.m73270b(str);
        this.f62132g.m73272c(str2);
        this.f62132g.m73273d(str3);
        this.f62132g.m73302a(str4);
        this.f62132g.m73300a(i);
        this.f62132g.m73304b(z);
        return this.f62132g.m73277m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m73235a(String str, String str2, String str3, String str4, String str5) {
        this.f62133h.m73270b(str);
        this.f62133h.m73272c(str2);
        this.f62133h.m73273d(str3);
        this.f62133h.m73294e(str4);
        this.f62133h.m73291a(0);
        this.f62133h.m73293a(str5);
        return this.f62133h.m73277m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m73236a(String str, String str2, String str3, String str4, boolean z) {
        this.f62132g.m73270b(str);
        this.f62132g.m73272c(str2);
        this.f62132g.m73273d(str3);
        this.f62132g.m73302a(str4);
        this.f62132g.m73300a(3);
        this.f62132g.m73304b(z);
        return this.f62132g.m73277m();
    }

    /* JADX INFO: renamed from: a */
    public boolean m73237a(String str, int... iArr) {
        C16727a c16727a = new C16727a(this.f62128c, this.f62127b, this.f62135j);
        c16727a.m73250a(iArr);
        c16727a.m73273d(str);
        c16727a.m73247a(1);
        return c16727a.m73277m();
    }

    /* JADX INFO: renamed from: b */
    public boolean m73238b(String str, String str2, String str3) {
        this.f62131f.m73270b(str);
        this.f62131f.m73272c(str2);
        this.f62131f.m73273d(str3);
        return this.f62131f.m73277m();
    }

    /* JADX INFO: renamed from: b */
    public boolean m73239b(String str, String str2, String str3, String str4) {
        this.f62133h.m73270b(str);
        this.f62133h.m73272c(str2);
        this.f62133h.m73273d(str3);
        this.f62133h.m73294e(str4);
        this.f62133h.m73291a(2);
        return this.f62133h.m73277m();
    }

    /* JADX INFO: renamed from: b */
    public boolean m73240b(String str, String str2, String str3, String str4, String str5) {
        this.f62133h.m73270b(str);
        this.f62133h.m73272c(str2);
        this.f62133h.m73273d(str3);
        this.f62133h.m73294e(str4);
        this.f62133h.m73291a(1);
        this.f62133h.m73293a(str5);
        return this.f62133h.m73277m();
    }

    /* JADX INFO: renamed from: c */
    public boolean m73241c(String str, String str2, String str3, String str4) {
        this.f62133h.m73270b(str);
        this.f62133h.m73272c(str2);
        this.f62133h.m73273d(str3);
        this.f62133h.m73294e(str4);
        this.f62133h.m73291a(3);
        return this.f62133h.m73277m();
    }

    /* JADX INFO: renamed from: c */
    public boolean m73242c(String str, String str2, String str3, String str4, String str5) {
        this.f62134i.m73270b(str);
        this.f62134i.m73272c(str2);
        this.f62134i.m73273d(str3);
        this.f62134i.m73283e(str4);
        this.f62134i.m73280a(0);
        this.f62134i.m73282a(str5);
        return this.f62134i.m73277m();
    }

    /* JADX INFO: renamed from: d */
    public boolean m73243d(String str, String str2, String str3, String str4) {
        this.f62134i.m73270b(str);
        this.f62134i.m73272c(str2);
        this.f62134i.m73273d(str3);
        this.f62134i.m73283e(str4);
        this.f62134i.m73280a(2);
        return this.f62134i.m73277m();
    }

    /* JADX INFO: renamed from: d */
    public boolean m73244d(String str, String str2, String str3, String str4, String str5) {
        this.f62134i.m73270b(str);
        this.f62134i.m73272c(str2);
        this.f62134i.m73273d(str3);
        this.f62134i.m73283e(str4);
        this.f62134i.m73280a(1);
        this.f62134i.m73282a(str5);
        return this.f62134i.m73277m();
    }
}
