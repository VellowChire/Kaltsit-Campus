package p007cj.mobile.p013jt.common.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.reward.api.C2525d;

/* JADX INFO: renamed from: cj.mobile.jt.common.lifecycle.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2167f {

    /* JADX INFO: renamed from: j */
    public static volatile C2167f f3045j;

    /* JADX INFO: renamed from: k */
    public static final Object f3046k = new Object();

    /* JADX INFO: renamed from: c */
    public final C2163b f3049c;

    /* JADX INFO: renamed from: e */
    public InterfaceC2166e f3051e;

    /* JADX INFO: renamed from: i */
    public C2525d f3055i;

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f3047a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f3048b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList f3050d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    public final List f3052f = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: g */
    public final Object f3053g = new Object();

    /* JADX INFO: renamed from: h */
    public final ArrayList f3054h = new ArrayList();

    public C2167f(Context context) {
        m1333b();
        m1332a((Application) context.getApplicationContext());
        this.f3049c = new C2163b(this);
    }

    /* JADX INFO: renamed from: a */
    public static void m1331a(C2167f c2167f, String str) {
        c2167f.getClass();
        C2168a.m1336a("ActivityLifecycleMonitor", str);
    }

    /* JADX INFO: renamed from: b */
    public final void m1333b() {
        Activity activity;
        Map map;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(objInvoke);
        } catch (Exception e) {
            C2168a.m1339b("ActivityUtils", "Error getting current activity: " + e.getMessage());
        }
        if (map == null || map.isEmpty()) {
            activity = null;
        } else {
            for (Object obj : map.values()) {
                if (obj != null) {
                    Class<?> cls2 = obj.getClass();
                    Field declaredField2 = cls2.getDeclaredField("paused");
                    declaredField2.setAccessible(true);
                    if (!declaredField2.getBoolean(obj)) {
                        Field declaredField3 = cls2.getDeclaredField("activity");
                        declaredField3.setAccessible(true);
                        activity = (Activity) declaredField3.get(obj);
                        if (activity != null) {
                            C2168a.m1336a("ActivityUtils", "Found current activity: " + activity.getClass().getSimpleName());
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            C2168a.m1336a("ActivityUtils", "No current activity found");
            activity = null;
        }
        if (activity != null) {
            try {
                Class<?> cls3 = Class.forName("android.app.ActivityThread");
                Object objInvoke2 = cls3.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField4 = cls3.getDeclaredField("mActivities");
                declaredField4.setAccessible(true);
                Map map2 = (Map) declaredField4.get(objInvoke2);
                if (map2 != null && !map2.isEmpty()) {
                    Iterator it = map2.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            C2168a.m1336a("ActivityUtils", "Activity not found in ActivityThread records");
                            break;
                        }
                        Object next = it.next();
                        if (next != null) {
                            Class<?> cls4 = next.getClass();
                            Field declaredField5 = cls4.getDeclaredField("activity");
                            declaredField5.setAccessible(true);
                            if (((Activity) declaredField5.get(next)) == activity) {
                                Field declaredField6 = cls4.getDeclaredField(DXRecyclerLayout.LOAD_MORE_STOPED);
                                declaredField6.setAccessible(true);
                                boolean z = declaredField6.getBoolean(next);
                                boolean z2 = !z;
                                C2168a.m1336a("ActivityUtils", "Activity " + activity.getClass().getSimpleName() + " visibility: " + z2 + " (stopped: " + z + ")");
                                if (z2) {
                                    C2168a.m1336a("ActivityLifecycleMonitor", "currentActivity: " + activity + ";" + this.f3047a.incrementAndGet());
                                }
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                C2168a.m1339b("ActivityUtils", "Error checking activity visibility: " + e2.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1330a(C2167f c2167f, C2165d c2165d) {
        c2167f.getClass();
        C2168a.m1336a("ActivityLifecycleMonitor", "addLifecycleEvent " + c2165d.f3043a);
        synchronized (c2167f.f3053g) {
            try {
                c2167f.f3052f.add(c2165d);
                if (c2167f.f3052f.size() > 12) {
                    c2167f.f3052f.remove(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C2167f m1329a() {
        if (f3045j != null) {
            return f3045j;
        }
        throw new RuntimeException("getInstance before must be init");
    }

    /* JADX INFO: renamed from: a */
    public final void m1332a(Application application) {
        application.registerActivityLifecycleCallbacks(new C2164c(this));
    }
}
