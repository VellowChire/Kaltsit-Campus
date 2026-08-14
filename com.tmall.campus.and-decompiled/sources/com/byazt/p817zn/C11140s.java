package com.byazt.p817zn;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p419hr.C8154vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9411r;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10940a;
import com.byazt.sto.C10012vf;
import com.byazt.sto.InterfaceC10011t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.s */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, LogType.UNEXP_OTHER})
public final class C11140s {

    /* JADX INFO: renamed from: vf */
    public static final ConcurrentHashMap<ViewGroup, Object> f51085vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static final Object f51083a = new Object();

    /* JADX INFO: renamed from: t */
    public static volatile boolean f51084t = false;

    private C11140s() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m54623vf(WeakReference<ViewGroup> weakReference, InterfaceC10011t interfaceC10011t) {
        if (weakReference == null || interfaceC10011t == null) {
            return;
        }
        ViewGroup viewGroup = weakReference.get();
        if (!C9411r.m44716vf(viewGroup)) {
            m54621vf(viewGroup, false);
            return;
        }
        f51085vf.put(viewGroup, interfaceC10011t);
        if (f51084t) {
            m54621vf(viewGroup, false);
            return;
        }
        synchronized (C11140s.class) {
            try {
                if (f51084t) {
                    m54621vf(viewGroup, false);
                } else {
                    f51084t = true;
                    C9400jq.m44657w().postDelayed(new Runnable() { // from class: com.byazt.zn.s.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C11140s.m54618t();
                        }
                    }, 50L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54625vf(View view) {
        if (view == null) {
            return false;
        }
        Object tag = view.getTag(2114387349);
        if (tag instanceof Map) {
            Object obj = ((Map) tag).get("is_shake_efficient");
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static void m54621vf(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("is_shake_efficient", Boolean.valueOf(z));
        Object tag = viewGroup.getTag(2114387349);
        if (tag != null) {
            try {
                if (!(tag instanceof HashMap)) {
                    return;
                }
            } catch (Throwable th) {
                C8826qa.m41125dt("TTShakeChecker", th.getMessage());
                m54620vf(2114387349, th.getMessage());
                return;
            }
        }
        viewGroup.setTag(2114387349, map);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54620vf(final int i, final String str) {
        C10940a.m53409t().mo49490vf(new InterfaceC7545vf() { // from class: com.byazt.zn.s.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("shake_tag", i);
                    jSONObject.put(MUSAppMonitor.ERROR_MSG, str);
                } catch (Throwable unused) {
                }
                return C10935a.m53374a().m53397vf("stats_shake_tag_key").m53378a(jSONObject.toString());
            }
        }, "stats_shake_tag_key", false);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54622vf(WeakReference<ViewGroup> weakReference, float f, float f2, long j) {
        if (weakReference == null) {
            return;
        }
        ViewGroup viewGroup = weakReference.get();
        if (C9411r.m44716vf(viewGroup) && m54624vf(f, f2, j)) {
            f51085vf.put(viewGroup, f51083a);
            if (f51084t) {
                return;
            }
            synchronized (C11140s.class) {
                try {
                    if (f51084t) {
                        return;
                    }
                    f51084t = true;
                    C9400jq.m44657w().postDelayed(new Runnable() { // from class: com.byazt.zn.s.3
                        @Override // java.lang.Runnable
                        public void run() {
                            C11140s.m54617dt();
                        }
                    }, 50L);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m54624vf(float f, float f2, long j) {
        if (f == -1.0f) {
            return true;
        }
        if (f < 0.0f) {
            return false;
        }
        if (f == 0.0f && f2 == 2.1474836E9f) {
            return true;
        }
        if (f2 <= f) {
            return false;
        }
        float fCurrentTimeMillis = (System.currentTimeMillis() - j) / 1000.0f;
        return fCurrentTimeMillis >= f && fCurrentTimeMillis <= f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m54618t() {
        ConcurrentHashMap<ViewGroup, Object> concurrentHashMap = f51085vf;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        int iM54244i = C11112ab.m54244i(C9390c.getContext());
        Iterator<ViewGroup> it = concurrentHashMap.keySet().iterator();
        int i = Integer.MAX_VALUE;
        ViewGroup viewGroup = null;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ViewGroup next = it.next();
            if (next != null) {
                Rect rect = new Rect();
                if (!next.getGlobalVisibleRect(rect)) {
                    f51085vf.remove(next);
                } else if (!C9411r.m44716vf(next)) {
                    f51085vf.remove(next);
                } else {
                    int i2 = iM54244i / 2;
                    int i3 = rect.bottom;
                    int i4 = i3 <= i2 ? i2 - i3 : Integer.MAX_VALUE;
                    int i5 = rect.top;
                    int i6 = i5 >= i2 ? i5 - i2 : Integer.MAX_VALUE;
                    if (i3 > i2 && i5 < i2) {
                        viewGroup = next;
                        break;
                    }
                    int iMin = Math.min(i6, i4);
                    if (iMin < i) {
                        viewGroup = next;
                        i = iMin;
                    } else if (iMin == i) {
                        viewGroup2 = next;
                    }
                }
            }
        }
        if (viewGroup == null) {
            return;
        }
        if (viewGroup2 != null) {
            Rect rect2 = new Rect();
            viewGroup.getGlobalVisibleRect(rect2);
            Rect rect3 = new Rect();
            viewGroup2.getGlobalVisibleRect(rect3);
            if (rect2.top >= rect3.top) {
                viewGroup2 = viewGroup;
            }
        }
        ConcurrentHashMap<ViewGroup, Object> concurrentHashMap2 = f51085vf;
        InterfaceC10011t interfaceC10011t = concurrentHashMap2.get(viewGroup2) instanceof InterfaceC10011t ? (InterfaceC10011t) concurrentHashMap2.get(viewGroup2) : null;
        m54621vf(viewGroup2, true);
        concurrentHashMap2.clear();
        f51084t = false;
        if (interfaceC10011t != null) {
            interfaceC10011t.mo34602vf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
    /* JADX INFO: renamed from: dt */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m54617dt() {
        ConcurrentHashMap<ViewGroup, Object> concurrentHashMap = f51085vf;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        int iM54244i = C11112ab.m54244i(C9390c.getContext());
        Iterator<ViewGroup> it = concurrentHashMap.keySet().iterator();
        int i = Integer.MAX_VALUE;
        ViewGroup viewGroup = null;
        ViewGroup viewGroup2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ViewGroup next = it.next();
            if (next != null) {
                Rect rect = new Rect();
                if (!next.getGlobalVisibleRect(rect)) {
                    f51085vf.remove(next);
                } else if (!C9411r.m44716vf(next)) {
                    f51085vf.remove(next);
                } else {
                    int i2 = iM54244i / 2;
                    int i3 = rect.bottom;
                    int i4 = i3 <= i2 ? i2 - i3 : Integer.MAX_VALUE;
                    int i5 = rect.top;
                    int i6 = i5 >= i2 ? i5 - i2 : Integer.MAX_VALUE;
                    if (i3 > i2 && i5 < i2) {
                        viewGroup = next;
                        break;
                    }
                    int iMin = Math.min(i6, i4);
                    if (iMin < i) {
                        viewGroup = next;
                        i = iMin;
                    } else if (iMin == i) {
                        viewGroup2 = next;
                    }
                }
            }
        }
        if (viewGroup == null) {
            return;
        }
        if (viewGroup2 != null) {
            Rect rect2 = new Rect();
            viewGroup.getGlobalVisibleRect(rect2);
            Rect rect3 = new Rect();
            viewGroup2.getGlobalVisibleRect(rect3);
            if (rect2.top >= rect3.top) {
                viewGroup2 = viewGroup;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= viewGroup2.getChildCount()) {
                break;
            }
            Object tag = viewGroup2.getChildAt(i7).getTag(2114387349);
            if (tag instanceof Map) {
                Object obj = ((Map) tag).get("click_listener");
                C10012vf c10012vf = obj instanceof C10012vf ? (C10012vf) obj : null;
                if (c10012vf != null) {
                    HashMap map = new HashMap();
                    map.put("click_type", 2);
                    C8154vf c8154vf = (C8154vf) c10012vf.m48344vf(C8154vf.class);
                    c8154vf.m36853vf(map);
                    c8154vf.m36849vf();
                    c10012vf.onClick(viewGroup2);
                    break;
                }
                i7++;
            }
        }
        f51085vf.clear();
        f51084t = false;
    }
}
