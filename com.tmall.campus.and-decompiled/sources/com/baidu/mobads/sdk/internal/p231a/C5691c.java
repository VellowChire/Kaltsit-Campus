package com.baidu.mobads.sdk.internal.p231a;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import com.baidu.mobads.sdk.internal.C5743bv;
import com.baidu.mobads.sdk.internal.concrete.FragmentDelegate;
import com.baidu.mobads.sdk.internal.concrete.FragmentV4Delegate;
import com.baidu.mobads.sdk.internal.concrete.RLRecyclerViewDelegate;
import com.baidu.mobads.sdk.internal.concrete.RVAdapterDelegate;
import com.baidu.mobads.sdk.internal.concrete.RVViewHolderDelegate;
import com.baidu.mobads.sdk.internal.concrete.ViewCompatDelegate;
import com.baidu.mobads.sdk.internal.concrete.ViewPager2Delegate;
import com.baidu.mobads.sdk.internal.widget.ViewPager2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5691c implements InterfaceC5689a {

    /* JADX INFO: renamed from: a */
    public static final String f20988a = "ViewPager2";

    /* JADX INFO: renamed from: b */
    public static final String f20989b = "RVAdapter";

    /* JADX INFO: renamed from: c */
    public static final String f20990c = "RVViewHolder";

    /* JADX INFO: renamed from: d */
    public static final String f20991d = "ViewCompat";

    /* JADX INFO: renamed from: e */
    public static final String f20992e = "Fragment";

    /* JADX INFO: renamed from: f */
    public static final String f20993f = "FragmentV4";

    /* JADX INFO: renamed from: g */
    public static final String f20994g = "RLRecyclerView";

    /* JADX INFO: renamed from: h */
    public static final String f20995h = "p_e";

    /* JADX INFO: renamed from: i */
    private static final String f20996i = "p_init";

    /* JADX INFO: renamed from: j */
    private static final String f20997j = "p_set_class";

    /* JADX INFO: renamed from: k */
    private static final String f20998k = "e_t";

    /* JADX INFO: renamed from: l */
    private static final String f20999l = "e_n";

    /* JADX INFO: renamed from: m */
    private static final String f21000m = "e_a";

    /* JADX INFO: renamed from: n */
    private static final String f21001n = "e_r";

    /* JADX INFO: renamed from: o */
    private static final String f21002o = "e_d";

    /* JADX INFO: renamed from: p */
    private final IAdInterListener f21003p;

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public int getCode() {
        return 0;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Map<String, Object> getData() {
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getMessage() {
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getType() {
        return null;
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    public final Object handleEvent(String str, String str2, Object[] objArr) {
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public void setTarget(Object obj) {
    }

    /* JADX INFO: renamed from: a */
    public static C5691c m17873a(@NonNull IAdInterListener iAdInterListener, @NonNull InterfaceC5689a interfaceC5689a) {
        return new C5691c(iAdInterListener, interfaceC5689a);
    }

    private C5691c(@NonNull IAdInterListener iAdInterListener, @NonNull InterfaceC5689a interfaceC5689a) {
        this.f21003p = iAdInterListener;
        iAdInterListener.addEventListener(f20995h, new C5692d(this, interfaceC5689a));
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    @NonNull
    public IAdInterListener getDelegator() {
        return this.f21003p;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Object getTarget() {
        return this.f21003p;
    }

    /* JADX INFO: renamed from: a */
    public final void m17876a(String str) {
        this.f21003p.onAdTaskProcess(str);
    }

    /* JADX INFO: renamed from: a */
    public final Object m17875a(String str, Object... objArr) {
        HashMap map = new HashMap();
        map.put(f21000m, objArr);
        this.f21003p.onAdTaskProcess(str, map);
        return map.get(f21001n);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17874a(Object[] objArr, Class<?>... clsArr) {
        boolean z = objArr == null || objArr.length == 0;
        boolean z2 = clsArr == null || clsArr.length == 0;
        if (z && z2) {
            return true;
        }
        if (z || z2 || clsArr == null || objArr == null || clsArr.length != objArr.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (!clsArr[i].isInstance(objArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.a.c$a */
    public static class a implements IOAdEventListener {
        @Override // com.baidu.mobads.sdk.api.IOAdEventListener
        public void run(IOAdEvent iOAdEvent) {
            Map<String, Object> data;
            InterfaceC5689a interfaceC5689aM17877a;
            if (iOAdEvent != null) {
                try {
                    if (C5691c.f20995h.equals(iOAdEvent.getType()) && (data = iOAdEvent.getData()) != null && !data.isEmpty()) {
                        Object obj = data.get(C5691c.f20998k);
                        Object obj2 = data.get(C5691c.f20999l);
                        Object obj3 = data.get(C5691c.f21000m);
                        Object[] objArr = obj3 instanceof Object[] ? (Object[]) obj3 : null;
                        if ((obj2 instanceof String) && (obj instanceof String)) {
                            if (C5691c.f20996i.equals((String) obj2)) {
                                Object obj4 = data.get(C5691c.f21002o);
                                if (!(obj4 instanceof IAdInterListener) || (interfaceC5689aM17877a = m17877a((String) obj, (IAdInterListener) obj4, objArr)) == null) {
                                    return;
                                }
                                data.put(C5691c.f21001n, interfaceC5689aM17877a);
                                return;
                            }
                            if (C5691c.f20997j.equals((String) obj2) && (obj3 instanceof Map)) {
                                Map map = (Map) obj3;
                                map.put(C5691c.f20988a, ViewPager2.class);
                                map.put(C5691c.f20989b, RecyclerView.Adapter.class);
                                map.put(C5691c.f20990c, RecyclerView.ViewHolder.class);
                            }
                        }
                    }
                } catch (Throwable th) {
                    C5743bv.m18291a().m18300b(th.getMessage());
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private InterfaceC5689a m17877a(String str, @NonNull IAdInterListener iAdInterListener, Object[] objArr) {
            if (C5691c.f20988a.equals(str) && C5691c.m17874a(objArr, (Class<?>[]) new Class[]{Context.class})) {
                return new ViewPager2Delegate(iAdInterListener, (Context) objArr[0]);
            }
            if (C5691c.f20989b.equals(str)) {
                return new RVAdapterDelegate(iAdInterListener);
            }
            if (C5691c.f20990c.equals(str) && C5691c.m17874a(objArr, (Class<?>[]) new Class[]{View.class})) {
                return new RVViewHolderDelegate(iAdInterListener, (View) objArr[0]);
            }
            if (C5691c.f20991d.equals(str)) {
                return new ViewCompatDelegate(iAdInterListener);
            }
            if (C5691c.f20992e.equals(str)) {
                return new FragmentDelegate().setDispatcher(iAdInterListener);
            }
            if (C5691c.f20993f.equals(str)) {
                return new FragmentV4Delegate().setDispatcher(iAdInterListener);
            }
            if (C5691c.f20994g.equals(str)) {
                return new RLRecyclerViewDelegate(iAdInterListener, objArr);
            }
            return null;
        }
    }
}
