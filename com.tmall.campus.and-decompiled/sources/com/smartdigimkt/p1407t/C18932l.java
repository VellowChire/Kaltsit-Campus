package com.smartdigimkt.p1407t;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1297b3.C17539f;
import com.smartdigimkt.p1297b3.C17549p;
import com.smartdigimkt.p1297b3.RunnableC17537d;
import com.smartdigimkt.p1297b3.RunnableC17557x;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1347j1.AbstractC18103a;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1383p1.C18453m;
import com.smartdigimkt.p1383p1.RunnableC18441a;
import com.smartdigimkt.p1383p1.RunnableC18449i;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1390q1.C18492d;
import com.smartdigimkt.p1396r1.C18741w;
import com.smartdigimkt.p1399r4.C18806c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.C19055e;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1425w.C19134h;
import com.smartdigimkt.p1425w.C19136j;
import com.smartdigimkt.p1425w.C19137k;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1442y4.AbstractC19253q;
import com.smartdigimkt.p1447z3.C19304b;
import com.smartdigimkt.sdk.api.ISDMAdManager;
import com.smartdigimkt.sdk.api.business.express.IExpressAdManager;
import com.smartdigimkt.sdk.api.business.omsdk.IOmsdkHandler;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.smartdigimkt.t.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18932l {

    /* JADX INFO: renamed from: t */
    public static volatile C18932l f69935t;

    /* JADX INFO: renamed from: f */
    public ArrayList f69941f;

    /* JADX INFO: renamed from: g */
    public Context f69942g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f69943h;

    /* JADX INFO: renamed from: i */
    public long f69944i;

    /* JADX INFO: renamed from: j */
    public C19134h f69945j;

    /* JADX INFO: renamed from: k */
    public C19136j f69946k;

    /* JADX INFO: renamed from: n */
    public volatile Boolean f69949n;

    /* JADX INFO: renamed from: o */
    public volatile Boolean f69950o;

    /* JADX INFO: renamed from: p */
    public volatile boolean f69951p;

    /* JADX INFO: renamed from: q */
    public WeakReference f69952q;

    /* JADX INFO: renamed from: a */
    public final String f69936a = C18932l.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public volatile boolean f69938c = false;

    /* JADX INFO: renamed from: e */
    public final Object f69940e = new Object();

    /* JADX INFO: renamed from: l */
    public boolean f69947l = false;

    /* JADX INFO: renamed from: m */
    public boolean f69948m = false;

    /* JADX INFO: renamed from: r */
    public final Object f69953r = new Object();

    /* JADX INFO: renamed from: b */
    public boolean f69937b = false;

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f69939d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s */
    public final CopyOnWriteArrayList f69954s = new CopyOnWriteArrayList();

    public C18932l() {
        if (C19229g.m78213f().m78231k()) {
            Log.i("sdm_sdk", "********************************** " + AbstractC19246j.m78316a() + " *************************************");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18932l m77862a() {
        if (f69935t == null) {
            synchronized (C18932l.class) {
                try {
                    if (f69935t == null) {
                        f69935t = new C18932l();
                    }
                } finally {
                }
            }
        }
        return f69935t;
    }

    /* JADX INFO: renamed from: b */
    public final void m77868b(boolean z) {
        if (!this.f69951p) {
            this.f69951p = true;
        }
        this.f69943h = z;
        if (z) {
            C19134h c19134h = this.f69945j;
            if (c19134h != null) {
                long j = this.f69944i;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C19137k c19137k = c19134h.f70476a;
                C18016a c18016a = c19137k.f70457d;
                int i = c18016a.f66589b;
                AbstractC18074c abstractC18074c = c19137k.f70456c;
                C18240c c18240c = new C18240c(String.valueOf(i), null);
                c18240c.f67763a = "1004721";
                c18240c.m77297a(c18016a);
                c18240c.f67774l = String.valueOf(j);
                c18240c.f67775m = String.valueOf(jCurrentTimeMillis);
                if (abstractC18074c != null) {
                    if (!TextUtils.isEmpty(abstractC18074c.f66753O)) {
                        c18240c.f67776n = abstractC18074c.f66753O;
                    }
                    c18240c.f67777o = abstractC18074c.f66779k;
                    c18240c.f67778p = abstractC18074c.f66765a;
                    if (abstractC18074c instanceof C18073b) {
                        c18240c.f67779q = ((C18073b) abstractC18074c).f67010o0;
                    }
                }
                c18240c.f67780r = String.valueOf(i);
                AbstractC19029h.m77931a(c18240c);
                this.f69945j = null;
            }
        } else {
            this.f69944i = System.currentTimeMillis();
        }
        if (this.f69954s.isEmpty()) {
            return;
        }
        for (C18741w c18741w : this.f69954s) {
            if (z) {
                c18741w.f68734a.mo77722a(129);
            } else {
                c18741w.f68734a.mo77722a(130);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:113|3|(1:5)|8|(1:10)(1:11)|12|(3:106|13|(3:19|(5:21|102|22|(1:120)(2:26|118)|27)|117))|28|29|(2:115|30)|(1:32)(18:33|(0)(6:111|36|(1:38)(1:39)|110|40|(4:44|(1:46)|49|(2:(5:53|54|(3:104|56|122)(1:123)|57|51)|121)))|59|60|108|(1:62)(1:63)|(11:69|72|(1:74)|75|100|(1:77)(1:78)|(2:84|85)(1:83)|86|(1:88)|89|90)(1:68)|71|72|(0)|75|100|(0)(0)|(1:80)(3:81|84|85)|86|(0)|89|90)|35|40|(5:42|44|(0)|49|(0))|59|60|108|(0)(0)|(1:65)(12:66|69|72|(0)|75|100|(0)(0)|(0)(0)|86|(0)|89|90)|71|72|(0)|75|100|(0)(0)|(0)(0)|86|(0)|89|90) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:113|3|(1:5)|8|(1:10)(1:11)|12|106|13|(3:19|(5:21|102|22|(1:120)(2:26|118)|27)|117)|28|29|(2:115|30)|(1:32)(18:33|(0)(6:111|36|(1:38)(1:39)|110|40|(4:44|(1:46)|49|(2:(5:53|54|(3:104|56|122)(1:123)|57|51)|121)))|59|60|108|(1:62)(1:63)|(11:69|72|(1:74)|75|100|(1:77)(1:78)|(2:84|85)(1:83)|86|(1:88)|89|90)(1:68)|71|72|(0)|75|100|(0)(0)|(1:80)(3:81|84|85)|86|(0)|89|90)|35|40|(5:42|44|(0)|49|(0))|59|60|108|(0)(0)|(1:65)(12:66|69|72|(0)|75|100|(0)(0)|(0)(0)|86|(0)|89|90)|71|72|(0)|75|100|(0)(0)|(0)(0)|86|(0)|89|90) */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea A[Catch: all -> 0x00ee, TryCatch #7 {all -> 0x00ee, blocks: (B:30:0x009e, B:44:0x00da, B:46:0x00ea, B:49:0x00f0, B:51:0x00fa, B:53:0x0100, B:33:0x00b1), top: B:115:0x009e, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa A[Catch: all -> 0x00ee, LOOP:1: B:51:0x00fa->B:57:0x0116, LOOP_START, PHI: r10
  0x00fa: PHI (r10v9 int) = (r10v3 int), (r10v10 int) binds: [B:50:0x00f8, B:57:0x0116] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {all -> 0x00ee, blocks: (B:30:0x009e, B:44:0x00da, B:46:0x00ea, B:49:0x00f0, B:51:0x00fa, B:53:0x0100, B:33:0x00b1), top: B:115:0x009e, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0137 A[Catch: all -> 0x016b, TRY_ENTER, TryCatch #4 {all -> 0x016b, blocks: (B:62:0x0137, B:66:0x0147, B:69:0x014e, B:63:0x013c), top: B:108:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013c A[Catch: all -> 0x016b, TryCatch #4 {all -> 0x016b, blocks: (B:62:0x0137, B:66:0x0147, B:69:0x014e, B:63:0x013c), top: B:108:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0170 A[Catch: all -> 0x000c, TryCatch #6 {all -> 0x000c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:12:0x0054, B:28:0x0096, B:59:0x011c, B:72:0x016c, B:74:0x0170, B:75:0x017c, B:86:0x01c3, B:88:0x01c7, B:89:0x01d3, B:58:0x0119, B:11:0x0046, B:30:0x009e, B:44:0x00da, B:46:0x00ea, B:49:0x00f0, B:51:0x00fa, B:53:0x0100, B:33:0x00b1), top: B:113:0x0001, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018f A[Catch: all -> 0x01c3, TRY_ENTER, TryCatch #0 {all -> 0x01c3, blocks: (B:77:0x018f, B:81:0x019f, B:84:0x01a6, B:78:0x0194), top: B:100:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0194 A[Catch: all -> 0x01c3, TryCatch #0 {all -> 0x01c3, blocks: (B:77:0x018f, B:81:0x019f, B:84:0x01a6, B:78:0x0194), top: B:100:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019f A[Catch: all -> 0x01c3, TryCatch #0 {all -> 0x01c3, blocks: (B:77:0x018f, B:81:0x019f, B:84:0x01a6, B:78:0x0194), top: B:100:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c7 A[Catch: all -> 0x000c, TryCatch #6 {all -> 0x000c, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000f, B:12:0x0054, B:28:0x0096, B:59:0x011c, B:72:0x016c, B:74:0x0170, B:75:0x017c, B:86:0x01c3, B:88:0x01c7, B:89:0x01d3, B:58:0x0119, B:11:0x0046, B:30:0x009e, B:44:0x00da, B:46:0x00ea, B:49:0x00f0, B:51:0x00fa, B:53:0x0100, B:33:0x00b1), top: B:113:0x0001, inners: #7 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m77865a(Context context, boolean z) {
        File file;
        File file2;
        Context applicationContext;
        File filesDir;
        Context applicationContext2;
        File filesDir2;
        long jM77463a;
        String strM77470b;
        long jM78352a;
        File[] fileArrListFiles;
        ArrayList arrayList;
        File[] fileArrListFiles2;
        try {
            if (context instanceof Activity) {
                m77864a((Activity) context);
            }
            this.f69942g = context.getApplicationContext();
            this.f69943h = z;
            this.f69951p = false;
            ((Application) this.f69942g).registerActivityLifecycleCallbacks(new C19055e());
            C17534a0 c17534a0M76505a = C17534a0.m76505a();
            c17534a0M76505a.getClass();
            C18479n.m77464a().getClass();
            c17534a0M76505a.f65102e = C18479n.m77463a(4);
            C17534a0 c17534a0M76505a2 = C17534a0.m76505a();
            if (!c17534a0M76505a2.f65101d) {
                C19202e.m78157a().m78163a(new RunnableC17557x(c17534a0M76505a2), 0L, 13);
            }
            C18479n c18479nM77464a = C18479n.m77464a();
            c18479nM77464a.getClass();
            try {
                File file3 = new File(c18479nM77464a.f68313b, "sdm_internal_html_resouce");
                if (file3.exists() && (fileArrListFiles2 = file3.listFiles()) != null && fileArrListFiles2.length > 0) {
                    for (File file4 : fileArrListFiles2) {
                        try {
                            if (file4.isFile() && System.currentTimeMillis() - file4.lastModified() > 86400000) {
                                file4.delete();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            C18479n.m77464a().getClass();
            try {
                jM77463a = C18479n.m77463a(1);
                strM77470b = C18479n.m77464a().m77470b(1);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!TextUtils.isEmpty(strM77470b)) {
                File file5 = new File(strM77470b);
                if (file5.exists()) {
                    try {
                        if (file5.isDirectory()) {
                            jM78352a = AbstractC19253q.m78355b(file5);
                        } else {
                            jM78352a = AbstractC19253q.m78352a(file5);
                        }
                    } catch (Throwable unused3) {
                        jM78352a = 0;
                    }
                    if (jM78352a > 0 && jM78352a > jM77463a * 1.5d) {
                        fileArrListFiles = new File(strM77470b).listFiles();
                        arrayList = new ArrayList();
                        if (fileArrListFiles != null) {
                            Collections.addAll(arrayList, fileArrListFiles);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (arrayList.size() > 0) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                File file6 = (File) arrayList.get(i);
                                if (jCurrentTimeMillis - file6.lastModified() > C5735bn.f21294e) {
                                    try {
                                        file6.delete();
                                    } catch (Throwable unused4) {
                                    }
                                }
                            }
                        }
                    }
                }
                C17549p.m76513b().getClass();
                C18453m c18453mM77418a = C18453m.m77418a();
                Context contextM78225d = C19229g.m78213f().m78225d();
                c18453mM77418a.getClass();
                file = null;
                applicationContext2 = contextM78225d == null ? contextM78225d.getApplicationContext() : C19229g.m78213f().m78225d();
                if (applicationContext2 != null && (filesDir2 = applicationContext2.getFilesDir()) != null) {
                    file2 = new File(filesDir2.getAbsoluteFile().getAbsolutePath() + "/sdm_omsdk/");
                    c18453mM77418a.f68223h = file2;
                    if (file2 != null) {
                        C19202e.m78157a().m78165c(new RunnableC18449i(c18453mM77418a, contextM78225d));
                    }
                    C18444d c18444dM77410a = C18444d.m77410a();
                    Context contextM78225d2 = C19229g.m78213f().m78225d();
                    c18444dM77410a.getClass();
                    applicationContext = contextM78225d2 == null ? contextM78225d2.getApplicationContext() : C19229g.m78213f().m78225d();
                    if (applicationContext != null && (filesDir = applicationContext.getFilesDir()) != null) {
                        file = new File(filesDir.getAbsoluteFile().getAbsolutePath() + "/sdm_optres/");
                    }
                    c18444dM77410a.f68188d = file;
                    if (file != null) {
                        C19202e.m78157a().m78165c(new RunnableC18441a(c18444dM77410a, contextM78225d2));
                    }
                    C17539f c17539fM76507a = C17539f.m76507a();
                    c17539fM76507a.getClass();
                    C19202e.m78157a().m78165c(new RunnableC17537d(c17539fM76507a));
                }
                file2 = null;
                c18453mM77418a.f68223h = file2;
                if (file2 != null) {
                }
                C18444d c18444dM77410a2 = C18444d.m77410a();
                Context contextM78225d22 = C19229g.m78213f().m78225d();
                c18444dM77410a2.getClass();
                if (contextM78225d22 == null) {
                }
                if (applicationContext != null) {
                    file = new File(filesDir.getAbsoluteFile().getAbsolutePath() + "/sdm_optres/");
                }
                c18444dM77410a2.f68188d = file;
                if (file != null) {
                }
                C17539f c17539fM76507a2 = C17539f.m76507a();
                c17539fM76507a2.getClass();
                C19202e.m78157a().m78165c(new RunnableC17537d(c17539fM76507a2));
            }
            jM78352a = 0;
            if (jM78352a > 0) {
                fileArrListFiles = new File(strM77470b).listFiles();
                arrayList = new ArrayList();
                if (fileArrListFiles != null) {
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (arrayList.size() > 0) {
                }
            }
            C17549p.m76513b().getClass();
            C18453m c18453mM77418a2 = C18453m.m77418a();
            Context contextM78225d3 = C19229g.m78213f().m78225d();
            c18453mM77418a2.getClass();
            file = null;
            if (contextM78225d3 == null) {
            }
            if (applicationContext2 != null) {
                file2 = new File(filesDir2.getAbsoluteFile().getAbsolutePath() + "/sdm_omsdk/");
                c18453mM77418a2.f68223h = file2;
                if (file2 != null) {
                }
                C18444d c18444dM77410a22 = C18444d.m77410a();
                Context contextM78225d222 = C19229g.m78213f().m78225d();
                c18444dM77410a22.getClass();
                if (contextM78225d222 == null) {
                }
                if (applicationContext != null) {
                }
                c18444dM77410a22.f68188d = file;
                if (file != null) {
                }
                C17539f c17539fM76507a22 = C17539f.m76507a();
                c17539fM76507a22.getClass();
                C19202e.m78157a().m78165c(new RunnableC17537d(c17539fM76507a22));
            }
            file2 = null;
            c18453mM77418a2.f68223h = file2;
            if (file2 != null) {
            }
            C18444d c18444dM77410a222 = C18444d.m77410a();
            Context contextM78225d2222 = C19229g.m78213f().m78225d();
            c18444dM77410a222.getClass();
            if (contextM78225d2222 == null) {
            }
            if (applicationContext != null) {
            }
            c18444dM77410a222.f68188d = file;
            if (file != null) {
            }
            C17539f c17539fM76507a222 = C17539f.m76507a();
            c17539fM76507a222.getClass();
            C19202e.m78157a().m78165c(new RunnableC17537d(c17539fM76507a222));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77869b() {
        if (this.f69950o != null && !this.f69950o.booleanValue()) {
            return true;
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        if (c19181aM78058a.f70662f) {
            return true;
        }
        this.f69950o = Boolean.valueOf(c19181aM78058a.f70650U == 1);
        if (!this.f69950o.booleanValue()) {
            return true;
        }
        if (this.f69949n == null) {
            if (this.f69950o == null) {
                C19181a c19181aM78058a2 = C19111d.m78055c().m78058a();
                if (!c19181aM78058a2.f70662f) {
                    this.f69950o = Boolean.valueOf(c19181aM78058a2.f70650U == 1);
                }
            }
            if (this.f69950o != null && this.f69950o.booleanValue()) {
                C19202e.m78157a().m78162a(new RunnableC18930j(this));
            }
        }
        if (this.f69949n != null) {
            return this.f69949n.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77866a(InterfaceC18931k interfaceC18931k) {
        boolean z;
        IExpressAdManager iExpressAdManager;
        if (this.f69937b) {
            if (interfaceC18931k != null) {
                ((C19304b) interfaceC18931k).m78406a();
                return;
            }
            return;
        }
        synchronized (this.f69940e) {
            try {
                if (this.f69939d.get()) {
                    if (interfaceC18931k != null) {
                        this.f69941f.add(interfaceC18931k);
                    }
                    return;
                }
                if (this.f69941f == null) {
                    this.f69941f = new ArrayList();
                }
                this.f69939d.set(true);
                if (interfaceC18931k != null) {
                    this.f69941f.add(interfaceC18931k);
                }
                if (!this.f69938c) {
                    boolean z2 = false;
                    try {
                        iExpressAdManager = (IExpressAdManager) AbstractC19247k.m78324a(IExpressAdManager.class, "com.smartdigimkt.expressad.bridge.ExpressResourceHandle");
                    } catch (Throwable unused) {
                    }
                    if (iExpressAdManager != null) {
                        AbstractC18103a.f67135a = iExpressAdManager;
                        z = true;
                    } else {
                        z = false;
                    }
                    try {
                        IOmsdkHandler iOmsdkHandler = (IOmsdkHandler) AbstractC19247k.m78324a(IOmsdkHandler.class, "com.smartdigimkt.basead.oversea_plugin.bridge.OmsdkHandler");
                        if (iOmsdkHandler != null) {
                            C18492d.m77479a().f68339a = iOmsdkHandler;
                            z2 = true;
                        }
                    } catch (Throwable unused2) {
                    }
                    if (C19229g.m78213f().m78231k()) {
                        Log.i("sdm_sdk", "Inject Info >>>>> ExpressModule: " + z + " , OmsdkModule: " + z2);
                    }
                    this.f69938c = true;
                }
                Context context = this.f69942g;
                if (context != null) {
                    try {
                        Boolean bool = (Boolean) C18806c.m77581a().m77582a(context, "sdm_adx_rp_sdk").mo77580b(Boolean.TRUE, "adx_first_init");
                        if (bool != null) {
                            if (!bool.booleanValue()) {
                                m77867a(true);
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                } else {
                    Context context2 = this.f69942g;
                    if (context2 != null) {
                        try {
                            C18806c.m77581a().m77582a(context2, "sdm_adx_rp_sdk").mo77577a(Boolean.FALSE, "adx_first_init");
                        } catch (Throwable unused4) {
                        }
                    }
                    C19202e.m78157a().m78163a(new RunnableC18925e(this), 300L, 2);
                    C17722m.m76626b().m76628a(new C18926f(this));
                    C19181a c19181aM78058a = C19111d.m78055c().m78058a();
                    if (c19181aM78058a != null && c19181aM78058a.f70662f) {
                        C17722m.m76626b().m76629a("f4KCKTZGm6zHJpxq26rq24wXmEzGmEoGJWK6KTZGm6zHJ8VV285726wpJ8btYWwHmECPKGtGI4K1K8vs23wD5EwHlEwpJpMV28xa26xa24KPKTItKTZGm6zHJpvq28HamE7A2EkV5ykq2GKPKThXKTZGm6zHJpvUJ8bAlyrs9EOA5E5TJ8bQlEaRKGtGIBmGLGrT26XAYQIAmEw7Y8zVlWwal6IAmu5R2EFA2eRXl3KPKThXvGK1K8vs23wGmER753wUlEb4m6qG2QSGJWKULWK1K8vs23wi5EbVY6qs53wAlEra2ehGJWKCvnFGLGrT26XAm8bVlyFAY6kqY8vZm8zDJ8CV5eFGJWKCI3K1K8vs23wRl4wq28x426R7J7bP9uMqfF5t9ezAl3KPKThDKTZGm6zHJpvH9ECRJ85Vl8aq96k4KGtGIT7GLGrT26XAY6bA9Qkq93wHlERX5EbAJpxq96ks5uxAluYGJWK4KTZGm6zHJpxHmECPJp5VY8kPluvUKGtGIBF4KTZGm6zHJ8bP9Erqm8hA56R4lECRYQIGJWKXKTZG2EFAlECRKGtGL3K1K8vs23wXmEzGmEoA2eR6l3KPKTI4KTZGm6zHJpbamuriJ8r42Q5UluKGJWKaIWK1K8vs23ww2Qki53wt9ezAl3KPKTFGLGrT5yrVYWwq28x426R7JplVluYGJWKCv4K1K8vs23wqm6qVlulsJplVYyvZ2QdGJWKCIWK1K8vs23wXmEzGmEoA2eRXluxq24KPKTKaKTZGm6zHJpvV28hA56kVm8oGJWKUv3K1K8vs23wq5uxs28b693wH9EwV2EbtKGtGv4K1K8vs23wkOXasm8RPl3KPKTKUL3K1K8vs23wD9Eaq2ebwm3wX9EwpJ8bAlyrs9EOGJWKavWK1K8vs23wD9Ewp9EDAfeqUKGtGvBYGLGrT26XA5QkGm3KPKTOtKTZG5ymAlebA2Ebi53wG9ECVKGtGvUKGLGrT26XA5ekAm6kA5WwCYECV58FGJWKUvGK1K8vs23wXmEzGmEoA9ExPlElVY6SGJWKDI3K1K8vs23wXmEzGmEoA5yrVYWKPKTIwKTZGm6zHJ8HHfyIAY8kqlek4KGtGIBIUKTZGm6zHJ8x4mE5s2Gw4lEb7KGtGvUFGLGrT26XA5ekAm6kA5WwH23rz", 1, AbstractC19230h.f70898g, 1, true);
                    }
                }
                C19202e.m78157a().m78165c(new RunnableC18929i(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77867a(boolean z) {
        synchronized (this.f69940e) {
            if (z) {
                try {
                    this.f69937b = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = this.f69941f.size();
            for (int i = 0; i < size; i++) {
                InterfaceC18931k interfaceC18931k = (InterfaceC18931k) this.f69941f.get(i);
                if (interfaceC18931k != null) {
                    if (z) {
                        ((C19304b) interfaceC18931k).m78406a();
                    } else {
                        ISDMAdManager.BidTokenCallBack bidTokenCallBack = ((C19304b) interfaceC18931k).f71125a;
                        if (bidTokenCallBack != null) {
                            bidTokenCallBack.onComplete(null);
                        }
                    }
                }
            }
            this.f69941f.clear();
            this.f69939d.set(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77864a(Activity activity) {
        synchronized (this.f69953r) {
            this.f69952q = new WeakReference(activity);
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m77863a(Map map) {
        String str = (String) AbstractC19247k.m78325a(map, "nv_tmpl_id", "[\"1\",\"2\",\"3\",\"4\",\"5\"]");
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    return jSONArray;
                }
            } catch (Throwable unused) {
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put("1");
        jSONArray2.put("2");
        jSONArray2.put("3");
        jSONArray2.put("4");
        jSONArray2.put("5");
        return jSONArray2;
    }
}
