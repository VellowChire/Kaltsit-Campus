package com.smartdigimkt.p1321f;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import com.byazt.p439il.AdBaseConstants;
import com.smartdigimkt.p1327g.AbstractC17873b;
import com.smartdigimkt.p1327g.C17878d0;
import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17890p;
import com.smartdigimkt.p1327g.C17891q;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1327g.InterfaceC17872a0;
import com.smartdigimkt.p1327g.InterfaceC17874b0;
import com.smartdigimkt.p1327g.RunnableC17879e;
import com.smartdigimkt.p1327g.RunnableC17880f;
import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1339i.C18030i;
import com.smartdigimkt.p1339i.RunnableC18024c;
import com.smartdigimkt.p1339i.RunnableC18025d;
import com.smartdigimkt.p1339i.RunnableC18028g;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1345j.AbstractC18089c;
import com.smartdigimkt.p1351k.BinderC18119b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.C19060g0;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.f.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C17839u implements InterfaceC17874b0 {

    /* JADX INFO: renamed from: s */
    public static volatile C17839u f65983s;

    /* JADX INFO: renamed from: a */
    public final Context f65984a;

    /* JADX INFO: renamed from: f */
    public ConcurrentHashMap f65989f;

    /* JADX INFO: renamed from: g */
    public ConcurrentHashMap f65990g;

    /* JADX INFO: renamed from: h */
    public ConcurrentHashMap f65991h;

    /* JADX INFO: renamed from: i */
    public ConcurrentHashMap f65992i;

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap f65993j;

    /* JADX INFO: renamed from: k */
    public final CopyOnWriteArrayList f65994k;

    /* JADX INFO: renamed from: l */
    public C17840v f65995l;

    /* JADX INFO: renamed from: m */
    public BinderC18119b f65996m;

    /* JADX INFO: renamed from: o */
    public final C17889o f65998o;

    /* JADX INFO: renamed from: p */
    public final C17891q f65999p;

    /* JADX INFO: renamed from: q */
    public final C17890p f66000q;

    /* JADX INFO: renamed from: r */
    public InterfaceC17872a0 f66001r;

    /* JADX INFO: renamed from: n */
    public final ServiceConnectionC17829k f65997n = new ServiceConnectionC17829k(this);

    /* JADX INFO: renamed from: b */
    public final List f65985b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f65986c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public final ConcurrentHashMap f65987d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap f65988e = new ConcurrentHashMap();

    public C17839u(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        this.f65984a = applicationContext;
        this.f65998o = new C17889o(applicationContext, C17983g.m76963a(context));
        this.f65999p = new C17891q();
        this.f66000q = new C17890p(this);
        this.f65993j = new ConcurrentHashMap();
        this.f65994k = new CopyOnWriteArrayList();
        String strM77179b = AbstractC18089c.m77179b();
        if (!TextUtils.isEmpty(strM77179b)) {
            File file = new File(strM77179b);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        try {
            C17831m c17831m = new C17831m(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            applicationContext.registerReceiver(c17831m, intentFilter);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76804a(C17839u c17839u) {
        c17839u.getClass();
        try {
            if (c17839u.f65995l != null) {
                return;
            }
            c17839u.f65995l = new C17840v();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
            intentFilter.addDataScheme("package");
            c17839u.f65984a.registerReceiver(c17839u.f65995l, intentFilter);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m76810b() {
        C17892r c17892r;
        try {
            if (this.f65985b.size() == 0) {
                return;
            }
            int size = this.f65986c.size();
            if (size > 0) {
                Iterator it = this.f65986c.keySet().iterator();
                if (it.hasNext()) {
                    c17892r = (C17892r) this.f65986c.get((String) it.next());
                } else {
                    c17892r = null;
                }
            }
            this.f65985b.size();
            C17892r c17892r2 = (C17892r) this.f65985b.remove(0);
            long j = c17892r2.f66145h;
            if (size >= 2) {
                m76818g(c17892r2);
                return;
            }
            if (c17892r != null) {
                long j2 = j - c17892r2.f66144g;
                long j3 = c17892r.f66145h - c17892r.f66144g;
                if (j == 0) {
                    this.f65998o.m76850a(c17892r2, new C17834p(this, j3, c17892r2));
                } else if (j2 <= j3) {
                    m76811b(c17892r2);
                } else {
                    m76818g(c17892r2);
                }
            } else {
                m76811b(c17892r2);
                m76810b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m76814c(C17892r c17892r) {
        C17892r c17892r2;
        AbstractC18075d abstractC18075d;
        if (c17892r == null) {
            return;
        }
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (m76809a(c17892r.f66152o)) {
            AbstractC18074c abstractC18074c = c17892r.f66147j;
            if (abstractC18074c != null) {
                abstractC18074c.f66746H = 5;
            }
            c17892r.f66156s = EnumC17875c.FINISH;
            int i = C19229g.m78213f().f70877l ? 1 : 2;
            C17890p c17890p = this.f66000q;
            if (c17890p != null) {
                c17890p.m76854a(c17892r, i);
            }
            C17889o c17889o = this.f65998o;
            if (c17889o != null) {
                c17889o.f66123c.m78164b(new RunnableC17879e(c17889o, c17892r));
            }
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f65986c;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(c17892r.f66152o)) {
            AbstractC18074c abstractC18074c2 = c17892r.f66147j;
            if (abstractC18074c2 != null) {
                abstractC18074c2.f66746H = 4;
            }
            c17892r.f66156s = EnumC17875c.LOADING;
            C19202e.m78157a().m78162a(new RunnableC17838t(this, "正在下载中： " + c17892r.f66140c));
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = this.f65987d;
        if (concurrentHashMap2 == null || (c17892r2 = (C17892r) concurrentHashMap2.remove(c17892r.f66152o)) == null) {
            m76807a(c17892r, -1);
            m76810b();
            return;
        }
        AbstractC18074c abstractC18074c3 = c17892r2.f66147j;
        if (abstractC18074c3 != null && (abstractC18075d = abstractC18074c3.f66791w) != null) {
            long j = c17892r2.f66131A;
            long j2 = abstractC18075d.f66919q;
            if (j2 > 0 && j + j2 < System.currentTimeMillis()) {
                C19202e.m78157a().m78162a(new RunnableC17838t(this, "广告已失效，请刷新"));
                C18030i.m77030a(this.f65984a).m77033a(c17892r);
                return;
            }
        }
        m76807a(c17892r2, 0);
        m76810b();
    }

    /* JADX INFO: renamed from: d */
    public final void m76815d(C17892r c17892r) {
        String strM76856a = c17892r != null ? c17892r.m76856a() : "";
        if (TextUtils.isEmpty(strM76856a)) {
            return;
        }
        String str = c17892r.f66138a;
        String str2 = c17892r.f66157t;
        String str3 = c17892r.f66159v;
        String str4 = c17892r.f66158u;
        AbstractC18074c abstractC18074c = c17892r.f66147j;
        String str5 = abstractC18074c instanceof AbstractC18079h ? ((AbstractC18079h) abstractC18074c).f67010o0 : "";
        String str6 = c17892r.f66143f;
        String str7 = c17892r.f66142e;
        int i = c17892r.f66162y;
        Uri uriForFile = null;
        String str8 = abstractC18074c != null ? abstractC18074c.f66761W : null;
        String str9 = abstractC18074c != null ? abstractC18074c.f66762X : null;
        C18240c c18240c = new C18240c(null, str3);
        c18240c.f67763a = "1004712";
        c18240c.f67764b = str;
        c18240c.f67759Q = str8;
        c18240c.f67760R = str9;
        c18240c.f67765c = str2;
        c18240c.f67770h = String.valueOf(System.currentTimeMillis());
        c18240c.f67774l = str3;
        c18240c.f67775m = str4;
        c18240c.f67776n = str5;
        c18240c.f67777o = str6;
        c18240c.f67778p = str7;
        c18240c.f67779q = String.valueOf(i);
        AbstractC19029h.m77931a(c18240c);
        File file = new File(strM76856a);
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(268435456);
            intent.addFlags(1);
            try {
                uriForFile = FileProvider.getUriForFile(this.f65984a, this.f65984a.getPackageName() + ".sdm.fileProvider", file);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            intent.setDataAndType(uriForFile, AdBaseConstants.MIME_APK);
            this.f65984a.startActivity(intent);
            AbstractC19029h.m77934a(c17892r.f66138a, c17892r.f66143f, c17892r.f66139b, 4, (String) null, 0L, file.length(), c17892r.f66147j, 0, 0L);
        } catch (Throwable th2) {
            AbstractC19029h.m77934a(c17892r.f66138a, c17892r.f66143f, c17892r.f66139b, 10, th2.getMessage(), 0L, file.length(), c17892r.f66147j, 0, 0L);
            th2.getMessage();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m76816e(C17892r c17892r) {
        InterfaceC17872a0 interfaceC17872a0 = this.f66001r;
        if (interfaceC17872a0 != null) {
            interfaceC17872a0.onStatusChanged(c17892r);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m76817f(C17892r c17892r) {
        C17889o c17889o = this.f65998o;
        if (c17889o == null || c17892r == null) {
            return;
        }
        c17889o.f66123c.m78164b(new RunnableC17880f(c17889o, c17892r));
    }

    /* JADX INFO: renamed from: g */
    public final void m76818g(C17892r c17892r) {
        try {
            c17892r.f66156s = EnumC17875c.IDLE;
            m76807a(c17892r, -1);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m76809a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String strM77178a = AbstractC18089c.m77178a(str);
            if (!TextUtils.isEmpty(strM77178a)) {
                return new File(strM77178a).exists();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static C17839u m76803a(Context context) {
        if (f65983s == null) {
            synchronized (C17839u.class) {
                try {
                    if (f65983s == null) {
                        f65983s = new C17839u(context);
                    }
                } finally {
                }
            }
        }
        return f65983s;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76807a(C17892r c17892r, int i) {
        if (c17892r == null) {
            return;
        }
        try {
            List list = this.f65985b;
            if (list != null) {
                synchronized (list) {
                    int i2 = 0;
                    while (true) {
                        try {
                            if (i2 >= this.f65985b.size()) {
                                i2 = -1;
                                break;
                            }
                            C17892r c17892r2 = (C17892r) this.f65985b.get(i2);
                            if (c17892r2 != null && c17892r2.f66152o.equals(c17892r.f66152o)) {
                                break;
                            } else {
                                i2++;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (i2 >= 0) {
                        this.f65985b.remove(i2);
                    }
                    if (i >= 0 && i <= this.f65985b.size()) {
                        this.f65985b.add(i, c17892r);
                    } else {
                        this.f65985b.add(c17892r);
                    }
                }
                C18030i c18030iM77030a = C18030i.m77030a(this.f65984a);
                c18030iM77030a.getClass();
                C19202e.m78157a().m78162a(new RunnableC18025d(c18030iM77030a, c17892r));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m76813c() {
        ConcurrentHashMap concurrentHashMap = this.f65992i;
        if (concurrentHashMap != null) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C17892r c17892r = (C17892r) ((Map.Entry) it.next()).getValue();
                c17892r.f66134D = 1;
                m76814c(c17892r);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76806a(C17892r c17892r) {
        if (this.f65990g == null) {
            this.f65990g = new ConcurrentHashMap();
        }
        if (TextUtils.isEmpty(c17892r.f66142e)) {
            String strM76856a = c17892r.m76856a();
            if (!TextUtils.isEmpty(strM76856a)) {
                Context context = this.f65984a;
                File file = new File(strM76856a);
                String str = "";
                if (context != null) {
                    try {
                        str = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 1).packageName;
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                c17892r.f66142e = str;
            }
        }
        this.f65990g.put(c17892r.f66142e, c17892r);
        C19202e.m78157a().m78162a(new RunnableC17837s(this, c17892r));
    }

    /* JADX INFO: renamed from: b */
    public final void m76811b(C17892r c17892r) {
        if (m76809a(c17892r.f66152o)) {
            AbstractC18074c abstractC18074c = c17892r.f66147j;
            if (abstractC18074c != null) {
                abstractC18074c.f66746H = 5;
            }
            c17892r.f66156s = EnumC17875c.FINISH;
            int i = C19229g.m78213f().f70877l ? 1 : 2;
            C17890p c17890p = this.f66000q;
            if (c17890p != null) {
                c17890p.m76854a(c17892r, i);
            }
            C17889o c17889o = this.f65998o;
            if (c17889o != null) {
                c17889o.f66123c.m78164b(new RunnableC17879e(c17889o, c17892r));
                return;
            }
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f65986c;
        if (concurrentHashMap == null) {
            return;
        }
        String str = c17892r.f66152o;
        if (concurrentHashMap.containsKey(str)) {
            return;
        }
        this.f65986c.put(str, c17892r);
        this.f65988e.put(str, new C17835q(this));
        C19202e.m78157a().m78162a(new RunnableC17836r(this, c17892r, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m76808a(String str, String str2, int i, boolean z) {
        C17892r c17892r;
        C17892r c17892r2;
        C17892r c17892r3;
        C17892r c17892r4;
        try {
            if (str2.equals("FAIL")) {
                ConcurrentHashMap concurrentHashMap = this.f65992i;
                if (concurrentHashMap == null || (c17892r4 = (C17892r) concurrentHashMap.remove(str)) == null) {
                    return;
                }
                m76814c(c17892r4);
                return;
            }
            int i2 = 1;
            if (str2.equals("FINISH")) {
                ConcurrentHashMap concurrentHashMap2 = this.f65989f;
                if (concurrentHashMap2 == null || (c17892r3 = (C17892r) concurrentHashMap2.get(str)) == null) {
                    return;
                }
                C18030i c18030iM77030a = C18030i.m77030a(this.f65984a);
                c18030iM77030a.getClass();
                C19202e.m78157a().m78162a(new RunnableC18024c(c18030iM77030a, c17892r3));
                if (!C19229g.m78213f().f70877l) {
                    i2 = 2;
                }
                C17890p c17890p = this.f66000q;
                if (c17890p != null) {
                    c17890p.m76854a(c17892r3, i2);
                    return;
                }
                return;
            }
            if (str2.equals("INSTALLED")) {
                ConcurrentHashMap concurrentHashMap3 = this.f65991h;
                if (concurrentHashMap3 == null || (c17892r2 = (C17892r) concurrentHashMap3.get(str)) == null) {
                    return;
                }
                C18030i.m77030a(this.f65984a).m77033a(c17892r2);
                m76812b(c17892r2, 2);
                return;
            }
            if (str2.equals("LOADING")) {
                ConcurrentHashMap concurrentHashMap4 = this.f65986c;
                C17892r c17892r5 = concurrentHashMap4 != null ? (C17892r) concurrentHashMap4.remove(str) : null;
                if (c17892r5 == null || c17892r5.f66156s != EnumC17875c.LOADING) {
                    return;
                }
                c17892r5.toString();
                if (c17892r5.f66155r == 2) {
                    return;
                }
                AbstractC19029h.m77934a(c17892r5.f66138a, c17892r5.f66143f, c17892r5.f66139b, 11, (String) null, 0L, 0L, c17892r5.f66147j, z ? 1 : 2, 0L);
                BinderC18119b binderC18119b = this.f65996m;
                if (binderC18119b != null) {
                    AbstractC17873b abstractC17873b = (AbstractC17873b) binderC18119b.f67157a.f65620a.get(c17892r5.f66152o);
                    if (abstractC17873b != null) {
                        ((C17878d0) abstractC17873b).f66095c.f66197i = 4;
                        return;
                    }
                    return;
                }
                return;
            }
            if (str2.equals("PAUSE")) {
                C17892r c17892r6 = (C17892r) this.f65987d.get(str);
                if (c17892r6 != null) {
                    c17892r6.toString();
                    m76814c(c17892r6);
                    return;
                }
                return;
            }
            if (str2.equals("IDLE")) {
                this.f65985b.size();
                synchronized (this.f65985b) {
                    try {
                        Iterator it = this.f65985b.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                c17892r = null;
                                break;
                            }
                            C17892r c17892r7 = (C17892r) it.next();
                            if (c17892r7.f66152o.equals(str)) {
                                if (c17892r7.f66155r == 2) {
                                    return;
                                } else {
                                    c17892r = c17892r7;
                                }
                            }
                        }
                        if (c17892r != null) {
                            AbstractC18074c abstractC18074c = c17892r.f66147j;
                            if (abstractC18074c != null) {
                                abstractC18074c.f66746H = 7;
                            }
                            c17892r.f66156s = EnumC17875c.PAUSE;
                            this.f65986c.remove(str);
                            this.f65985b.remove(c17892r);
                            this.f65987d.put(c17892r.f66152o, c17892r);
                            C18030i.m77030a(this.f65984a).m77033a(c17892r);
                            if (c17892r.f66145h > 0) {
                                C18030i.m77030a(this.f65984a).m77034a(c17892r, c17892r.f66144g, c17892r.f66145h, true);
                                return;
                            } else {
                                C18030i.m77030a(this.f65984a).m77034a(c17892r, 0L, 100L, true);
                                return;
                            }
                        }
                        C18030i c18030iM77030a2 = C18030i.m77030a(this.f65984a);
                        c18030iM77030a2.getClass();
                        if (i < 0) {
                            return;
                        }
                        C19202e.m78157a().m78162a(new RunnableC18028g(c18030iM77030a2, i));
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76805a() {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = this.f65990g;
        boolean z = concurrentHashMap2 == null || concurrentHashMap2.isEmpty();
        if ((!z || (concurrentHashMap = this.f65993j) == null || concurrentHashMap.isEmpty()) && z) {
            try {
                C17840v c17840v = this.f65995l;
                if (c17840v != null) {
                    this.f65984a.unregisterReceiver(c17840v);
                    this.f65995l = null;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76812b(C17892r c17892r, int i) {
        if (this.f65999p != null) {
            C17825g c17825g = new C17825g();
            InterfaceC18412b interfaceC18412b = c17892r.f66150m;
            if (interfaceC18412b != null) {
                ((C19060g0) interfaceC18412b).m77972a(c17892r.f66147j, c17892r.f66138a, c17892r.f66139b, i == 2, c17825g, c17892r.f66131A);
            }
        }
    }
}
