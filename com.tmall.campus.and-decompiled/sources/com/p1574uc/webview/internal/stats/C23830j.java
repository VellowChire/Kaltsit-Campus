package com.p1574uc.webview.internal.stats;

import android.text.TextUtils;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.p1576io.C23697a;
import com.p1574uc.webview.base.p1576io.C23697a.d;
import com.p1574uc.webview.base.p1576io.C23700d;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.j */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23830j {

    /* JADX INFO: renamed from: a */
    private static final String f74872a = "j";

    /* JADX INFO: renamed from: b */
    private final File f74873b;

    /* JADX INFO: renamed from: c */
    private final long f74874c;

    /* JADX INFO: renamed from: d */
    private final C23697a.a f74875d;

    public C23830j(File file) {
        this(file, (byte) 0);
    }

    private C23830j(File file, byte b) {
        this.f74873b = file;
        this.f74874c = LongCompanionObject.MAX_VALUE;
        this.f74875d = new C23697a.b();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized List<C23824d> m82369a() {
        List<C23824d> listM82367b;
        listM82367b = m82367b();
        C23700d.m81649c(f74872a + "-cl", this.f74873b);
        return listM82367b;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m82370a(List<C23824d> list) {
        C23697a c23697aM82368c;
        Map<String, String> map;
        if (list.isEmpty()) {
            Log.m81514b();
            return;
        }
        long length = 0;
        try {
            c23697aM82368c = m82368c();
            try {
                for (C23824d c23824d : list) {
                    if (!TextUtils.isEmpty(c23824d.f74840a) && (map = c23824d.f74841b) != null && !map.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(c23824d.f74840a);
                        for (Map.Entry<String, String> entry : c23824d.f74841b.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                                sb.append("`");
                                sb.append(key);
                                sb.append("`");
                                sb.append(value);
                            }
                        }
                        String string = sb.toString();
                        length += (long) string.length();
                        "write line:".concat(string);
                        Log.m81514b();
                        if (c23697aM82368c.f74089c == null) {
                            c23697aM82368c.f74089c = c23697aM82368c.new d(c23697aM82368c.f74087a, true);
                        }
                        C23697a.d dVar = c23697aM82368c.f74089c;
                        C23697a.a aVar = c23697aM82368c.f74088b;
                        if (aVar != null) {
                            string = aVar.mo81623a(string);
                        }
                        dVar.m81626a(string);
                    }
                }
            } catch (Throwable th) {
                th = th;
                try {
                    Log.m81522w(f74872a, "save failed", th);
                    if (c23697aM82368c != null) {
                    }
                    Log.m81515d(f74872a, "save size:" + length + ", total:" + this.f74873b.length());
                } catch (Throwable th2) {
                    if (c23697aM82368c != null) {
                        c23697aM82368c.m81622d();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            c23697aM82368c = null;
        }
        c23697aM82368c.m81622d();
        Log.m81515d(f74872a, "save size:" + length + ", total:" + this.f74873b.length());
    }

    /* JADX INFO: renamed from: b */
    private List<C23824d> m82367b() {
        Throwable th;
        ArrayList arrayList;
        C23697a c23697aM82368c;
        C23697a c23697a = null;
        try {
            c23697aM82368c = m82368c();
            try {
            } catch (Throwable th2) {
                arrayList = null;
                c23697a = c23697aM82368c;
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            arrayList = null;
        }
        if (!c23697aM82368c.m81619a()) {
            c23697aM82368c.m81620b();
            Log.m81514b();
            c23697aM82368c.m81622d();
            return null;
        }
        arrayList = new ArrayList();
        while (true) {
            try {
                String strM81621c = c23697aM82368c.m81621c();
                if (strM81621c == null) {
                    break;
                }
                String[] strArrSplit = strM81621c.trim().split("`");
                if (strArrSplit != null && strArrSplit.length >= 3) {
                    int i = 1;
                    if (strArrSplit.length % 2 == 1) {
                        String str = strArrSplit[0];
                        HashMap map = new HashMap();
                        do {
                            String str2 = strArrSplit[i];
                            String str3 = strArrSplit[i + 1];
                            i += 2;
                            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                                map.put(str2, str3);
                            }
                        } while (i < strArrSplit.length);
                        if (!map.isEmpty()) {
                            arrayList.add(new C23824d(str, map));
                        }
                    }
                }
                Log.m81521w(f74872a, "load error line data:".concat(strM81621c));
            } catch (Throwable th4) {
                th = th4;
                c23697a = c23697aM82368c;
                try {
                    Log.m81522w(f74872a, "load failed", th);
                } finally {
                    if (c23697a != null) {
                        c23697a.m81622d();
                    }
                }
            }
        }
        c23697aM82368c.m81622d();
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private C23697a m82368c() {
        return new C23697a(this.f74873b, this.f74874c, this.f74875d);
    }
}
