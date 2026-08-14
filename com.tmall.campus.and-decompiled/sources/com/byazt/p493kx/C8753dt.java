package com.byazt.p493kx;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.fastjson.asm.Opcodes;
import com.anythink.core.common.p120g.C4598c;
import com.byazt.p295cb.C7321l;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p533my.C9031ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.byazt.kx.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 71})
public class C8753dt {

    /* JADX INFO: renamed from: vf */
    public static volatile C8753dt f38837vf;

    /* JADX INFO: renamed from: a */
    public final LinkedList<vf> f38838a = new LinkedList<>();

    /* JADX INFO: renamed from: t */
    public static final String[] f38836t = {"com", "android", "ss"};

    /* JADX INFO: renamed from: dt */
    public static final int[] f38835dt = {3101, 3102, 3103, 3201, 3202, 3203};

    private C8753dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8753dt m40659vf() {
        if (f38837vf == null) {
            synchronized (C8753dt.class) {
                try {
                    if (f38837vf == null) {
                        f38837vf = new C8753dt();
                    }
                } finally {
                }
            }
        }
        return f38837vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m40664vf(String str) {
        vf vfVarM40658t;
        m40657a();
        if (TextUtils.isEmpty(str) || (vfVarM40658t = m40658t(str)) == null) {
            return;
        }
        synchronized (this.f38838a) {
            this.f38838a.add(vfVarM40658t);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40662a(String str) {
        m40657a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f38838a) {
            try {
                Iterator<vf> it = this.f38838a.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().f38843vf)) {
                        it.remove();
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public vf m40663vf(C8782a c8782a) {
        if (c8782a == null) {
            return null;
        }
        m40657a();
        synchronized (this.f38838a) {
            try {
                for (vf vfVar : this.f38838a) {
                    if (vfVar.f38841i > c8782a.m40831mg()) {
                        return vfVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0099, code lost:
    
        r7[1] = r11;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<vf, Integer> m40661a(C8782a c8782a) {
        int i;
        vf next;
        if (c8782a == null) {
            return null;
        }
        try {
            m40657a();
            if (this.f38838a.isEmpty()) {
                return null;
            }
            String strM40830m = c8782a.m40830m();
            String strMo40682i = c8782a.mo40682i();
            String strM40842po = c8782a.m40842po();
            int iM40801fj = c8782a.m40801fj();
            int length = f38835dt.length;
            vf[] vfVarArr = new vf[length];
            synchronized (this.f38838a) {
                Iterator<vf> it = this.f38838a.iterator();
                PackageInfo packageInfoM42408vf = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    if (next.f38841i >= c8782a.m40831mg()) {
                        if (TextUtils.isEmpty(strM40830m)) {
                            if (packageInfoM42408vf == null) {
                                packageInfoM42408vf = C9031ju.m42408vf(c8782a);
                            }
                            if (packageInfoM42408vf != null) {
                                try {
                                    strM40830m = (String) C7321l.getContext().getPackageManager().getApplicationLabel(packageInfoM42408vf.applicationInfo);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(strM40830m) && !TextUtils.isEmpty(next.f38840dt)) {
                            strM40830m = strM40830m.toLowerCase();
                            if (strM40830m.equals(next.f38840dt)) {
                                vfVarArr[0] = next;
                                break;
                            }
                            if (strM40830m.contains(next.f38840dt) || next.f38840dt.contains(strM40830m)) {
                                break;
                            }
                        }
                        if (TextUtils.isEmpty(strMo40682i)) {
                            if (packageInfoM42408vf == null) {
                                packageInfoM42408vf = C9031ju.m42408vf(c8782a);
                            }
                            if (packageInfoM42408vf != null) {
                                strMo40682i = packageInfoM42408vf.packageName;
                            }
                        }
                        if (!TextUtils.isEmpty(strMo40682i) && !TextUtils.isEmpty(next.f38843vf)) {
                            strMo40682i = strMo40682i.toLowerCase();
                            if (strMo40682i.contains(next.f38843vf) || next.f38843vf.contains(strMo40682i)) {
                                break;
                            }
                            if (vfVarArr[3] == null) {
                                if (m40660vf(strMo40682i, next.f38843vf)) {
                                    vfVarArr[3] = next;
                                }
                            }
                        }
                        if (vfVarArr[4] == null) {
                            if (TextUtils.isEmpty(strM40842po)) {
                                if (packageInfoM42408vf == null) {
                                    packageInfoM42408vf = C9031ju.m42408vf(c8782a);
                                }
                                if (packageInfoM42408vf != null) {
                                    strM40842po = packageInfoM42408vf.versionName;
                                }
                            }
                            if (!TextUtils.isEmpty(strM40842po) && !TextUtils.isEmpty(next.f38842t)) {
                                strM40842po = strM40842po.toLowerCase();
                                if (strM40842po.equals(next.f38842t)) {
                                    vfVarArr[4] = next;
                                }
                            }
                            if (vfVarArr[5] == null) {
                                if (iM40801fj <= 0) {
                                    if (packageInfoM42408vf == null) {
                                        packageInfoM42408vf = C9031ju.m42408vf(c8782a);
                                    }
                                    if (packageInfoM42408vf != null) {
                                        iM40801fj = packageInfoM42408vf.versionCode;
                                    }
                                }
                                if (iM40801fj == next.f38839a) {
                                    vfVarArr[5] = next;
                                }
                            }
                        }
                    }
                }
                vfVarArr[2] = next;
            }
            for (i = 0; i < length; i++) {
                if (vfVarArr[i] != null) {
                    return new Pair<>(vfVarArr[i], Integer.valueOf(f38835dt[i]));
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m40657a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f38838a) {
            try {
                Iterator<vf> it = this.f38838a.iterator();
                while (it.hasNext() && jCurrentTimeMillis - it.next().f38841i > C4598c.f12292a) {
                    it.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private vf m40658t(String str) {
        try {
            PackageManager packageManager = C7321l.getContext().getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return new vf(str, packageInfo.versionCode, packageInfo.versionName, (String) packageManager.getApplicationLabel(packageInfo.applicationInfo), System.currentTimeMillis());
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m40660vf(String str, String str2) {
        String[] strArrSplit;
        String[] strArrSplit2;
        boolean z;
        try {
            strArrSplit = str.split("\\.");
            strArrSplit2 = str2.split("\\.");
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        if (strArrSplit.length != 0 && strArrSplit2.length != 0) {
            int i = 0;
            int i2 = 0;
            for (String str3 : strArrSplit) {
                String[] strArr = f38836t;
                int length = strArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        z = false;
                        break;
                    }
                    String str4 = strArr[i3];
                    if (str4.equals(str3)) {
                        if (i < strArrSplit2.length && str4.equals(strArrSplit2[i])) {
                            i++;
                        }
                        z = true;
                    } else {
                        i3++;
                    }
                }
                if (!z) {
                    int i4 = i2;
                    int i5 = i;
                    while (i < strArrSplit2.length) {
                        if (str3.equals(strArrSplit2[i])) {
                            if (i == i5) {
                                i5++;
                            }
                            i4++;
                            if (i4 >= 2) {
                                return true;
                            }
                        }
                        i++;
                    }
                    i = i5;
                    i2 = i4;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: com.byazt.kx.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final int f38839a;

        /* JADX INFO: renamed from: dt */
        public final String f38840dt;

        /* JADX INFO: renamed from: i */
        public final long f38841i;

        /* JADX INFO: renamed from: t */
        public final String f38842t;

        /* JADX INFO: renamed from: vf */
        public final String f38843vf;

        private vf(String str, int i, String str2, String str3, long j) {
            this.f38843vf = str;
            this.f38839a = i;
            this.f38842t = str2 != null ? str2.toLowerCase() : null;
            this.f38840dt = str3 != null ? str3.toLowerCase() : null;
            this.f38841i = j;
        }
    }
}
