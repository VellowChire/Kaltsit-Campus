package com.kwad.components.core.p1037t;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.config.item.C14987r;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.p1162m.C15441b;
import com.p1574uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.t.t */
/* JADX INFO: loaded from: classes5.dex */
public class C13977t {
    public static final String TAG = "t";
    private static final String alS = "com.kwad.components.core.t.t";
    private static volatile C13977t alT;
    private boolean alU = false;
    private C14987r.a alV;

    private C13977t() {
    }

    /* JADX INFO: renamed from: wU */
    public static C13977t m64745wU() {
        if (alT == null) {
            synchronized (C13977t.class) {
                try {
                    if (alT == null) {
                        alT = new C13977t();
                    }
                } finally {
                }
            }
        }
        return alT;
    }

    public final void init() {
        C14987r.a aVar = (C14987r.a) C14969e.m68212b(C14967c.aNS);
        this.alV = aVar;
        if (aVar != null) {
            m64746wW();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m64747b(SceneImpl sceneImpl, String str) {
        boolean zM64740a;
        if (this.alU) {
            C14987r.a aVar = this.alV;
            zM64740a = m64740a(aVar.aRi, aVar.aRj);
        } else {
            zM64740a = false;
        }
        C13823a.m64115vL().m64121a(sceneImpl, zM64740a, str);
        return zM64740a;
    }

    /* JADX INFO: renamed from: wV */
    public final int m64748wV() {
        C14987r.a aVar = this.alV;
        if (aVar != null) {
            return aVar.aRl;
        }
        return 0;
    }

    /* JADX INFO: renamed from: wW */
    private void m64746wW() {
        C14987r.a aVar = this.alV;
        if (aVar == null) {
            return;
        }
        if (!this.alU && aVar.aRk.size() > 0) {
            Iterator<String> it = this.alV.aRk.iterator();
            while (it.hasNext()) {
                boolean zM64744bo = m64744bo(it.next());
                this.alU = zM64744bo;
                if (zM64744bo) {
                    break;
                }
            }
        }
        if (this.alU) {
            ArrayList arrayList = new ArrayList();
            if (this.alV.aRh.size() > 0) {
                for (Map.Entry<Integer, String> entry : this.alV.aRh.entrySet()) {
                    if (m64744bo(entry.getValue())) {
                        arrayList.add(entry.getKey());
                    }
                }
            }
            C14987r.a aVar2 = this.alV;
            C13823a.m64115vL().m64122a(m64740a(aVar2.aRi, aVar2.aRj), arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m64740a(List<String> list, List<String> list2) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            if (className != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (className.contains(it.next())) {
                        return true;
                    }
                }
            }
        }
        C15441b.m70245TD().m70268c(stackTrace);
        return m64741a(list2, stackTrace);
    }

    /* JADX INFO: renamed from: a */
    private boolean m64741a(List<String> list, StackTraceElement[] stackTraceElementArr) {
        if (list != null && !list.isEmpty()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C14994c.m68247d(TAG, "checkBySuper begin:" + jElapsedRealtime);
            int length = stackTraceElementArr.length;
            for (int i = 0; i < length; i++) {
                String className = stackTraceElementArr[i].getClassName();
                if (className != null && m64742bm(className) && m64743bn(className)) {
                    try {
                        if (m64739a(list, Class.forName(className).getSuperclass())) {
                            m64738U(jElapsedRealtime);
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        if (className.contains("$") && m64739a(list, Class.forName(className.substring(0, className.lastIndexOf("$"))).getSuperclass())) {
                            m64738U(jElapsedRealtime);
                            return true;
                        }
                    } catch (Throwable unused2) {
                        continue;
                    }
                }
            }
            m64738U(jElapsedRealtime);
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    private static void m64738U(long j) {
        C14994c.m68247d(TAG, "checkBySuper end:" + (SystemClock.elapsedRealtime() - j));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m64739a(List<String> list, Class cls) {
        int i = 0;
        while (cls != null && !TextUtils.equals(cls.getName(), "java.lang.Object")) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (cls.getName().contains(it.next())) {
                    return true;
                }
            }
            cls = cls.getSuperclass();
            i++;
            if (i >= 4) {
                break;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: bm */
    private static boolean m64742bm(String str) {
        return (str.startsWith("android") || str.startsWith(LogType.JAVA_TYPE) || str.startsWith("dalvik") || str.startsWith("com.android") || str.contains(alS) || !str.startsWith("androidx")) ? false : true;
    }

    /* JADX INFO: renamed from: bn */
    private static boolean m64743bn(String str) {
        return !str.startsWith("com.kwad");
    }

    /* JADX INFO: renamed from: bo */
    private static boolean m64744bo(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
