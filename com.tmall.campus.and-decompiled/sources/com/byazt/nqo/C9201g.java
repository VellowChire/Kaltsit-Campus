package com.byazt.nqo;

import android.view.View;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nqo.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C9201g {

    /* JADX INFO: renamed from: a */
    public static volatile Class<?> f40909a;

    /* JADX INFO: renamed from: dt */
    public static boolean f40910dt;

    /* JADX INFO: renamed from: i */
    public static boolean f40911i;

    /* JADX INFO: renamed from: t */
    public static Method f40912t;

    /* JADX INFO: renamed from: vf */
    public static volatile Class<?> f40913vf;

    /* JADX INFO: renamed from: vf */
    public static void m43329vf(JSONObject jSONObject, View view, int i) {
        if (jSONObject == null || view == null) {
            return;
        }
        int i2 = 0;
        View view2 = view;
        while (view2 != null) {
            int i3 = i2 + 1;
            if (i2 >= i) {
                return;
            }
            try {
                String name = view2.getClass().getName();
                if (m43330vf(view2)) {
                    jSONObject.put("list_component_type", name);
                    jSONObject.put("adapter_position", m43328vf(view2, m43327a(view2, view)));
                    return;
                } else if (view2 instanceof AbsListView) {
                    jSONObject.put("list_component_type", name);
                    jSONObject.put("adapter_position", ((AbsListView) view2).getPositionForView(view));
                    return;
                } else {
                    Object parent = view2.getParent();
                    view2 = parent instanceof View ? (View) parent : null;
                    i2 = i3;
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43330vf(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            Class<?> cls = f40913vf;
            Class<?> cls2 = RecyclerView.class;
            if (cls == null) {
                try {
                    int i = RecyclerView.HORIZONTAL;
                    try {
                        f40913vf = cls2;
                    } catch (Throwable unused) {
                    }
                    cls = cls2;
                } catch (Throwable unused2) {
                }
            }
            if (cls != null && cls.isInstance(obj)) {
                return true;
            }
            Class<?> cls3 = f40909a;
            if (cls3 == null) {
                try {
                    int i2 = RecyclerView.HORIZONTAL;
                    try {
                        f40909a = cls2;
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    cls2 = cls3;
                }
            } else {
                cls2 = cls3;
            }
            if (cls2 != null && cls2.isInstance(obj)) {
                return true;
            }
            obj.getClass().getMethod("getChildAdapterPosition", View.class);
            return true;
        } catch (Throwable unused5) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Integer m43328vf(Object obj, View view) {
        if (!f40910dt && !f40911i) {
            try {
                try {
                    f40912t = obj.getClass().getMethod("getChildAdapterPosition", View.class);
                } catch (NoSuchMethodException unused) {
                    f40911i = true;
                }
            } finally {
                f40910dt = true;
            }
        }
        Method method = f40912t;
        if (method != null && !f40911i) {
            try {
                Object objInvoke = method.invoke(obj, view);
                if (objInvoke instanceof Integer) {
                    return (Integer) objInvoke;
                }
            } catch (Throwable unused2) {
                f40911i = true;
                f40912t = null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static View m43327a(Object obj, View view) {
        if (obj != null && view != null) {
            View view2 = view;
            while (view2 != null) {
                Object parent = view2.getParent();
                if (parent == obj) {
                    return view2;
                }
                view2 = parent instanceof View ? (View) parent : null;
            }
        }
        return view;
    }
}
