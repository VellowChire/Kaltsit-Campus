package com.byazt.nqo;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.nqo.C9202i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.MainThread;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.nqo.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, 71})
public final class C9199dt {

    /* JADX INFO: renamed from: w */
    public static WeakReference<View> f40904w;

    /* JADX INFO: renamed from: y */
    public static Field f40905y;

    /* JADX INFO: renamed from: vf */
    public static final Map<View, C9202i.i> f40903vf = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public static final Map<View, Boolean> f40891a = new WeakHashMap();

    /* JADX INFO: renamed from: t */
    public static int f40902t = -1;

    /* JADX INFO: renamed from: dt */
    public static long f40892dt = 0;

    /* JADX INFO: renamed from: i */
    public static boolean f40896i = false;

    /* JADX INFO: renamed from: mj */
    public static final Rect f40900mj = new Rect();

    /* JADX INFO: renamed from: g */
    public static boolean f40894g = false;

    /* JADX INFO: renamed from: fo */
    public static long f40893fo = 0;

    /* JADX INFO: renamed from: z */
    public static int f40906z = 0;

    /* JADX INFO: renamed from: l */
    public static volatile String f40898l = null;

    /* JADX INFO: renamed from: ju */
    public static final Handler f40897ju = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h */
    public static final AtomicBoolean f40895h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: lg */
    public static final AtomicBoolean f40899lg = new AtomicBoolean(false);

    /* JADX INFO: renamed from: qa */
    public static final Runnable f40901qa = new Runnable() { // from class: com.byazt.nqo.dt.1
        @Override // java.lang.Runnable
        public void run() {
            C9199dt.f40895h.set(false);
            try {
                C9199dt.m43296h();
            } catch (Throwable unused) {
            }
        }
    };

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static void m43307vf() {
        f40902t = -1;
        f40896i = false;
        m43301mj();
        f40899lg.set(false);
        f40906z = 0;
        f40891a.clear();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public static int m43288a() {
        return f40902t;
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    public static void m43305t() {
        f40903vf.clear();
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static void m43308vf(int i) {
        f40902t = i;
        m43291a(m43304t(i));
    }

    @MainThread
    /* JADX INFO: renamed from: dt */
    public static void m43293dt() {
        f40896i = true;
    }

    @MainThread
    /* JADX INFO: renamed from: i */
    public static void m43297i() {
        f40896i = false;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static void m43309vf(View view) {
        f40904w = view != null ? new WeakReference<>(view) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: h */
    public static String m43296h() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = f40898l;
        boolean z = str != null && str.startsWith("Tab_");
        boolean z2 = z && f40906z >= 3;
        if (str != null && ((!z || z2) && jCurrentTimeMillis - f40893fo < 60000)) {
            return str;
        }
        m43313y();
        if (f40898l == null && (C9202i.m43342t() == null || C9202i.m43342t().isEmpty())) {
            m43300lg();
        }
        String str2 = f40898l;
        if (str2 == null) {
            str2 = "";
        }
        if (!str2.startsWith("Tab_")) {
            f40906z = 0;
        } else if (z) {
            f40906z++;
        } else {
            f40906z = 1;
        }
        f40898l = str2;
        f40893fo = jCurrentTimeMillis;
        return str2;
    }

    @MainThread
    /* JADX INFO: renamed from: lg */
    private static void m43300lg() {
        C9202i.a aVarM43348vf;
        List<C9202i.i> list;
        int i;
        AtomicBoolean atomicBoolean = f40899lg;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        try {
            Activity activityM43394vf = C9204mj.m43394vf();
            if (activityM43394vf == null || (aVarM43348vf = C9202i.m43348vf(activityM43394vf)) == null || (list = aVarM43348vf.f40928dt) == null || list.isEmpty() || (i = aVarM43348vf.f40927a) < 0 || i >= aVarM43348vf.f40928dt.size()) {
                return;
            }
            f40896i = true;
            m43308vf(aVarM43348vf.f40927a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m43312w() {
        if (m43302qa()) {
            return m43296h();
        }
        String str = f40898l;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((str == null || jCurrentTimeMillis - f40893fo >= 60000) && f40895h.compareAndSet(false, true)) {
            f40897ju.post(f40901qa);
        }
        return str != null ? str : TextNode.PADDING_TEXT;
    }

    @MainThread
    /* JADX INFO: renamed from: mj */
    public static void m43301mj() {
        f40898l = null;
        f40893fo = 0L;
        f40906z = 0;
    }

    @MainThread
    /* JADX INFO: renamed from: y */
    public static void m43313y() {
        int iM43338dt;
        if (f40896i && m43292cz() && (iM43338dt = C9202i.m43338dt()) >= 0) {
            int i = f40902t;
            boolean z = iM43338dt != i;
            boolean z2 = i < 0;
            if (z) {
                f40902t = iM43338dt;
            } else if (!z2) {
                return;
            }
            m43291a(m43304t(iM43338dt));
        }
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static void m43310vf(View view, C9202i.i iVar) {
        if (view == null) {
            return;
        }
        f40903vf.put(view, iVar);
        m43290a(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                m43310vf(viewGroup.getChildAt(i), iVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.nqo.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, 111})
    public static final class vf extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public boolean f40907a;

        /* JADX INFO: renamed from: vf */
        public final View.AccessibilityDelegate f40908vf;

        public vf(View.AccessibilityDelegate accessibilityDelegate) {
            this.f40908vf = accessibilityDelegate;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i) {
            if (this.f40907a) {
                super.sendAccessibilityEvent(view, i);
                return;
            }
            this.f40907a = true;
            try {
                View.AccessibilityDelegate accessibilityDelegate = this.f40908vf;
                if (accessibilityDelegate != null) {
                    accessibilityDelegate.sendAccessibilityEvent(view, i);
                } else {
                    super.sendAccessibilityEvent(view, i);
                }
                this.f40907a = false;
                if (i == 1 || i == 4) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - C9199dt.f40892dt < 300) {
                        return;
                    }
                    long unused = C9199dt.f40892dt = jCurrentTimeMillis;
                    C9202i.i iVar = (C9202i.i) C9199dt.f40903vf.get(view);
                    if (iVar != null) {
                        int unused2 = C9199dt.f40902t = iVar.f40941vf;
                        C9199dt.m43291a(iVar.m43361vf());
                        int unused3 = C9199dt.f40902t;
                    }
                }
            } catch (Throwable th) {
                this.f40907a = false;
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: a */
    public static void m43291a(String str) {
        if (str == null) {
            str = "";
        }
        f40898l = str;
        f40893fo = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: qa */
    private static boolean m43302qa() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    @MainThread
    /* JADX INFO: renamed from: cz */
    private static boolean m43292cz() {
        View view;
        WeakReference<View> weakReference = f40904w;
        if (weakReference != null && (view = weakReference.get()) != null && view.isAttachedToWindow() && view.getVisibility() == 0 && view.getWidth() > 0 && view.getHeight() > 0) {
            return view.getGlobalVisibleRect(f40900mj);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private static String m43304t(int i) {
        String strConcat = "Tab_".concat(String.valueOf(i));
        List<C9202i.i> listM43342t = C9202i.m43342t();
        if (listM43342t == null || i < 0 || i >= listM43342t.size()) {
            return strConcat;
        }
        String strM43361vf = listM43342t.get(i).m43361vf();
        return !TextUtils.isEmpty(strM43361vf) ? strM43361vf : strConcat;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private static void m43290a(View view) {
        Map<View, Boolean> map = f40891a;
        if (map.containsKey(view)) {
            return;
        }
        View.AccessibilityDelegate accessibilityDelegateM43303t = m43303t(view);
        if (accessibilityDelegateM43303t instanceof vf) {
            return;
        }
        view.setAccessibilityDelegate(new vf(accessibilityDelegateM43303t));
        map.put(view, Boolean.TRUE);
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    private static View.AccessibilityDelegate m43303t(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        if (f40894g) {
            return null;
        }
        try {
            if (f40905y == null) {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f40905y = declaredField;
                declaredField.setAccessible(true);
            }
            Object obj = f40905y.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
        } catch (Throwable unused) {
            f40894g = true;
        }
        return null;
    }
}
