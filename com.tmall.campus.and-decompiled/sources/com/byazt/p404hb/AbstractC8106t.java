package com.byazt.p404hb;

import android.text.TextUtils;
import android.util.Pair;
import com.byazt.p397gs.C8057vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8827r;
import com.byazt.p505ln.C8832w;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.C10336a;
import com.byazt.p809zf.C11065a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.hb.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 92, 15})
public abstract class AbstractC8106t {
    /* JADX INFO: renamed from: vf */
    public abstract File mo36412vf();

    /* JADX INFO: renamed from: vf */
    public boolean m36449vf(Map<String, C8057vf> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            C8057vf c8057vf = map.get(it.next());
            if (c8057vf != null && !m36448vf(c8057vf.getResources())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36448vf(List<C8057vf.vf> list) {
        if (list == null || list.size() <= 0 || mo36412vf() == null) {
            return false;
        }
        for (C8057vf.vf vfVar : list) {
            String strM41168a = C8832w.m41168a(vfVar.m36100vf());
            if (TextUtils.isEmpty(strM41168a)) {
                return false;
            }
            File file = new File(mo36412vf(), strM41168a);
            String strM41169vf = C8832w.m41169vf(file);
            if (!file.exists() || !file.isFile() || vfVar.m36097a() == null || !vfVar.m36097a().equals(strM41169vf)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36446vf(C8057vf.a aVar) {
        if (aVar == null || mo36412vf() == null) {
            return false;
        }
        List<Pair<String, String>> listM36092a = aVar.m36092a();
        if (listM36092a == null || listM36092a.size() <= 0) {
            return true;
        }
        Iterator<Pair<String, String>> it = listM36092a.iterator();
        while (it.hasNext()) {
            File file = new File(mo36412vf(), (String) it.next().first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public List<C8057vf.vf> m36444vf(C8057vf c8057vf, C8057vf c8057vf2) {
        Map<String, C8057vf> mapM36086vf = c8057vf.m36086vf();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (mapM36086vf.size() == 0) {
            if (c8057vf2 != null && c8057vf2.m36086vf().size() != 0) {
                Map<String, C8057vf> mapM36086vf2 = c8057vf2.m36086vf();
                Iterator<String> it = mapM36086vf2.keySet().iterator();
                while (it.hasNext()) {
                    C8057vf c8057vf3 = mapM36086vf2.get(it.next());
                    if (c8057vf3 != null) {
                        arrayList.addAll(c8057vf3.getResources());
                    }
                }
            }
        } else if (c8057vf2 == null || c8057vf2.m36086vf().size() == 0) {
            if (mapM36086vf.size() != 0) {
                Iterator<String> it2 = mapM36086vf.keySet().iterator();
                while (it2.hasNext()) {
                    C8057vf c8057vf4 = mapM36086vf.get(it2.next());
                    if (c8057vf4 != null) {
                        arrayList2.addAll(c8057vf4.getResources());
                    }
                }
            }
        } else {
            Map<String, C8057vf> mapM36086vf3 = c8057vf2.m36086vf();
            for (String str : mapM36086vf.keySet()) {
                C8057vf c8057vf5 = mapM36086vf.get(str);
                C8057vf c8057vf6 = mapM36086vf3.get(str);
                if (c8057vf6 == null && c8057vf5 != null) {
                    arrayList2.addAll(c8057vf5.getResources());
                } else if (c8057vf5 == null && c8057vf6 != null) {
                    arrayList.addAll(c8057vf6.getResources());
                } else if (c8057vf5 != null) {
                    for (C8057vf.vf vfVar : c8057vf5.getResources()) {
                        if (vfVar != null && !c8057vf6.getResources().contains(vfVar) && vfVar.m36097a() != null && vfVar.m36100vf() != null) {
                            arrayList2.add(vfVar);
                        }
                    }
                    for (C8057vf.vf vfVar2 : c8057vf6.getResources()) {
                        if (vfVar2 != null && !c8057vf5.getResources().contains(vfVar2)) {
                            arrayList.add(vfVar2);
                        }
                    }
                }
            }
        }
        if (m36439vf(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m36439vf(List<C8057vf.vf> list, List<C8057vf.vf> list2) {
        for (C8057vf.vf vfVar : list) {
            String strM36100vf = vfVar.m36100vf();
            String strM41168a = C8832w.m41168a(strM36100vf);
            File file = new File(mo36412vf(), strM41168a);
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
            C10336a c10336aMo44660dt = C9914vf.m47892vf().m47896t().mo44660dt();
            c10336aMo44660dt.m50510vf(strM36100vf);
            c10336aMo44660dt.m50501vf(mo36412vf().getAbsolutePath(), strM41168a);
            C11065a c11065aMo50499vf = c10336aMo44660dt.mo50499vf();
            list2.add(vfVar);
            if (c11065aMo50499vf == null || !c11065aMo50499vf.m53977g() || c11065aMo50499vf.m53987y() == null || !c11065aMo50499vf.m53987y().exists()) {
                m36443t(list2);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public List<C8057vf.vf> m36441a(C8057vf c8057vf, C8057vf c8057vf2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (c8057vf2 == null || c8057vf2.getResources().isEmpty()) {
            arrayList2.addAll(c8057vf.getResources());
        } else if (c8057vf.getResources().isEmpty()) {
            arrayList.addAll(c8057vf2.getResources());
        } else {
            for (C8057vf.vf vfVar : c8057vf.getResources()) {
                if (!c8057vf2.getResources().contains(vfVar) && vfVar != null && vfVar.m36100vf() != null && vfVar.m36097a() != null) {
                    arrayList2.add(vfVar);
                }
            }
            for (C8057vf.vf vfVar2 : c8057vf2.getResources()) {
                if (!c8057vf.getResources().contains(vfVar2)) {
                    arrayList.add(vfVar2);
                }
            }
        }
        if (m36439vf(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m36442a(List<C8057vf.vf> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C8057vf.vf> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(mo36412vf(), C8832w.m41168a(it.next().m36100vf()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m36447vf(String str) {
        String strM41168a = C8832w.m41168a(str);
        File file = new File(mo36412vf().getAbsoluteFile(), strM41168a + ".zip");
        C10336a c10336aMo44660dt = C9914vf.m47892vf().m47896t().mo44660dt();
        c10336aMo44660dt.m50510vf(str);
        c10336aMo44660dt.m50501vf(file.getParent(), file.getName());
        C11065a c11065aMo50499vf = c10336aMo44660dt.mo50499vf();
        if (c11065aMo50499vf.m53977g() && c11065aMo50499vf.m53987y() != null && c11065aMo50499vf.m53987y().exists()) {
            File fileM53987y = c11065aMo50499vf.m53987y();
            try {
                C8827r.m41145vf(fileM53987y.getAbsolutePath(), file.getParent());
                if (!fileM53987y.exists()) {
                    return true;
                }
                fileM53987y.delete();
                return true;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public void m36445vf(int i) {
        if (C9914vf.m47892vf().m47894dt() != null) {
            C9914vf.m47892vf().m47894dt().mo44674vf(i);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m36443t(List<C8057vf.vf> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C8057vf.vf> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(mo36412vf(), C8832w.m41168a(it.next().m36100vf()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m36436vf(File file, C8057vf c8057vf, String str) {
        FileOutputStream fileOutputStream;
        if (c8057vf == null) {
            return;
        }
        String strMo32182y = c8057vf.mo32182y();
        if (TextUtils.isEmpty(strMo32182y)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + ".tmp");
        if (file3.exists()) {
            file3.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file3);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(strMo32182y.getBytes(SymbolExpUtil.CHARSET_UTF8));
            if (file2.exists()) {
                file2.delete();
            }
            file3.renameTo(file2);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                C8826qa.m41128t("PlayComponentEngineCacheManager", "version save error3", th);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
            } catch (Throwable th3) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m36435t(C8057vf c8057vf, C8057vf c8057vf2) {
        if (c8057vf != null) {
            try {
                if (!TextUtils.isEmpty(c8057vf.m36084t())) {
                    if (c8057vf2 == null) {
                        return false;
                    }
                    if (m36438vf(c8057vf.m36084t(), c8057vf2.m36084t())) {
                        return true;
                    }
                    Map<String, C8057vf> mapM36086vf = c8057vf.m36086vf();
                    Map<String, C8057vf> mapM36086vf2 = c8057vf2.m36086vf();
                    if (mapM36086vf.isEmpty()) {
                        return !mapM36086vf2.isEmpty();
                    }
                    if (mapM36086vf2.isEmpty()) {
                        return false;
                    }
                    return m36440vf(mapM36086vf, mapM36086vf2);
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36440vf(Map<String, C8057vf> map, Map<String, C8057vf> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            C8057vf c8057vf = map.get(str);
            if (c8057vf == null) {
                return true;
            }
            C8057vf c8057vf2 = map2.get(str);
            if (c8057vf2 == null) {
                return false;
            }
            if (m36438vf(c8057vf.m36084t(), c8057vf2.m36084t())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return false;
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m36438vf(String str, String str2) {
        String[] strArrSplit = str2.split("\\.");
        String[] strArrSplit2 = str.split("\\.");
        int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
        int i = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            int length = strArrSplit[i].length() - strArrSplit2[i].length();
            if (length == 0) {
                int iCompareTo = strArrSplit[i].compareTo(strArrSplit2[i]);
                if (iCompareTo > 0) {
                    return true;
                }
                if (iCompareTo < 0) {
                    return false;
                }
                if (i == iMin - 1) {
                    return strArrSplit.length > strArrSplit2.length;
                }
                i++;
            } else if (length > 0) {
                return true;
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public static boolean m36437vf(C8057vf c8057vf, String str) {
        if (c8057vf == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(c8057vf.m36084t())) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return m36438vf(c8057vf.m36084t(), str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m36434a(File file, C8057vf c8057vf, String str) {
        if (c8057vf == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (c8057vf.getResources() != null) {
            Iterator<C8057vf.vf> it = c8057vf.getResources().iterator();
            while (it.hasNext()) {
                try {
                    new File(file, C8832w.m41168a(it.next().m36100vf())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
