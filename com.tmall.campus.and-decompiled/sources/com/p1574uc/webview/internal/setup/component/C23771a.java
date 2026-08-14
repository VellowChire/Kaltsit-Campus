package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.p1574uc.webview.base.C23695h;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.base.p1576io.PathUtils;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.InterfaceC23777g;
import java.io.File;
import java.io.FilenameFilter;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23771a {

    /* JADX INFO: renamed from: a */
    private static final String f74382a;

    static {
        StringBuilder sb = new StringBuilder("U4BaseCache0");
        sb.append(EnvInfo.is64Bit() ? "Arm64" : "Arm32");
        f74382a = sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m81854a(C23776f c23776f) {
        return new File(PathUtils.m81615h(EnvInfo.getContext()), f74382a + "-" + c23776f.f74440i + "-" + c23776f.f74441j).getAbsolutePath();
    }

    /* JADX INFO: renamed from: b */
    private static C23776f m81856b(InterfaceC23777g.a aVar) {
        File[] fileArrListFiles;
        File fileM81615h = PathUtils.m81615h(EnvInfo.getContext());
        if (!fileM81615h.exists() || !fileM81615h.isDirectory() || (fileArrListFiles = fileM81615h.listFiles(new FilenameFilter() { // from class: com.uc.webview.internal.setup.component.a.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.startsWith("U4BaseCache0");
            }
        })) == null || fileArrListFiles.length == 0) {
            return null;
        }
        String str = f74382a;
        String strM81573a = C23695h.m81573a(str, "");
        if (!TextUtils.isEmpty(strM81573a)) {
            File file = new File(fileM81615h, strM81573a);
            if (!file.exists()) {
                aVar.mo81871a(-277, new C23774d.d(strM81573a));
            } else if (file.isDirectory() && !m81857b(file).exists()) {
                aVar.mo81871a(-278, new C23774d.d(strM81573a));
            }
            try {
                C23695h.m81572a().mo81589a(str, "").mo81591a();
            } catch (Throwable unused) {
            }
            strM81573a = null;
        }
        for (File file2 : fileArrListFiles) {
            try {
                if (TextUtils.isEmpty(strM81573a) || !strM81573a.equals(file2.getName())) {
                    C23778h.m81924a("U4BaseCache0", "Delete %s", file2.getName());
                    if (file2.isDirectory()) {
                        C23700d.m81637a("U4Patch", file2);
                    } else {
                        file2.delete();
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (TextUtils.isEmpty(strM81573a)) {
            return null;
        }
        File file3 = new File(fileM81615h, strM81573a);
        C23776f c23776f = new C23776f(strM81573a);
        c23776f.f74434c = file3;
        return c23776f;
    }

    /* JADX INFO: renamed from: a */
    public static C23784n m81853a(InterfaceC23777g.a aVar) {
        C23776f c23776fM81856b = m81856b(aVar);
        if (c23776fM81856b == null) {
            return null;
        }
        return new C23784n(new C23786p(f74382a, 99), c23776fM81856b, false, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m81855a(File file) {
        try {
            C23695h.m81572a().mo81589a(f74382a, file.getName()).mo81591a();
            if (file.isDirectory()) {
                m81857b(file).createNewFile();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private static File m81857b(File file) {
        return new File(file, Long.toString(C23795y.m82056a(file)));
    }
}
