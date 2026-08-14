package com.byazt.nqo;

import android.R;
import android.app.Activity;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.nqo.C9202i;
import com.byazt.p323dg.C7504t;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10674z;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.MainThread;
import com.p1574uc.webview.export.extension.UCExtension;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.nqo.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, 120})
public final class C9204mj {

    /* JADX INFO: renamed from: a */
    public static final Map<String, Boolean> f40948a;

    /* JADX INFO: renamed from: dt */
    public static String f40949dt;

    /* JADX INFO: renamed from: fo */
    public static final Set<String> f40950fo;

    /* JADX INFO: renamed from: g */
    public static final WeakHashMap<Activity, vf> f40951g;

    /* JADX INFO: renamed from: i */
    public static boolean f40952i;

    /* JADX INFO: renamed from: l */
    public static final Map<String, Boolean> f40953l;

    /* JADX INFO: renamed from: mj */
    public static String f40954mj;

    /* JADX INFO: renamed from: t */
    public static List<String> f40955t;

    /* JADX INFO: renamed from: vf */
    public static final Set<String> f40956vf;

    /* JADX INFO: renamed from: w */
    public static int f40957w;

    /* JADX INFO: renamed from: y */
    public static WeakReference<Activity> f40958y;

    /* JADX INFO: renamed from: z */
    public static volatile int f40959z;

    static {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        f40956vf = keySetViewNewKeySet;
        keySetViewNewKeySet.addAll(Arrays.asList("d22096b358acef645e49e08ad7de4bb6", "ff4b9977c134ab22a2d3618b51a36045", "7e2d432c1679374070821b28b7145c19", "b9304799be85d7222baa15927a7e3cd1", "6edca895469b266a9e12387b11115808", "8d432dfb8327eab8ced7b97f00221d4f", "2e934727248ee0cd7787256613245ba6", "07c1627688f39f4b050d7180bab92f34", "149a05b3da0f19e3ce840afe6f6c67f3", "529bd4093e440a920d7c99c8ba781a4d", "cbd09814ff5652055c2af0bb0f9d4314"));
        f40948a = new ConcurrentHashMap();
        f40955t = null;
        f40951g = new WeakHashMap<>();
        f40950fo = Collections.newSetFromMap(new ConcurrentHashMap());
        f40959z = -1;
        f40953l = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: vf */
    private static String m43395vf(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) (bArr[i] - 5);
        }
        return new String(bArr2);
    }

    /* JADX INFO: renamed from: dt */
    private static Iterable<String> m43371dt() {
        Set<String> setM52285hj;
        C10674z c10674zM44357a = C9390c.m44357a();
        if (c10674zM44357a != null && (setM52285hj = c10674zM44357a.m52285hj()) != null && !setM52285hj.isEmpty()) {
            return setM52285hj;
        }
        if (f40955t == null) {
            ArrayList arrayList = new ArrayList();
            f40955t = arrayList;
            arrayList.add(m43395vf(new byte[]{120, 117, 113, 102, 120, 109}));
            f40955t.add(m43395vf(new byte[]{108, 122, 110, 105, 106}));
            f40955t.add(m43395vf(new byte[]{124, 106, 113, 104, 116, 114, 106}));
            f40955t.add(m43395vf(new byte[]{110, 115, 121, 106, 119, 120, 121, 110, 121, 110, 102, 113}));
            f40955t.add(m43395vf(new byte[]{119, 116, 122, 121, 106, 119}));
            f40955t.add(m43395vf(new byte[]{119, 116, 122, 121, 106}));
            f40955t.add(m43395vf(new byte[]{121, 119, 102, 115, 120, 110, 121, 110, 116, 115}));
            f40955t.add(m43395vf(new byte[]{119, 106, 124, 102, 119, 105}));
        }
        return f40955t;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static void m43396vf(Activity activity) {
        if (activity != null && m43380jq(activity)) {
            String strM43393tn = m43393tn(activity);
            if (m43368a(activity, strM43393tn) || m43392t(activity, 1, true) || m43402w(strM43393tn)) {
                return;
            }
            vf vfVarM43389t = m43389t(activity, strM43393tn);
            vfVarM43389t.f40970a = System.currentTimeMillis();
            vfVarM43389t.f40979w = activity.isTaskRoot();
            activity.hashCode();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public static void m43364a(Activity activity) {
        if (activity != null && m43380jq(activity)) {
            String strM43393tn = m43393tn(activity);
            if (m43368a(activity, strM43393tn)) {
                return;
            }
            if (m43404z(activity)) {
                C9199dt.m43293dt();
            }
            if (m43392t(activity, 2, true)) {
                return;
            }
            if (m43402w(strM43393tn)) {
                m43370cz(activity);
                return;
            }
            vf vfVarM43389t = m43389t(activity, strM43393tn);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (vfVarM43389t.f40970a == 0) {
                vfVarM43389t.f40970a = jCurrentTimeMillis;
            }
            vfVarM43389t.f40977t = jCurrentTimeMillis;
            vfVarM43389t.f40979w = activity.isTaskRoot();
            activity.hashCode();
            m43378i();
            if (m43373dt(strM43393tn) && (activity.isTaskRoot() || m43378i())) {
                activity.isTaskRoot();
                m43378i();
                m43365a(activity, 3, true);
                return;
            }
            m43403y(activity);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    public static void m43390t(Activity activity) {
        vf vfVar;
        if (activity == null) {
            return;
        }
        m43386ot(activity);
        if (m43380jq(activity)) {
            if (m43404z(activity)) {
                C9199dt.m43297i();
            }
            if (m43392t(activity, 6, false) || (vfVar = f40951g.get(activity)) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            vfVar.f40971dt = jCurrentTimeMillis;
            long j = vfVar.f40977t;
            if (j > 0 && jCurrentTimeMillis - j < 1200) {
                activity.hashCode();
                m43370cz(activity);
            } else {
                activity.hashCode();
            }
        }
    }

    @MainThread
    /* JADX INFO: renamed from: dt */
    public static void m43372dt(Activity activity) {
        if (activity == null) {
            return;
        }
        m43386ot(activity);
        if (m43380jq(activity)) {
            if (m43382l(activity)) {
                m43393tn(activity);
                activity.hashCode();
                C9202i.m43334a();
                C9199dt.m43301mj();
                f40952i = false;
                f40957w = -1;
                f40954mj = "";
                f40958y = null;
                return;
            }
            if (m43392t(activity, 7, false)) {
                return;
            }
            vf vfVar = f40951g.get(activity);
            if (vfVar == null) {
                m43393tn(activity);
                activity.hashCode();
                m43370cz(activity);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            vfVar.f40974i = jCurrentTimeMillis;
            long j = vfVar.f40970a;
            if (j > 0 && jCurrentTimeMillis - j < 1200) {
                activity.hashCode();
                m43370cz(activity);
            } else {
                activity.hashCode();
                m43370cz(activity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: a */
    public static void m43365a(Activity activity, final int i, boolean z) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        String strM43393tn = m43393tn(activity);
        if (m43376h(activity) || m43383lg(activity)) {
            activity.hashCode();
            return;
        }
        if (m43368a(activity, strM43393tn)) {
            activity.hashCode();
            return;
        }
        if (m43382l(activity)) {
            activity.hashCode();
            return;
        }
        final vf vfVarM43389t = m43389t(activity, strM43393tn);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z) {
            long j = vfVarM43389t.f40973g;
            if (j > 0 && jCurrentTimeMillis - j < 2000) {
                return;
            }
        }
        vfVarM43389t.f40973g = jCurrentTimeMillis;
        activity.hashCode();
        final WeakReference weakReference = new WeakReference(activity);
        final int iHashCode = activity.hashCode();
        Runnable runnable = new Runnable() { // from class: com.byazt.nqo.mj.1
            @Override // java.lang.Runnable
            public void run() {
                vfVarM43389t.f40972fo = null;
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || activity2.isFinishing()) {
                    return;
                }
                C9204mj.m43366a(activity2, C9204mj.m43393tn(activity2), activity2.hashCode(), i);
            }
        };
        vfVarM43389t.f40972fo = runnable;
        View viewM43369c = m43369c(activity);
        if (viewM43369c != null) {
            viewM43369c.post(runnable);
        } else {
            vfVarM43389t.f40972fo = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: a */
    public static void m43366a(Activity activity, String str, int i, int i2) {
        List<C9202i.i> list;
        if (activity == null || activity.isFinishing() || m43382l(activity)) {
            return;
        }
        C9202i.a aVarM43348vf = C9202i.m43348vf(activity);
        if (aVarM43348vf == null || (list = aVarM43348vf.f40928dt) == null || list.isEmpty()) {
            m43404z(activity);
            m43373dt(str);
            if (i2 == 2 || i2 == 1 || i2 == 4 || i2 == 3 || i2 == 5) {
                m43375g(activity);
                return;
            }
            return;
        }
        m43391t(str);
        if (TextUtils.isEmpty(m43363a())) {
            m43367a(str);
        }
        f40952i = true;
        f40957w = i;
        f40954mj = str;
        f40958y = new WeakReference<>(activity);
        f40951g.clear();
        aVarM43348vf.f40928dt.size();
    }

    @MainThread
    /* JADX INFO: renamed from: y */
    private static void m43403y(final Activity activity) {
        if (activity == null) {
            return;
        }
        final vf vfVarM43389t = m43389t(activity, m43393tn(activity));
        if (vfVarM43389t.f40980y) {
            activity.hashCode();
            return;
        }
        vfVarM43389t.f40980y = true;
        activity.hashCode();
        final WeakReference weakReference = new WeakReference(activity);
        Runnable runnable = new Runnable() { // from class: com.byazt.nqo.mj.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    vfVarM43389t.f40975l = null;
                    Activity activity2 = (Activity) weakReference.get();
                    if (activity2 != null && !activity2.isFinishing()) {
                        if (C9204mj.m43380jq(activity)) {
                            if (C9204mj.m43374fo(activity2)) {
                                C9204mj.m43393tn(activity2);
                                C9204mj.m43363a();
                                return;
                            }
                            if (C9204mj.m43402w(C9204mj.m43393tn(activity2))) {
                                C9204mj.m43393tn(activity2);
                                return;
                            }
                            vf vfVar = vfVarM43389t;
                            long j = vfVar.f40977t;
                            long j2 = vfVar.f40971dt;
                            long j3 = vfVar.f40974i;
                            if (j > 0 && j2 < j && j3 <= 0) {
                                if (System.currentTimeMillis() - j >= C3774b.f5560a) {
                                    C9204mj.m43365a(activity2, 4, true);
                                }
                                return;
                            }
                            vfVar.f40980y = false;
                            vfVar.f40975l = null;
                            return;
                        }
                        return;
                    }
                    activity.hashCode();
                } finally {
                    vf vfVar2 = vfVarM43389t;
                    vfVar2.f40980y = false;
                    vfVar2.f40975l = null;
                }
            }
        };
        vfVarM43389t.f40975l = runnable;
        View viewM43369c = m43369c(activity);
        if (viewM43369c == null) {
            activity.hashCode();
            vfVarM43389t.f40980y = false;
            vfVarM43389t.f40975l = null;
            return;
        }
        viewM43369c.postDelayed(runnable, 4500L);
    }

    @MainThread
    /* JADX INFO: renamed from: g */
    private static void m43375g(final Activity activity) {
        if (activity == null) {
            return;
        }
        final vf vfVarM43389t = m43389t(activity, m43393tn(activity));
        int i = vfVarM43389t.f40976mj + 1;
        if (i > 2) {
            activity.hashCode();
            if (m43387qa(activity)) {
                m43398vf(activity, vfVarM43389t.f40978vf);
                return;
            }
            return;
        }
        vfVarM43389t.f40976mj = i;
        long j = ((long) i) * C3774b.f5560a;
        activity.hashCode();
        final WeakReference weakReference = new WeakReference(activity);
        Runnable runnable = new Runnable() { // from class: com.byazt.nqo.mj.3
            @Override // java.lang.Runnable
            public void run() {
                vfVarM43389t.f40981z = null;
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 != null && !activity2.isFinishing()) {
                    if (C9204mj.m43380jq(activity) && !C9204mj.m43402w(C9204mj.m43393tn(activity2))) {
                        activity.hashCode();
                        C9204mj.m43365a(activity2, 5, true);
                        return;
                    }
                    return;
                }
                activity.hashCode();
            }
        };
        vfVarM43389t.f40981z = runnable;
        View viewM43369c = m43369c(activity);
        if (viewM43369c == null) {
            activity.hashCode();
            vfVarM43389t.f40981z = null;
        } else {
            viewM43369c.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: fo */
    public static boolean m43374fo(Activity activity) {
        String strM43363a = m43363a();
        return (TextUtils.isEmpty(strM43363a) || strM43363a.equals(m43393tn(activity))) ? false : true;
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    private static boolean m43392t(Activity activity, int i, boolean z) {
        String strM43363a = m43363a();
        if (TextUtils.isEmpty(strM43363a)) {
            return false;
        }
        if (!strM43363a.equals(m43393tn(activity))) {
            return true;
        }
        if (!m43382l(activity)) {
            if (z) {
                activity.hashCode();
                m43365a(activity, i, false);
            } else {
                activity.hashCode();
            }
            return true;
        }
        if (!C9202i.m43358vf()) {
            activity.hashCode();
            C9199dt.m43307vf();
            f40952i = false;
            f40957w = -1;
            f40954mj = "";
            m43365a(activity, i, false);
            return true;
        }
        activity.hashCode();
        return true;
    }

    @MainThread
    /* JADX INFO: renamed from: z */
    private static boolean m43404z(Activity activity) {
        String strM43363a = m43363a();
        return !TextUtils.isEmpty(strM43363a) && strM43363a.equals(m43393tn(activity));
    }

    @MainThread
    /* JADX INFO: renamed from: l */
    private static boolean m43382l(Activity activity) {
        return activity != null && f40952i && activity.hashCode() == f40957w && m43393tn(activity).equals(f40954mj);
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static Activity m43394vf() {
        WeakReference<Activity> weakReference = f40958y;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public static String m43363a() {
        if (!TextUtils.isEmpty(f40949dt)) {
            return f40949dt;
        }
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        if (interfaceC10751tM44356vf == null) {
            return "";
        }
        String str = interfaceC10751tM44356vf.get("mc_c_name", "");
        long j = interfaceC10751tM44356vf.get("mc_c_name_cache_time", 0L);
        if (!TextUtils.isEmpty(str) && System.currentTimeMillis() - j > 604800000) {
            interfaceC10751tM44356vf.put("mc_c_name", "");
            interfaceC10751tM44356vf.put("mc_c_name_cache_time", 0L);
            return "";
        }
        f40949dt = str;
        return str;
    }

    /* JADX INFO: renamed from: t */
    public static int m43388t() {
        if (f40959z != -1) {
            return f40959z == 0 ? 0 : -1;
        }
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        if (interfaceC10751tM44356vf == null) {
            return -1;
        }
        return interfaceC10751tM44356vf.get("no_tab_global", false) ? 0 : -1;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private static void m43367a(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        f40949dt = str;
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        if (interfaceC10751tM44356vf != null) {
            interfaceC10751tM44356vf.put("mc_c_name", str);
            interfaceC10751tM44356vf.put("mc_c_name_cache_time", System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: ju */
    private static long m43381ju(Activity activity) {
        PackageInfo packageInfo;
        if (activity == null) {
            return -1L;
        }
        try {
            PackageManager packageManager = activity.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 0)) == null) {
                return -1L;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                return packageInfo.getLongVersionCode();
            }
            return packageInfo.versionCode;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m43398vf(Activity activity, String str) {
        if (activity == null || TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, Boolean> map = f40953l;
        Boolean bool = Boolean.TRUE;
        map.put(str, bool);
        if (f40950fo.add(str)) {
            try {
                InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
                if (interfaceC10751tM44356vf == null) {
                    return;
                }
                long jM43381ju = m43381ju(activity);
                long j = interfaceC10751tM44356vf.get("no_tab_fail_version_".concat(String.valueOf(str)), -1L);
                int i = interfaceC10751tM44356vf.get("no_tab_fail_count_".concat(String.valueOf(str)), 0);
                if (jM43381ju > 0 && j > 0 && j != jM43381ju) {
                    i = 0;
                }
                int i2 = i + 1;
                if (i2 >= 3) {
                    interfaceC10751tM44356vf.put("no_tab_arch_".concat(String.valueOf(str)), true);
                    interfaceC10751tM44356vf.put("no_tab_app_version_".concat(String.valueOf(str)), jM43381ju);
                    map.put(str, bool);
                    int i3 = interfaceC10751tM44356vf.get("no_tab_global_class_count", 0) + 1;
                    interfaceC10751tM44356vf.put("no_tab_global_class_count", i3);
                    if (m43373dt(str) || i3 >= 4) {
                        interfaceC10751tM44356vf.put("no_tab_global", true);
                        interfaceC10751tM44356vf.put("no_tab_global_version", jM43381ju);
                        f40959z = 0;
                        return;
                    }
                    return;
                }
                interfaceC10751tM44356vf.put("no_tab_fail_count_".concat(String.valueOf(str)), i2);
                interfaceC10751tM44356vf.put("no_tab_fail_version_".concat(String.valueOf(str)), jM43381ju);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m43391t(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
            if (interfaceC10751tM44356vf == null) {
                return;
            }
            interfaceC10751tM44356vf.put("no_tab_arch_".concat(String.valueOf(str)), false);
            interfaceC10751tM44356vf.put("no_tab_fail_count_".concat(String.valueOf(str)), 0);
            interfaceC10751tM44356vf.put("no_tab_fail_version_".concat(String.valueOf(str)), 0L);
            interfaceC10751tM44356vf.put("no_tab_app_version_".concat(String.valueOf(str)), 0L);
            f40953l.put(str, Boolean.FALSE);
            if (f40959z == 0 || interfaceC10751tM44356vf.get("no_tab_global", false)) {
                interfaceC10751tM44356vf.put("no_tab_global", false);
                interfaceC10751tM44356vf.put("no_tab_global_class_count", 0);
                f40959z = 1;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m43368a(Activity activity, String str) {
        if (activity != null && !TextUtils.isEmpty(str)) {
            Map<String, Boolean> map = f40953l;
            Boolean bool = map.get(str);
            if (bool != null) {
                return bool.booleanValue();
            }
            InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
            if (interfaceC10751tM44356vf == null) {
                return false;
            }
            try {
                if (!interfaceC10751tM44356vf.get("no_tab_arch_".concat(String.valueOf(str)), false)) {
                    map.put(str, Boolean.FALSE);
                    return false;
                }
                long j = interfaceC10751tM44356vf.get("no_tab_app_version_".concat(String.valueOf(str)), -1L);
                long jM43381ju = m43381ju(activity);
                if (jM43381ju > 0 && j > 0 && j != jM43381ju) {
                    m43391t(str);
                    return false;
                }
                map.put(str, Boolean.TRUE);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m43376h(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            if (activity.getResources() != null && activity.getResources().getConfiguration() != null) {
                if (activity.getResources().getConfiguration().orientation == 2) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            if (activity.getWindow() != null && activity.getWindow().getAttributes() != null) {
                if ((activity.getWindow().getAttributes().flags & 1024) != 0) {
                    return true;
                }
            }
        } catch (Throwable unused2) {
        }
        return false;
    }

    /* JADX INFO: renamed from: lg */
    private static boolean m43383lg(Activity activity) {
        if (activity == null) {
            return false;
        }
        String name = activity.getClass().getName();
        if (name.contains("UnityPlayerActivity") || name.contains("Cocos2dxActivity") || name.contains("NativeActivity") || name.contains("GameActivity")) {
            return true;
        }
        try {
            ApplicationInfo applicationInfo = activity.getApplicationInfo();
            if (applicationInfo != null) {
                if (applicationInfo.category == 0) {
                    return true;
                }
                if ((applicationInfo.flags & UCExtension.EXTEND_INPUT_TYPE_IDCARD) != 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: qa */
    private static boolean m43387qa(Activity activity) {
        View decorView;
        if (activity == null) {
            return false;
        }
        try {
            Window window = activity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null && decorView.getWidth() != 0 && decorView.getHeight() != 0) {
                View viewFindViewById = decorView.findViewById(R.id.content);
                if (viewFindViewById instanceof ViewGroup) {
                    return ((ViewGroup) viewFindViewById).getChildCount() > 0;
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    private static vf m43389t(Activity activity, String str) {
        WeakHashMap<Activity, vf> weakHashMap = f40951g;
        vf vfVar = weakHashMap.get(activity);
        if (vfVar == null) {
            vf vfVar2 = new vf(str);
            weakHashMap.put(activity, vfVar2);
            return vfVar2;
        }
        if (TextUtils.isEmpty(str)) {
            return vfVar;
        }
        vfVar.f40978vf = str;
        return vfVar;
    }

    @MainThread
    /* JADX INFO: renamed from: cz */
    private static void m43370cz(Activity activity) {
        if (activity == null) {
            return;
        }
        f40951g.remove(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public static boolean m43380jq(Activity activity) {
        if (C9205t.m43406dt() != 1) {
            return false;
        }
        if (f40959z == -1 && activity != null) {
            InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
            if (interfaceC10751tM44356vf == null) {
                return true;
            }
            try {
                if (interfaceC10751tM44356vf.get("no_tab_global", false)) {
                    long j = interfaceC10751tM44356vf.get("no_tab_global_version", -1L);
                    long jM43381ju = m43381ju(activity);
                    if (jM43381ju > 0 && j > 0 && j != jM43381ju) {
                        interfaceC10751tM44356vf.put("no_tab_global", false);
                        interfaceC10751tM44356vf.put("no_tab_global_class_count", 0);
                        f40959z = 1;
                    } else {
                        f40959z = 0;
                    }
                } else {
                    f40959z = 1;
                }
            } catch (Throwable unused) {
                f40959z = 1;
            }
        }
        return f40959z != 0;
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m43373dt(String str) {
        Set<String> setM52330mr;
        String strM43384mj = m43384mj(str);
        boolean zM43379i = false;
        if (TextUtils.isEmpty(strM43384mj)) {
            return false;
        }
        Map<String, Boolean> map = f40948a;
        Boolean bool = map.get(strM43384mj);
        if (bool != null) {
            return bool.booleanValue();
        }
        C10674z c10674zM44357a = C9390c.m44357a();
        if (c10674zM44357a != null && (setM52330mr = c10674zM44357a.m52330mr()) != null && setM52330mr.contains(strM43384mj)) {
            zM43379i = true;
        }
        if (!zM43379i) {
            zM43379i = m43379i(strM43384mj);
        }
        map.put(strM43384mj, Boolean.valueOf(zM43379i));
        return zM43379i;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m43379i(String str) {
        try {
            String strM32100vf = C7504t.m32100vf(str.toLowerCase());
            if (strM32100vf != null) {
                if (f40956vf.contains(strM32100vf)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static boolean m43402w(String str) {
        String next;
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        Iterator<String> it = m43371dt().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (lowerCase.contains(next)) {
                break;
            }
        }
        return next != null;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m43378i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        for (vf vfVar : f40951g.values()) {
            if (vfVar != null) {
                long j = vfVar.f40977t;
                if (j > 0 && vfVar.f40974i == 0 && vfVar.f40971dt < j && jCurrentTimeMillis - j < 86400000) {
                    i++;
                }
            }
        }
        return i <= 2;
    }

    /* JADX INFO: renamed from: mj */
    private static String m43384mj(String str) {
        if (str == null) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf >= 0 ? str.substring(iLastIndexOf + 1) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public static String m43393tn(Activity activity) {
        if (activity == null) {
            return "";
        }
        try {
            Object objM43435vf = C9209z.m43435vf(activity);
            if (objM43435vf == null) {
                return activity.getClass().getName();
            }
            return objM43435vf.getClass().getName();
        } catch (Throwable unused) {
            return activity.getClass().getName();
        }
    }

    /* JADX INFO: renamed from: c */
    private static View m43369c(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            if (activity.getWindow() != null) {
                return activity.getWindow().getDecorView();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: ot */
    private static void m43386ot(Activity activity) {
        vf vfVar = f40951g.get(activity);
        if (vfVar == null) {
            return;
        }
        View viewM43369c = m43369c(activity);
        if (viewM43369c != null) {
            Runnable runnable = vfVar.f40972fo;
            if (runnable != null) {
                viewM43369c.removeCallbacks(runnable);
            }
            Runnable runnable2 = vfVar.f40981z;
            if (runnable2 != null) {
                viewM43369c.removeCallbacks(runnable2);
            }
            Runnable runnable3 = vfVar.f40975l;
            if (runnable3 != null) {
                viewM43369c.removeCallbacks(runnable3);
            }
        }
        vfVar.f40972fo = null;
        vfVar.f40981z = null;
        vfVar.f40975l = null;
        vfVar.f40980y = false;
    }

    /* JADX INFO: renamed from: com.byazt.nqo.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public long f40970a;

        /* JADX INFO: renamed from: dt */
        public long f40971dt;

        /* JADX INFO: renamed from: fo */
        public Runnable f40972fo;

        /* JADX INFO: renamed from: g */
        public long f40973g;

        /* JADX INFO: renamed from: i */
        public long f40974i;

        /* JADX INFO: renamed from: l */
        public Runnable f40975l;

        /* JADX INFO: renamed from: mj */
        public int f40976mj;

        /* JADX INFO: renamed from: t */
        public long f40977t;

        /* JADX INFO: renamed from: vf */
        public String f40978vf;

        /* JADX INFO: renamed from: w */
        public boolean f40979w;

        /* JADX INFO: renamed from: y */
        public boolean f40980y;

        /* JADX INFO: renamed from: z */
        public Runnable f40981z;

        public vf(String str) {
            this.f40978vf = str;
        }
    }
}
