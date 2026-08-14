package com.smartdigimkt.p1300c;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p120g.C4598c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.c.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C17583u {

    /* JADX INFO: renamed from: g */
    public static volatile C17583u f65231g;

    /* JADX INFO: renamed from: e */
    public Context f65236e;

    /* JADX INFO: renamed from: a */
    public final ArrayList f65232a = new ArrayList(Collections.singletonList("1"));

    /* JADX INFO: renamed from: d */
    public final HashMap f65235d = new HashMap();

    /* JADX INFO: renamed from: f */
    public final ArrayList f65237f = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f65233b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f65234c = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m76553a(C17583u c17583u, ArrayList arrayList) {
        File file;
        File fileM76524a;
        c17583u.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (c17583u.f65236e == null) {
                return;
            }
            arrayList.size();
            HashMap map = new HashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C17579q c17579q = (C17579q) it.next();
                String str = c17579q.f65221f;
                Context context = c17583u.f65236e;
                String str2 = c17579q.f65216a;
                try {
                    fileM76524a = AbstractC17572j.m76524a(context, str);
                } catch (Throwable unused) {
                }
                if (fileM76524a != null) {
                    file = new File(fileM76524a.getAbsolutePath(), str2 + ".jar");
                    if (!file.exists()) {
                        file = null;
                    }
                }
                if (file != null) {
                    file.getName();
                }
                if (file != null) {
                    c17583u.f65235d.put(str, file);
                    if (c17579q.f65222g == 2) {
                        try {
                            if (Build.VERSION.SDK_INT >= 34) {
                                file.setReadOnly();
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        map.put(str, file);
                    }
                    AbstractC17572j.m76526a(c17583u.f65236e, String.valueOf(str), file);
                }
            }
            Objects.toString(c17583u.f65235d);
            map.toString();
            if (map.isEmpty()) {
                AbstractC19029h.m77936a("0", "1", m76552a(c17583u.f65235d), "2", "", jElapsedRealtime);
                return;
            }
            ClassLoader classLoader = c17583u.f65236e.getClassLoader();
            try {
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                if (contextClassLoader != null && contextClassLoader != classLoader) {
                    classLoader.hashCode();
                    contextClassLoader.hashCode();
                    classLoader = contextClassLoader;
                }
            } catch (Throwable unused2) {
            }
            try {
                m76554a(classLoader, new ArrayList(map.values()), c17583u.f65236e.getCacheDir());
                AbstractC19029h.m77936a("0", "0", m76552a(map), "1", "", jElapsedRealtime);
                c17583u.f65234c.set(true);
                c17583u.m76558b();
            } catch (Throwable th2) {
                AbstractC19029h.m77936a("0", "0", m76552a(map), "2", Log.getStackTraceString(th2), jElapsedRealtime);
                Log.getStackTraceString(th2);
            }
        } catch (Throwable th3) {
            AbstractC19029h.m77936a("0", "2", m76552a(c17583u.f65235d), "2", th3.getMessage(), jElapsedRealtime);
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76558b() {
        try {
            synchronized (this.f65237f) {
                try {
                    if (!this.f65237f.isEmpty()) {
                        for (int i = 0; i < this.f65237f.size(); i++) {
                            C17564b c17564b = (C17564b) this.f65237f.get(i);
                            if (c17564b != null) {
                                C17570h c17570h = c17564b.f65179a.f65181b;
                                String str = c17570h.f65191a;
                                c17570h.f65195e.set(true);
                                RunnableC17565c runnableC17565c = c17564b.f65179a;
                                runnableC17565c.f65181b.m76521a(runnableC17565c.f65180a);
                            }
                        }
                        this.f65237f.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m76555b(HashMap map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry entry : map.entrySet()) {
                        File file = (File) entry.getValue();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("cli_ver", file.getName().replaceAll(".jar", ""));
                            jSONObject2.put("adx_ver", "UA_6.5.68");
                            jSONArray.put(jSONObject2);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("pg_items", jSONArray);
                    }
                    return jSONObject.toString();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static C17583u m76551a() {
        if (f65231g == null) {
            synchronized (C17583u.class) {
                try {
                    if (f65231g == null) {
                        f65231g = new C17583u();
                    }
                } finally {
                }
            }
        }
        return f65231g;
    }

    /* JADX INFO: renamed from: a */
    public final void m76557a(C17564b c17564b) {
        if (this.f65234c.get()) {
            C17570h c17570h = c17564b.f65179a.f65181b;
            String str = c17570h.f65191a;
            c17570h.f65195e.set(true);
            RunnableC17565c runnableC17565c = c17564b.f65179a;
            runnableC17565c.f65181b.m76521a(runnableC17565c.f65180a);
            return;
        }
        synchronized (this.f65237f) {
            try {
                if (!this.f65237f.contains(c17564b)) {
                    this.f65237f.add(c17564b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76556a(Context context) {
        if (this.f65233b.get()) {
            return;
        }
        this.f65233b.set(true);
        this.f65236e = context;
        for (String str : this.f65232a) {
            File file = null;
            try {
                File fileM76524a = AbstractC17572j.m76524a(this.f65236e, String.valueOf(str));
                if (fileM76524a.exists() && fileM76524a.isDirectory()) {
                    File[] fileArrListFiles = fileM76524a.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        File file2 = null;
                        for (File file3 : fileArrListFiles) {
                            if (file3.isFile() && file3.getName().endsWith("jar") && (file2 == null || file3.lastModified() > file2.lastModified())) {
                                file2 = file3;
                            }
                        }
                        if (file2 != null) {
                            file2.getName();
                        }
                        file = file2;
                    }
                } else {
                    fileM76524a.getAbsolutePath();
                }
            } catch (Throwable unused) {
            }
            if (file != null) {
                this.f65235d.put(str, file);
                AbstractC17572j.m76526a(this.f65236e, String.valueOf(str), file);
                file.getName();
            }
        }
        if (C17580r.f65224f == null) {
            synchronized (C17580r.class) {
                try {
                    if (C17580r.f65224f == null) {
                        C17580r.f65224f = new C17580r();
                    }
                } finally {
                }
            }
        }
        C17580r c17580r = C17580r.f65224f;
        Context context2 = this.f65236e;
        C17581s c17581s = new C17581s(this);
        c17580r.f65228d = context2;
        c17580r.f65225a = c17581s;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c17580r.m76547a();
            String.valueOf(C4598c.f12292a);
            AbstractC19029h.m77936a("1", "0", "", "", "", jElapsedRealtime);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76552a(HashMap map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        File file = (File) entry.getValue();
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("cli_ver", file.getName().replaceAll(".jar", ""));
                            jSONObject3.put("adn_ver", "UA_6.5.68");
                            jSONObject3.put("md5", AbstractC17572j.m76525a(file.getAbsolutePath()));
                            jSONObject3.put("dl_ts", file.lastModified());
                            jSONObject3.put(C4582g.a.f12037D, file.length());
                            jSONObject2.put(String.valueOf(str), jSONObject3);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    jSONObject.put("hf_items", jSONObject2);
                    return jSONObject.toString();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m76554a(ClassLoader classLoader, ArrayList arrayList, File file) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, IOException {
        Object[] objArrM76550a;
        Method methodM76541a;
        Object obj = AbstractC17575m.m76540a(classLoader, "pathList").get(classLoader);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList);
        try {
            methodM76541a = AbstractC17575m.m76541a(obj, "makePathElements", List.class, File.class, List.class);
        } catch (NoSuchMethodException unused) {
            Log.e("sdm_plugin", "NoSuchMethodException: makePathElements(List,File,List) failure");
            try {
                methodM76541a = AbstractC17575m.m76541a(obj, "makePathElements", ArrayList.class, File.class, ArrayList.class);
            } catch (NoSuchMethodException unused2) {
                Log.e("sdm_plugin", "NoSuchMethodException: makeDexElements(ArrayList,File,ArrayList) failure");
                try {
                    Log.e("sdm_plugin", "NoSuchMethodException: try use v19 instead");
                    objArrM76550a = AbstractC17582t.m76550a(obj, arrayList3, file, arrayList2);
                } catch (NoSuchMethodException e) {
                    Log.e("sdm_plugin", "NoSuchMethodException: makeDexElements(List,File,List) failure");
                    throw e;
                }
            }
        }
        objArrM76550a = (Object[]) methodM76541a.invoke(obj, arrayList3, file, arrayList2);
        AbstractC17575m.m76542a(obj, objArrM76550a);
        if (arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                IOException iOException = (IOException) it.next();
                Log.w("sdm_plugin", "Exception in makePathElement", iOException);
                throw iOException;
            }
        }
    }
}
