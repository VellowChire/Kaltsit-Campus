package com.anythink.china.p099c;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p144k.InterfaceC4817d;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.china.c.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4432f {

    /* JADX INFO: renamed from: a */
    private static volatile C4432f f10266a;

    /* JADX INFO: renamed from: e */
    private Context f10270e;

    /* JADX INFO: renamed from: b */
    private final List<Integer> f10267b = new ArrayList(Collections.singletonList(46));

    /* JADX INFO: renamed from: d */
    private final Map<Integer, File> f10269d = new HashMap();

    /* JADX INFO: renamed from: f */
    private final List<InterfaceC4817d> f10271f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private long f10272g = C4431e.f10250a;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f10268c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: a */
    public static C4432f m7248a() {
        if (f10266a == null) {
            synchronized (C4432f.class) {
                try {
                    if (f10266a == null) {
                        f10266a = new C4432f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10266a;
    }

    /* JADX INFO: renamed from: b */
    public final Map<Integer, File> m7257b() {
        return this.f10269d;
    }

    private C4432f() {
    }

    /* JADX INFO: renamed from: c */
    private boolean m7251c() {
        return this.f10268c.get();
    }

    /* JADX INFO: renamed from: a */
    public final void m7255a(Context context) {
        this.f10270e = context;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
        } catch (Throwable th) {
            C5160f.m14160a("0", "2", m7254a(this.f10269d), "2", th.getMessage(), String.valueOf(this.f10272g), jElapsedRealtime);
            th.printStackTrace();
        }
        if (this.f10270e == null) {
            m7252d();
            C4431e.m7229a().m7238b();
        }
        char c2 = 0;
        this.f10268c.set(false);
        C5263b c5263bM15374b = C5265d.m15352a(this.f10270e).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            this.f10272g = c5263bM15374b.m15200a();
        }
        for (Integer num : this.f10267b) {
            String strM7191b = C4427a.m7191b(this.f10270e, String.valueOf(num));
            if (!TextUtils.isEmpty(strM7191b)) {
                String[] strArrSplit = strM7191b.replaceAll(".jar", "").split("-");
                if (strArrSplit.length == 3) {
                    File fileM7190b = C4427a.m7190b(this.f10270e, String.valueOf(num), strArrSplit[c2] + "-" + strArrSplit[1]);
                    if (fileM7190b != null) {
                        if (!fileM7190b.getName().equals(strM7191b)) {
                            String[] strArrSplit2 = fileM7190b.getName().replaceAll(".jar", "").split("-");
                            if (strArrSplit2.length == 3) {
                                if (Integer.parseInt(strArrSplit[2]) > Integer.parseInt(strArrSplit2[2])) {
                                    fileM7190b = C4427a.m7186a(this.f10270e, String.valueOf(num), strM7191b);
                                }
                            } else {
                                fileM7190b = null;
                            }
                        }
                        if (fileM7190b != null) {
                            this.f10269d.put(num, fileM7190b);
                            C4427a.m7189a(this.f10270e, String.valueOf(num), fileM7190b);
                        }
                    } else {
                        File fileM7186a = C4427a.m7186a(this.f10270e, String.valueOf(num), strM7191b);
                        if (fileM7186a != null) {
                            this.f10269d.put(num, fileM7186a);
                        }
                    }
                }
            }
            c2 = 0;
        }
        HashMap map = new HashMap();
        if (!this.f10269d.isEmpty()) {
            for (Map.Entry<Integer, File> entry : this.f10269d.entrySet()) {
                Integer key = entry.getKey();
                File value = entry.getValue();
                try {
                    if (Build.VERSION.SDK_INT >= 34) {
                        value.setReadOnly();
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if (C5173ad.m14311b(this.f10270e, C4570t.b.f11855a, C4570t.a.f11819G.concat(String.valueOf(key)), 2) != 1) {
                    map.put(key, value);
                }
            }
        }
        if (!map.isEmpty()) {
            ClassLoader classLoader = this.f10270e.getClassLoader();
            try {
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                if (contextClassLoader != null && contextClassLoader != classLoader) {
                    classLoader = contextClassLoader;
                }
            } catch (Throwable unused) {
            }
            try {
                c.m7265a(classLoader, new ArrayList(map.values()), this.f10270e.getCacheDir());
                C5160f.m14160a("0", "0", m7254a(map), "1", "", String.valueOf(this.f10272g), jElapsedRealtime);
            } catch (Throwable th3) {
                C5160f.m14160a("0", "0", m7254a(map), "2", th3.getMessage(), String.valueOf(this.f10272g), jElapsedRealtime);
                th3.printStackTrace();
            }
        } else {
            C5160f.m14160a("0", "1", m7254a(this.f10269d), "2", "", String.valueOf(this.f10272g), jElapsedRealtime);
        }
        this.f10268c.set(true);
        m7252d();
        C4431e.m7229a().m7238b();
    }

    /* JADX INFO: renamed from: d */
    private void m7252d() {
        try {
            synchronized (this.f10271f) {
                try {
                    if (!this.f10271f.isEmpty()) {
                        for (int i = 0; i < this.f10271f.size(); i++) {
                            InterfaceC4817d interfaceC4817d = this.f10271f.get(i);
                            if (interfaceC4817d != null) {
                                interfaceC4817d.mo11420a();
                            }
                        }
                        this.f10271f.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m7253e() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (this.f10270e == null) {
                return;
            }
            char c2 = 0;
            this.f10268c.set(false);
            C5263b c5263bM15374b = C5265d.m15352a(this.f10270e).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                this.f10272g = c5263bM15374b.m15200a();
            }
            for (Integer num : this.f10267b) {
                String strM7191b = C4427a.m7191b(this.f10270e, String.valueOf(num));
                if (!TextUtils.isEmpty(strM7191b)) {
                    String[] strArrSplit = strM7191b.replaceAll(".jar", "").split("-");
                    if (strArrSplit.length == 3) {
                        File fileM7190b = C4427a.m7190b(this.f10270e, String.valueOf(num), strArrSplit[c2] + "-" + strArrSplit[1]);
                        if (fileM7190b != null) {
                            if (!fileM7190b.getName().equals(strM7191b)) {
                                String[] strArrSplit2 = fileM7190b.getName().replaceAll(".jar", "").split("-");
                                if (strArrSplit2.length == 3) {
                                    if (Integer.parseInt(strArrSplit[2]) > Integer.parseInt(strArrSplit2[2])) {
                                        fileM7190b = C4427a.m7186a(this.f10270e, String.valueOf(num), strM7191b);
                                    }
                                } else {
                                    fileM7190b = null;
                                }
                            }
                            if (fileM7190b != null) {
                                this.f10269d.put(num, fileM7190b);
                                C4427a.m7189a(this.f10270e, String.valueOf(num), fileM7190b);
                            }
                        } else {
                            File fileM7186a = C4427a.m7186a(this.f10270e, String.valueOf(num), strM7191b);
                            if (fileM7186a != null) {
                                this.f10269d.put(num, fileM7186a);
                            }
                        }
                    }
                }
                c2 = 0;
            }
            HashMap map = new HashMap();
            if (!this.f10269d.isEmpty()) {
                for (Map.Entry<Integer, File> entry : this.f10269d.entrySet()) {
                    Integer key = entry.getKey();
                    File value = entry.getValue();
                    try {
                        if (Build.VERSION.SDK_INT >= 34) {
                            value.setReadOnly();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (C5173ad.m14311b(this.f10270e, C4570t.b.f11855a, C4570t.a.f11819G.concat(String.valueOf(key)), 2) != 1) {
                        map.put(key, value);
                    }
                }
            }
            if (!map.isEmpty()) {
                ClassLoader classLoader = this.f10270e.getClassLoader();
                try {
                    ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                    if (contextClassLoader != null && contextClassLoader != classLoader) {
                        classLoader = contextClassLoader;
                    }
                } catch (Throwable unused) {
                }
                try {
                    c.m7265a(classLoader, new ArrayList(map.values()), this.f10270e.getCacheDir());
                    C5160f.m14160a("0", "0", m7254a(map), "1", "", String.valueOf(this.f10272g), jElapsedRealtime);
                } catch (Throwable th2) {
                    C5160f.m14160a("0", "0", m7254a(map), "2", th2.getMessage(), String.valueOf(this.f10272g), jElapsedRealtime);
                    th2.printStackTrace();
                }
            } else {
                C5160f.m14160a("0", "1", m7254a(this.f10269d), "2", "", String.valueOf(this.f10272g), jElapsedRealtime);
            }
        } catch (Throwable th3) {
            C5160f.m14160a("0", "2", m7254a(this.f10269d), "2", th3.getMessage(), String.valueOf(this.f10272g), jElapsedRealtime);
            th3.printStackTrace();
        }
        this.f10268c.set(true);
    }

    /* JADX INFO: renamed from: a */
    public final String m7254a(Map<Integer, File> map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<Integer, File> entry : map.entrySet()) {
                        Integer key = entry.getKey();
                        File value = entry.getValue();
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("cli_ver", value.getName().replaceAll(".jar", ""));
                            jSONObject3.put("adn_ver", m7248a().m7249a(key));
                            jSONObject3.put("md5", C4427a.m7187a(value.getAbsolutePath()));
                            jSONObject3.put("dl_ts", value.lastModified());
                            jSONObject3.put(C4582g.a.f12037D, value.length());
                            Context context = this.f10270e;
                            if (context != null) {
                                jSONObject3.put("forbid", C5173ad.m14311b(context, C4570t.b.f11855a, C4570t.a.f11819G.concat(String.valueOf(key)), 2));
                            }
                            jSONObject2.put(String.valueOf(key), jSONObject3);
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
    private static void m7250a(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, IOException {
        c.m7265a(classLoader, list, file);
    }

    /* JADX INFO: renamed from: a */
    private String m7249a(Integer num) {
        if (num != null && this.f10267b.contains(num) && num.intValue() == 46) {
            try {
                Method method = TTAdSdk.class.getMethod("getAdManager", new Class[0]);
                method.setAccessible(true);
                Object objInvoke = method.invoke(TTAdSdk.class, new Object[0]);
                if (objInvoke != null) {
                    Method method2 = objInvoke.getClass().getMethod("getSDKVersion", new Class[0]);
                    method2.setAccessible(true);
                    return (String) method2.invoke(objInvoke, new Object[0]);
                }
                return "";
            } catch (Exception unused) {
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: com.anythink.china.c.f$c */
    public static final class c {
        private c() {
        }

        /* JADX INFO: renamed from: b */
        private static void m7267b(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, IOException {
            Object obj = C4429c.m7215a(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            C4429c.m7219a(obj, "dexElements", m7266a(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    IOException iOException = (IOException) it.next();
                    Log.w(C4559i.f11283w, "Exception in makePathElement", iOException);
                    throw iOException;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private static Object[] m7266a(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws NoSuchMethodException {
            Method methodM7217a;
            try {
                methodM7217a = C4429c.m7217a(obj, "makePathElements", (Class<?>[]) new Class[]{List.class, File.class, List.class});
            } catch (NoSuchMethodException unused) {
                Log.e(C4559i.f11283w, "NoSuchMethodException: makePathElements(List,File,List) failure");
                try {
                    methodM7217a = C4429c.m7217a(obj, "makePathElements", (Class<?>[]) new Class[]{ArrayList.class, File.class, ArrayList.class});
                } catch (NoSuchMethodException unused2) {
                    Log.e(C4559i.f11283w, "NoSuchMethodException: makeDexElements(ArrayList,File,ArrayList) failure");
                    try {
                        Log.e(C4559i.f11283w, "NoSuchMethodException: try use v19 instead");
                        return b.m7264b(obj, arrayList, file, arrayList2);
                    } catch (NoSuchMethodException e) {
                        Log.e(C4559i.f11283w, "NoSuchMethodException: makeDexElements(List,File,List) failure");
                        throw e;
                    }
                }
            }
            return (Object[]) methodM7217a.invoke(obj, arrayList, file, arrayList2);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m7265a(ClassLoader classLoader, List list, File file) throws IllegalAccessException, NoSuchFieldException, IOException {
            Object obj = C4429c.m7215a(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            C4429c.m7219a(obj, "dexElements", m7266a(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    IOException iOException = (IOException) it.next();
                    Log.w(C4559i.f11283w, "Exception in makePathElement", iOException);
                    throw iOException;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.china.c.f$b */
    public static final class b {
        private b() {
        }

        /* JADX INFO: renamed from: b */
        private static void m7263b(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException, IOException {
            Object obj = C4429c.m7215a(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            C4429c.m7219a(obj, "dexElements", m7264b(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    IOException iOException = (IOException) it.next();
                    Log.w(C4559i.f11283w, "Exception in makeDexElement", iOException);
                    throw iOException;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static Object[] m7264b(Object obj, ArrayList<File> arrayList, File file, ArrayList<IOException> arrayList2) throws NoSuchMethodException {
            Method methodM7217a;
            try {
                methodM7217a = C4429c.m7217a(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class, ArrayList.class});
            } catch (NoSuchMethodException unused) {
                Log.e(C4559i.f11283w, "NoSuchMethodException: makeDexElements(ArrayList,File,ArrayList) failure");
                try {
                    methodM7217a = C4429c.m7217a(obj, "makeDexElements", (Class<?>[]) new Class[]{List.class, File.class, List.class});
                } catch (NoSuchMethodException e) {
                    Log.e(C4559i.f11283w, "NoSuchMethodException: makeDexElements(List,File,List) failure");
                    throw e;
                }
            }
            return (Object[]) methodM7217a.invoke(obj, arrayList, file, arrayList2);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m7261a(ClassLoader classLoader, List list, File file) throws IllegalAccessException, NoSuchFieldException, IOException {
            Object obj = C4429c.m7215a(classLoader, "pathList").get(classLoader);
            ArrayList arrayList = new ArrayList();
            C4429c.m7219a(obj, "dexElements", m7264b(obj, new ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    IOException iOException = (IOException) it.next();
                    Log.w(C4559i.f11283w, "Exception in makeDexElement", iOException);
                    throw iOException;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.china.c.f$a */
    public static final class a {
        private a() {
        }

        /* JADX INFO: renamed from: b */
        private static void m7260b(ClassLoader classLoader, List<File> list, File file) throws IllegalAccessException, NoSuchFieldException {
            Object obj = C4429c.m7215a(classLoader, "pathList").get(classLoader);
            C4429c.m7219a(obj, "dexElements", (Object[]) C4429c.m7217a(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class}).invoke(obj, new ArrayList(list), file));
        }

        /* JADX INFO: renamed from: a */
        private static Object[] m7259a(Object obj, ArrayList<File> arrayList, File file) {
            return (Object[]) C4429c.m7217a(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class}).invoke(obj, arrayList, file);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m7258a(ClassLoader classLoader, List list, File file) throws IllegalAccessException, NoSuchFieldException {
            Object obj = C4429c.m7215a(classLoader, "pathList").get(classLoader);
            C4429c.m7219a(obj, "dexElements", (Object[]) C4429c.m7217a(obj, "makeDexElements", (Class<?>[]) new Class[]{ArrayList.class, File.class}).invoke(obj, new ArrayList(list), file));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7256a(InterfaceC4817d interfaceC4817d) {
        if (interfaceC4817d != null) {
            if (this.f10268c.get()) {
                interfaceC4817d.mo11420a();
                return;
            }
            synchronized (this.f10271f) {
                try {
                    if (!this.f10271f.contains(interfaceC4817d)) {
                        this.f10271f.add(interfaceC4817d);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
