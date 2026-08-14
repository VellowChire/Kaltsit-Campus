package com.p1574uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.utils.FileUtil;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.p1576io.C23697a;
import com.p1574uc.webview.base.p1576io.C23697a.d;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.base.task.C23709d;
import com.p1574uc.webview.base.timing.C23712a;
import com.p1574uc.webview.base.timing.StartupTimingKeys;
import com.p1574uc.webview.export.Build;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.i */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23805i extends C23808l {

    /* JADX INFO: renamed from: D */
    private static final AtomicBoolean f74676D = new AtomicBoolean(false);

    /* JADX INFO: renamed from: E */
    private static volatile C23805i f74677E = null;

    /* JADX INFO: renamed from: a */
    final boolean f74678a;

    /* JADX INFO: renamed from: b */
    int f74679b = 1;

    /* JADX INFO: renamed from: c */
    boolean f74680c = false;

    /* JADX INFO: renamed from: a */
    public static C23805i m82126a(Context context) {
        m82129b(context);
        if (GlobalSettings.getBoolValue(88)) {
            return f74677E;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m82130c(Context context) {
        e eVar = new e(context);
        synchronized (e.f74699a) {
            C23700d.m81649c("LRCI-cl", eVar.f74700b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m82127a(final Context context, final C23808l c23808l) {
        m82130c(context);
        if (context == null || c23808l == null) {
            Log.m81514b();
            return false;
        }
        if (c23808l.m82193w() == null && TextUtils.isEmpty(c23808l.m82194x()) && !c23808l.m82178h()) {
            Log.m81515d("LRCI", "save: no zip");
            return false;
        }
        C23709d.m81680a("saveLRCI", new Runnable() { // from class: com.uc.webview.internal.setup.i.1
            @Override // java.lang.Runnable
            public final void run() {
                C23697a c23697aM82141b;
                e eVar = new e(context);
                String string = new c(c23808l).toString();
                AtomicInteger atomicInteger = e.f74699a;
                synchronized (atomicInteger) {
                    try {
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        if (string.hashCode() == atomicInteger.get()) {
                            return;
                        }
                        try {
                            c23697aM82141b = eVar.m82141b();
                            try {
                                if (c23697aM82141b.f74089c == null) {
                                    c23697aM82141b.f74089c = c23697aM82141b.new d(c23697aM82141b.f74087a, false);
                                }
                                C23697a.d dVar = c23697aM82141b.f74089c;
                                C23697a.a aVar = c23697aM82141b.f74088b;
                                dVar.m81626a(aVar != null ? aVar.mo81623a(string) : string);
                                Log.m81519i("LRCI", "save:".concat(string));
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    Log.m81522w("LRCI", "save failed:", th);
                                    if (c23697aM82141b != null) {
                                    }
                                } catch (Throwable th2) {
                                    if (c23697aM82141b != null) {
                                        c23697aM82141b.m81622d();
                                    }
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c23697aM82141b = null;
                        }
                        c23697aM82141b.m81622d();
                    } finally {
                    }
                }
            }
        });
        return true;
    }

    private C23805i(d dVar) {
        this.f74728g = true;
        this.f74730i = false;
        this.f74726e = dVar.f74687e;
        this.f74727f = dVar.f74686d;
        this.f74725d = dVar.f74688f;
        this.f74742u = dVar.f74692j;
        this.f74743v = dVar.f74693k;
        this.f74744w = dVar.f74694l;
        this.f74745x = dVar.f74697o;
        this.f74734m = new File(dVar.f74695m);
        if (!TextUtils.isEmpty(dVar.f74696n)) {
            if (4 == this.f74727f) {
                this.f74739r = dVar.f74696n;
            } else {
                this.f74738q = new File(dVar.f74696n);
            }
        }
        m82164a();
        m82172b(this.f74734m);
        this.f74678a = m82128a(dVar);
    }

    /* JADX INFO: renamed from: a */
    private boolean m82128a(d dVar) {
        String strM82131a = a.m82131a();
        if (TextUtils.isEmpty(strM82131a) || !strM82131a.equals(dVar.f74689g)) {
            Log.m81514b();
            this.f74679b = 6;
            return false;
        }
        if (dVar.f74688f) {
            String strM82132a = a.m82132a(a.class.getClassLoader());
            if (TextUtils.isEmpty(strM82132a) || !strM82132a.equals(dVar.f74697o)) {
                Log.m81514b();
                this.f74679b = 7;
                return false;
            }
            this.f74729h = true;
        } else if (!EnvInfo.isSupportedCoreVersion("LRCI", Build.Version.NAME, Build.Version.SUPPORT_U4_MIN, dVar.f74692j, dVar.f74694l)) {
            Log.m81514b();
            this.f74679b = 8;
            return false;
        }
        String strM82133a = a.m82133a(dVar.f74688f, dVar.f74695m);
        if (TextUtils.isEmpty(strM82133a) || !strM82133a.equals(dVar.f74698p)) {
            Log.m81514b();
            this.f74679b = TextUtils.isEmpty(strM82133a) ? 9 : 10;
            this.f74680c = true;
            try {
                PathUtils.m81604b(new File(dVar.f74695m)).m81631b();
            } catch (Throwable unused) {
            }
        } else if (dVar.f74688f && !EnvInfo.m81483c()) {
            Log.m81514b();
            this.f74679b = 11;
            this.f74680c = true;
        }
        if (C23700d.m81643a(this.f74734m, this.f74725d)) {
            return !this.f74680c;
        }
        this.f74679b = 12;
        return false;
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.i$b */
    /* JADX INFO: compiled from: U4Source */
    public static class b {

        /* JADX INFO: renamed from: a */
        protected String[] f74683a;

        private b() {
            this.f74683a = null;
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m82135a(int i, String str) {
            String[] strArr = this.f74683a;
            if (i > strArr.length) {
                return;
            }
            if (str == null) {
                str = "";
            }
            strArr[i] = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m82134a(int i) {
            String[] strArr = this.f74683a;
            return i > strArr.length ? "" : strArr[i];
        }

        /* JADX INFO: renamed from: b */
        public final boolean m82136b(int i) {
            String strM82134a = m82134a(i);
            if (TextUtils.isEmpty(strM82134a)) {
                return false;
            }
            return Boolean.valueOf(strM82134a).booleanValue();
        }

        /* JADX INFO: renamed from: c */
        public final int m82137c(int i) {
            String strM82134a = m82134a(i);
            if (TextUtils.isEmpty(strM82134a)) {
                return 0;
            }
            return Integer.valueOf(strM82134a).intValue();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                String[] strArr = this.f74683a;
                if (strArr == null || i >= strArr.length) {
                    break;
                }
                sb.append(strArr[i]);
                if (i != this.f74683a.length - 1) {
                    sb.append("`");
                }
                i++;
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.i$d */
    /* JADX INFO: compiled from: U4Source */
    public static final class d extends b {

        /* JADX INFO: renamed from: b */
        public final boolean f74684b;

        /* JADX INFO: renamed from: c */
        public final int f74685c;

        /* JADX INFO: renamed from: d */
        public int f74686d;

        /* JADX INFO: renamed from: e */
        public int f74687e;

        /* JADX INFO: renamed from: f */
        public boolean f74688f;

        /* JADX INFO: renamed from: g */
        public String f74689g;

        /* JADX INFO: renamed from: h */
        public String f74690h;

        /* JADX INFO: renamed from: i */
        public String f74691i;

        /* JADX INFO: renamed from: j */
        public String f74692j;

        /* JADX INFO: renamed from: k */
        public String f74693k;

        /* JADX INFO: renamed from: l */
        public String f74694l;

        /* JADX INFO: renamed from: m */
        public String f74695m;

        /* JADX INFO: renamed from: n */
        public String f74696n;

        /* JADX INFO: renamed from: o */
        public String f74697o;

        /* JADX INFO: renamed from: p */
        public String f74698p;

        public d(Context context) {
            super((byte) 0);
            e eVar = new e(context);
            String strM82140a = eVar.m82140a();
            String[] strArrSplit = TextUtils.isEmpty(strM82140a) ? null : strM82140a.split("`");
            if (strArrSplit != null && strArrSplit.length >= 14) {
                this.f74683a = strArrSplit;
                boolean zM82138a = m82138a();
                this.f74684b = zM82138a;
                this.f74685c = zM82138a ? 1 : 19;
                return;
            }
            if (strArrSplit != null && strArrSplit.length == 12) {
                this.f74683a = strArrSplit;
                boolean zM82139b = m82139b();
                this.f74684b = zM82139b;
                this.f74685c = zM82139b ? 1 : 19;
                return;
            }
            this.f74683a = null;
            this.f74684b = false;
            this.f74685c = TextUtils.isEmpty(strM82140a) ? eVar.f74701c : 18;
        }

        /* JADX INFO: renamed from: a */
        private boolean m82138a() {
            try {
                if (!"2".equals(m82134a(0))) {
                    return false;
                }
                this.f74686d = m82137c(1);
                this.f74687e = m82137c(2);
                this.f74688f = m82136b(3);
                this.f74689g = m82134a(4);
                this.f74690h = m82134a(5);
                this.f74691i = m82134a(6);
                this.f74692j = m82134a(7);
                this.f74693k = m82134a(8);
                this.f74694l = m82134a(9);
                this.f74695m = m82134a(10);
                this.f74696n = m82134a(11);
                this.f74697o = m82134a(12);
                this.f74698p = m82134a(13);
                if (!TextUtils.isEmpty(this.f74689g) && !TextUtils.isEmpty(this.f74692j) && !TextUtils.isEmpty(this.f74694l) && !TextUtils.isEmpty(this.f74695m)) {
                    if (TextUtils.isEmpty(this.f74696n)) {
                        if (this.f74687e > 0) {
                        }
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                Log.m81516d("LRCI", "getSMI falied", th);
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        private boolean m82139b() {
            try {
                this.f74686d = m82137c(0);
                this.f74688f = m82136b(1);
                int i = 2;
                this.f74689g = m82134a(2);
                this.f74692j = m82134a(3);
                this.f74694l = m82134a(4);
                this.f74695m = m82134a(5);
                this.f74696n = m82134a(6);
                this.f74697o = m82134a(7);
                this.f74698p = m82134a(8);
                if (!m82136b(11)) {
                    i = 1;
                }
                this.f74687e = i;
                this.f74693k = m82134a(10);
                this.f74690h = m82134a(9);
                if (!TextUtils.isEmpty(this.f74689g) && !TextUtils.isEmpty(this.f74692j) && !TextUtils.isEmpty(this.f74694l) && !TextUtils.isEmpty(this.f74695m)) {
                    if (TextUtils.isEmpty(this.f74696n)) {
                        if (this.f74687e > 0) {
                        }
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                Log.m81516d("LRCI", "getOSMI falied", th);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.i$c */
    /* JADX INFO: compiled from: U4Source */
    public static final class c extends b {
        public c(C23808l c23808l) {
            super((byte) 0);
            this.f74683a = new String[14];
            File fileM82193w = c23808l.m82193w();
            m82135a(0, "2");
            m82135a(1, String.valueOf(c23808l.integrationType()));
            m82135a(2, String.valueOf(c23808l.m82176f()));
            m82135a(3, String.valueOf(c23808l.m82183m()));
            m82135a(4, a.m82131a());
            m82135a(5, c23808l.m82174d());
            m82135a(6, c23808l.m82175e());
            m82135a(7, c23808l.m82184n());
            m82135a(8, c23808l.m82185o());
            m82135a(9, c23808l.m82186p());
            m82135a(10, c23808l.path());
            m82135a(11, fileM82193w != null ? fileM82193w.getAbsolutePath() : c23808l.m82194x());
            m82135a(12, a.m82132a(c23808l.coreClassLoader()));
            m82135a(13, a.m82133a(c23808l.m82183m(), c23808l.path()));
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.i$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m82132a(ClassLoader classLoader) {
            String str = "";
            try {
                String[][] strArrM81480a = EnvInfo.m81480a(classLoader);
                if (strArrM81480a != null && strArrM81480a.length > 0) {
                    for (String[] strArr : strArrM81480a) {
                        str = str + strArr[2];
                    }
                }
            } catch (Throwable th) {
                Log.m81518e("LRCI", "lfi failed", th);
            }
            Log.m81519i("LRCI", "nld result:".concat(String.valueOf(str)));
            return TextUtils.isEmpty(str) ? str : String.valueOf(str.hashCode());
        }

        /* JADX INFO: renamed from: a */
        public static String m82133a(boolean z, String str) {
            String string = "";
            try {
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                File file = new File(str);
                StringBuilder sb = new StringBuilder();
                if (!z) {
                    File fileCoreDex = PathUtils.getFileCoreDex(file);
                    if (fileCoreDex.exists()) {
                        sb.append("_");
                        sb.append(fileCoreDex.length());
                        sb.append("_");
                        sb.append(fileCoreDex.lastModified());
                    }
                }
                File fileCoreLib = PathUtils.getFileCoreLib(PathUtils.getDirCoreLib(file));
                if (fileCoreLib.exists()) {
                    sb.append("_");
                    sb.append(fileCoreLib.length());
                    sb.append("_");
                    sb.append(fileCoreLib.lastModified());
                }
                string = sb.toString();
            } catch (Throwable th) {
                Log.m81518e("LRCI", "lfi failed", th);
            }
            Log.m81519i("LRCI", "lfi result:".concat(String.valueOf(string)));
            return TextUtils.isEmpty(string) ? string : String.valueOf(string.hashCode());
        }

        /* JADX INFO: renamed from: a */
        public static String m82131a() {
            return EnvInfo.is64Bit() ? "arm64" : "arm32";
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.i$e */
    /* JADX INFO: compiled from: U4Source */
    public static final class e {

        /* JADX INFO: renamed from: a */
        static final AtomicInteger f74699a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b */
        final File f74700b;

        /* JADX INFO: renamed from: c */
        int f74701c = 0;

        /* JADX INFO: renamed from: d */
        private final Context f74702d;

        public e(Context context) {
            this.f74702d = context;
            this.f74700b = PathUtils.m81605b(context);
        }

        /* JADX INFO: renamed from: a */
        public final String m82140a() {
            C23697a c23697a;
            AtomicInteger atomicInteger = f74699a;
            synchronized (atomicInteger) {
                try {
                    if (!this.f74700b.exists()) {
                        this.f74701c = 0;
                        return null;
                    }
                    C23697a c23697aM82141b = m82141b();
                    try {
                        if (!c23697aM82141b.m81619a()) {
                            this.f74701c = 15;
                            c23697aM82141b.m81622d();
                            return null;
                        }
                        String strM81621c = c23697aM82141b.m81621c();
                        String strTrim = TextUtils.isEmpty(strM81621c) ? null : strM81621c.trim();
                        if (TextUtils.isEmpty(strTrim)) {
                            this.f74701c = 16;
                        } else {
                            this.f74701c = 1;
                            atomicInteger.set(strTrim.hashCode());
                        }
                        Log.m81519i("LRCI", "load:".concat(String.valueOf(strTrim)));
                        c23697aM82141b.m81622d();
                        return strTrim;
                    } catch (Throwable th) {
                        c23697a = c23697aM82141b;
                        th = th;
                        try {
                            Log.m81522w("LRCI", "load failed:", th);
                            this.f74701c = 17;
                            return null;
                        } finally {
                            if (c23697a != null) {
                                c23697a.m81622d();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c23697a = null;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final C23697a m82141b() {
            return new C23697a(this.f74700b, FileUtil.LOCAL_REPORT_FILE_MAX_SIZE, new C23697a.b());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m82129b(Context context) {
        AtomicBoolean atomicBoolean;
        if (GlobalSettings.getBoolValue(88)) {
            AtomicBoolean atomicBoolean2 = f74676D;
            if (atomicBoolean2.get()) {
                return;
            }
            synchronized (atomicBoolean2) {
                if (atomicBoolean2.get()) {
                    return;
                }
                try {
                    try {
                        try {
                            d dVar = new d(context);
                            if (dVar.f74684b) {
                                f74677E = new C23805i(dVar);
                            } else {
                                C23712a.m81691a(StartupTimingKeys.INVALID_LRCI_REASON, dVar.f74685c);
                                Log.m81521w("LRCI", "init failed: invalid info " + dVar.f74685c);
                            }
                            atomicBoolean2.set(true);
                        } catch (UCKnownException e2) {
                            Log.m81516d("LRCI", "reuse failed:" + e2.errMsg(), e2);
                            atomicBoolean = f74676D;
                            atomicBoolean.set(true);
                        }
                    } catch (Throwable th) {
                        Log.m81522w("LRCI", "reuse failed:", th);
                        atomicBoolean = f74676D;
                        atomicBoolean.set(true);
                    }
                } catch (Throwable th2) {
                    f74676D.set(true);
                    throw th2;
                }
            }
        }
    }
}
