package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.amap.api.col.3l.bb */
/* JADX INFO: compiled from: OfflineMapDataVerify.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3834bb extends Thread {

    /* JADX INFO: renamed from: a */
    public Context f6032a;

    /* JADX INFO: renamed from: b */
    public C3846bn f6033b;

    public C3834bb(Context context) {
        this.f6032a = context;
        this.f6033b = C3846bn.m3561a(context);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            m3490a();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3841bi m3487a(File file) throws Throwable {
        String strM3945a = C3908dx.m3945a(file);
        C3841bi c3841bi = new C3841bi();
        c3841bi.m3541b(strM3945a);
        return c3841bi;
    }

    /* JADX INFO: renamed from: a */
    public final void m3490a() {
        C3841bi c3841biM3489a;
        String strM3620b;
        int iIndexOf;
        boolean z;
        String strM3620b2;
        int iIndexOf2;
        String strM3620b3;
        int iIndexOf3;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<C3841bi> arrayListM3566a = this.f6033b.m3566a();
        m3491a(arrayList, "vmap/");
        m3491a(arrayList, "map/");
        m3493b(arrayList, "map/");
        ArrayList<String> arrayListM3492b = m3492b();
        for (C3841bi c3841bi : arrayListM3566a) {
            if (c3841bi != null && c3841bi.m3548c() != null) {
                int i = c3841bi.f6069l;
                if (i == 4 || i == 7) {
                    boolean zContains = arrayList.contains(c3841bi.m3555h());
                    if (!zContains && (strM3620b = C3854bv.m3620b(c3841bi.m3553f())) != null && (iIndexOf = arrayList.indexOf(strM3620b)) != -1) {
                        arrayList.set(iIndexOf, c3841bi.m3555h());
                    } else if (!zContains) {
                        this.f6033b.m3571b(c3841bi);
                    }
                } else if (i == 0 || i == 1) {
                    z = arrayListM3492b.contains(c3841bi.m3552e()) || arrayListM3492b.contains(c3841bi.m3555h());
                    if (!z && (strM3620b2 = C3854bv.m3620b(c3841bi.m3553f())) != null && (iIndexOf2 = arrayListM3492b.indexOf(strM3620b2)) != -1) {
                        arrayListM3492b.set(iIndexOf2, c3841bi.m3555h());
                    } else if (!z) {
                        this.f6033b.m3571b(c3841bi);
                    }
                } else if (i == 3 && c3841bi.m3554g() != 0) {
                    z = arrayListM3492b.contains(c3841bi.m3552e()) || arrayListM3492b.contains(c3841bi.m3555h());
                    if (!z && (strM3620b3 = C3854bv.m3620b(c3841bi.m3553f())) != null && (iIndexOf3 = arrayListM3492b.indexOf(strM3620b3)) != -1) {
                        arrayListM3492b.set(iIndexOf3, c3841bi.m3555h());
                    } else if (!z) {
                        this.f6033b.m3571b(c3841bi);
                    }
                }
            }
        }
        for (String str : arrayList) {
            if (!m3488a(str, arrayListM3566a) && (c3841biM3489a = m3489a(str)) != null) {
                this.f6033b.m3567a(c3841biM3489a);
            }
        }
        C3830ay c3830ayM3430a = C3830ay.m3430a(this.f6032a);
        if (c3830ayM3430a != null) {
            c3830ayM3430a.m3446b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final C3841bi m3489a(String str) throws Throwable {
        if (str.equals("quanguo")) {
            str = "quanguogaiyaotu";
        }
        C3830ay c3830ayM3430a = C3830ay.m3430a(this.f6032a);
        C3841bi c3841biM3487a = null;
        if (c3830ayM3430a != null) {
            String strM3461g = c3830ayM3430a.m3461g(str);
            File[] fileArrListFiles = new File(C3908dx.m3980c(this.f6032a)).listFiles();
            if (fileArrListFiles == null) {
                return null;
            }
            for (File file : fileArrListFiles) {
                if ((file.getName().contains(strM3461g) || file.getName().contains(str)) && file.getName().endsWith(".zip.tmp.dt")) {
                    c3841biM3487a = m3487a(file);
                    if (c3841biM3487a.m3548c() != null) {
                        return c3841biM3487a;
                    }
                }
            }
        }
        return c3841biM3487a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3488a(String str, ArrayList<C3841bi> arrayList) {
        Iterator<C3841bi> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().m3555h())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m3491a(ArrayList<String> arrayList, String str) {
        File[] fileArrListFiles;
        String name;
        int iLastIndexOf;
        File file = new File(C3908dx.m3972b(this.f6032a) + str);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.getName().endsWith(".dat") && (iLastIndexOf = (name = file2.getName()).lastIndexOf(46)) >= 0 && iLastIndexOf < name.length()) {
                    String strSubstring = name.substring(0, iLastIndexOf);
                    if (!arrayList.contains(strSubstring)) {
                        arrayList.add(strSubstring);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3493b(ArrayList<String> arrayList, String str) {
        File[] fileArrListFiles;
        String[] list;
        File file = new File(C3908dx.m3944a(this.f6032a) + str);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    if (!TextUtils.isEmpty(name) && (list = file2.list()) != null && list.length > 0 && !arrayList.contains(name)) {
                        if (!name.equals("a0")) {
                            boolean z = false;
                            boolean z2 = false;
                            for (String str2 : list) {
                                if ("m1.ans".equals(str2)) {
                                    z = true;
                                }
                                if ("m3.ans".equals(str2)) {
                                    z2 = true;
                                }
                            }
                            if (z && z2) {
                                arrayList.add(name);
                                break;
                                break;
                            }
                        } else {
                            for (String str3 : list) {
                                if ("m1.ans".equals(str3)) {
                                    arrayList.add(name);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<String> m3492b() {
        File[] fileArrListFiles;
        String name;
        int iLastIndexOf;
        ArrayList<String> arrayList = new ArrayList<>();
        File file = new File(C3908dx.m3980c(this.f6032a));
        if (!file.exists() || (fileArrListFiles = file.listFiles()) == null) {
            return arrayList;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(".zip") && (iLastIndexOf = (name = file2.getName()).lastIndexOf(46)) >= 0 && iLastIndexOf < name.length()) {
                arrayList.add(name.substring(0, iLastIndexOf));
            }
        }
        return arrayList;
    }
}
