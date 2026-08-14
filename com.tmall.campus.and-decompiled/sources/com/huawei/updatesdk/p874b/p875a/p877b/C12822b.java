package com.huawei.updatesdk.p874b.p875a.p877b;

import android.content.pm.PackageInfo;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12803g;
import com.huawei.updatesdk.p874b.p875a.p877b.C12821a;
import com.huawei.updatesdk.p874b.p875a.p877b.C12823c;
import java.io.File;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.a.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12822b {

    /* JADX INFO: renamed from: b */
    private static C12822b f54027b;

    /* JADX INFO: renamed from: a */
    private final Map<String, C12821a> f54028a = new HashMap();

    private C12822b() {
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C12822b m57784a() {
        try {
            if (f54027b == null) {
                f54027b = new C12822b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54027b;
    }

    /* JADX INFO: renamed from: a */
    private static void m57785a(C12821a c12821a) {
        m57784a().f54028a.put(c12821a.m57781c(), c12821a);
    }

    /* JADX INFO: renamed from: b */
    private static ArrayList<String> m57786b(PackageInfo packageInfo) {
        ArraySet<String> arraySet;
        C12821a c12821a = new C12821a();
        c12821a.m57779a(packageInfo.packageName);
        File file = new File(packageInfo.applicationInfo.sourceDir);
        if (!file.exists()) {
            return null;
        }
        c12821a.m57777a(file.lastModified());
        C12823c.a aVarM57788a = C12823c.m57788a(file);
        ArrayMap<String, ArraySet<PublicKey>> arrayMap = aVarM57788a.f54029a;
        if (arrayMap == null || arrayMap.isEmpty() || (arraySet = aVarM57788a.f54030b) == null || arraySet.isEmpty()) {
            m57785a(c12821a);
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, ArraySet<PublicKey>> entry : aVarM57788a.f54029a.entrySet()) {
            if (aVarM57788a.f54030b.contains(entry.getKey())) {
                Iterator<PublicKey> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(AbstractC12803g.m57663a(it.next().getEncoded()));
                }
            }
        }
        C12821a.a aVar = new C12821a.a();
        aVar.m57783a(arrayList);
        c12821a.m57778a(aVar);
        m57785a(c12821a);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public List<String> m57787a(PackageInfo packageInfo) {
        String str;
        if (packageInfo == null || (str = packageInfo.applicationInfo.sourceDir) == null) {
            return null;
        }
        long jLastModified = new File(str).lastModified();
        C12821a c12821a = m57784a().f54028a.get(packageInfo.packageName);
        if (c12821a == null || c12821a.m57780b() != jLastModified) {
            return m57786b(packageInfo);
        }
        if (c12821a.m57776a() == null) {
            return null;
        }
        return c12821a.m57776a().m57782a();
    }
}
