package com.p1265qm.advlib.trdparty.identifier.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.c */
/* JADX INFO: loaded from: classes6.dex */
public class C17357c {

    /* JADX INFO: renamed from: a */
    private static volatile C17357c f64501a;

    /* JADX INFO: renamed from: b */
    private String f64502b;

    /* JADX INFO: renamed from: c */
    private String f64503c;

    /* JADX INFO: renamed from: d */
    private String f64504d;

    /* JADX INFO: renamed from: e */
    private String f64505e;

    /* JADX INFO: renamed from: f */
    private String f64506f;

    /* JADX INFO: renamed from: g */
    private String f64507g;

    /* JADX INFO: renamed from: h */
    private StringBuilder f64508h;

    /* JADX INFO: renamed from: i */
    private String f64509i = "";

    /* JADX INFO: renamed from: j */
    private List<PackageInfo> f64510j;

    public C17357c(Context context) {
        if (C17346c.m75782p().isAppList()) {
            try {
                context.getPackageManager();
                if (this.f64510j == null && C17346c.m75778l() != null) {
                    this.f64510j = C17346c.m75778l().getPackageInfoList();
                }
                List<PackageInfo> list = this.f64510j;
                if (list != null && list.size() != 0) {
                    m75963b(context);
                }
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17357c m75960a(Context context) {
        if (f64501a == null) {
            synchronized (C17357c.class) {
                try {
                    if (f64501a == null) {
                        f64501a = new C17357c(context);
                    }
                } finally {
                }
            }
        }
        return f64501a;
    }

    /* JADX INFO: renamed from: b */
    public void m75963b(Context context) {
        String[] strArr;
        StringBuilder sb;
        int i;
        boolean z;
        if (C17346c.m75782p().isAppList()) {
            ArrayList arrayList = new ArrayList(160);
            this.f64508h = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            String[] strArrSplit = null;
            this.f64503c = null;
            this.f64504d = null;
            this.f64505e = null;
            this.f64506f = null;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                strArrSplit = C17350a.m75825o().split(SymbolExpUtil.SYMBOL_COMMA);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
            long j = 0;
            int i2 = 0;
            boolean z2 = false;
            int i3 = 0;
            int i4 = 0;
            while (i2 < this.f64510j.size()) {
                PackageInfo packageInfo = this.f64510j.get(i2);
                if (strArrSplit == null || strArrSplit.length <= 0) {
                    strArr = strArrSplit;
                } else {
                    int length = strArrSplit.length;
                    int i5 = 0;
                    while (i5 < length) {
                        int i6 = length;
                        String str = strArrSplit[i5];
                        String[] strArr2 = strArrSplit;
                        if (packageInfo.packageName.equals(str)) {
                            StringBuilder sb3 = this.f64508h;
                            if (sb3 != null) {
                                if (sb3.length() > 0) {
                                    StringBuilder sb4 = this.f64508h;
                                    sb4.append(SymbolExpUtil.SYMBOL_COMMA);
                                    sb4.append(str);
                                } else {
                                    this.f64508h.append(str);
                                }
                            }
                            z2 = true;
                        }
                        i5++;
                        length = i6;
                        strArrSplit = strArr2;
                    }
                    strArr = strArrSplit;
                    sb2.append(packageInfo.packageName);
                    if (i2 != this.f64510j.size() - 1) {
                        sb2.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                }
                if (TextUtils.isEmpty(packageInfo.packageName)) {
                    sb = sb2;
                    i = i2;
                    z = z2;
                } else if ((packageInfo.applicationInfo.flags & 1) == 0) {
                    if (context.getPackageName().equals(packageInfo.packageName)) {
                        sb = sb2;
                        i = i2;
                        z = z2;
                        this.f64503c = String.valueOf(packageInfo.firstInstallTime);
                        this.f64504d = String.valueOf(packageInfo.lastUpdateTime);
                    } else {
                        sb = sb2;
                        long j2 = packageInfo.firstInstallTime;
                        i = i2;
                        z = z2;
                        long j3 = packageInfo.lastUpdateTime;
                        if (j2 != j3 && j < j3) {
                            this.f64505e = packageInfo.packageName + SymbolExpUtil.SYMBOL_COMMA + packageInfo.firstInstallTime + SymbolExpUtil.SYMBOL_COMMA + packageInfo.lastUpdateTime;
                            j = j3;
                        }
                        long j4 = packageInfo.firstInstallTime;
                        long j5 = packageInfo.lastUpdateTime;
                        if (j4 != j5 && jCurrentTimeMillis > j5) {
                            this.f64506f = packageInfo.packageName + SymbolExpUtil.SYMBOL_COMMA + packageInfo.firstInstallTime + SymbolExpUtil.SYMBOL_COMMA + packageInfo.lastUpdateTime;
                            jCurrentTimeMillis = j5;
                        }
                    }
                    arrayList.add(packageInfo.packageName);
                    i3++;
                } else {
                    sb = sb2;
                    i = i2;
                    z = z2;
                    i4++;
                }
                i2 = i + 1;
                sb2 = sb;
                z2 = z;
                strArrSplit = strArr;
            }
            StringBuilder sb5 = sb2;
            if (z2) {
                this.f64507g = sb5.toString();
            } else {
                this.f64507g = "";
            }
            this.f64502b = i3 + SymbolExpUtil.SYMBOL_COMMA + i4;
            if (arrayList.isEmpty()) {
                return;
            }
            Collections.sort(arrayList);
            StringBuilder sb6 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
            }
            this.f64509i = C17369o.m76039a(sb6.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public String m75964c() {
        return this.f64509i;
    }

    /* JADX INFO: renamed from: d */
    public String m75965d() {
        StringBuilder sb = this.f64508h;
        return sb == null ? "" : sb.toString();
    }

    /* JADX INFO: renamed from: e */
    public String m75966e() {
        return this.f64506f;
    }

    /* JADX INFO: renamed from: f */
    public String m75967f() {
        return this.f64505e;
    }

    /* JADX INFO: renamed from: g */
    public String m75968g() {
        return this.f64503c;
    }

    /* JADX INFO: renamed from: h */
    public String m75969h() {
        return this.f64504d;
    }

    /* JADX INFO: renamed from: i */
    public List<PackageInfo> m75970i() {
        return this.f64510j;
    }

    /* JADX INFO: renamed from: a */
    public String m75961a() {
        return this.f64502b;
    }

    /* JADX INFO: renamed from: b */
    public String m75962b() {
        return this.f64507g;
    }
}
