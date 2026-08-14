package p007cj.mobile;

import android.app.Activity;
import android.os.Build;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class _ad {

    /* JADX INFO: renamed from: _c */
    public static volatile boolean f242_c;

    /* JADX INFO: renamed from: _d */
    public static Class<?> f243_d;

    /* JADX INFO: renamed from: _e */
    public static Method f244_e;

    /* JADX INFO: renamed from: _f */
    public static Method f245_f;

    /* JADX INFO: renamed from: _g */
    public static Method f246_g;

    /* JADX INFO: renamed from: _h */
    public static Integer f247_h;

    /* JADX INFO: renamed from: _a */
    public Object f248_a;

    /* JADX INFO: renamed from: _b */
    public Object f249_b;

    /* JADX INFO: renamed from: cj.mobile._ad$_a */
    public class C1453_a implements InvocationHandler {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Runnable f250_a;

        public C1453_a(Runnable runnable) {
            this.f250_a = runnable;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2 = null;
            if (method.getDeclaringClass() == Object.class) {
                String name = method.getName();
                if ("hashCode".equals(name)) {
                    return Integer.valueOf(System.identityHashCode(obj));
                }
                if ("equals".equals(name)) {
                    if (objArr != null && objArr.length > 0) {
                        obj2 = objArr[0];
                    }
                    return Boolean.valueOf(obj == obj2);
                }
                if (AtomString.ATOM_toString.equals(name)) {
                    return _ad.f243_d.getName() + "@Proxy";
                }
            }
            if ("onBackInvoked".equals(method.getName())) {
                try {
                    this.f250_a.run();
                } catch (Throwable unused) {
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m393_a() {
        if (f242_c) {
            return;
        }
        synchronized (_ad.class) {
            try {
                if (f242_c) {
                    return;
                }
                f242_c = true;
                try {
                    Class<?> cls = Class.forName("android.window.OnBackInvokedDispatcher");
                    f243_d = Class.forName("android.window.OnBackInvokedCallback");
                    f244_e = Activity.class.getMethod("getOnBackInvokedDispatcher", new Class[0]);
                    f245_f = cls.getMethod("registerOnBackInvokedCallback", Integer.TYPE, f243_d);
                    f246_g = cls.getMethod("unregisterOnBackInvokedCallback", f243_d);
                    try {
                        f247_h = Integer.valueOf(cls.getField("PRIORITY_DEFAULT").getInt(null));
                    } catch (Throwable unused) {
                        f247_h = null;
                    }
                } catch (Throwable unused2) {
                    f243_d = null;
                    f244_e = null;
                    f245_f = null;
                    f246_g = null;
                    f247_h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m394_a(Activity activity, Runnable runnable) {
        Method method;
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        m393_a();
        if (f243_d == null || (method = f244_e) == null || f245_f == null) {
            return;
        }
        try {
            Object objInvoke = method.invoke(activity, new Object[0]);
            this.f248_a = objInvoke;
            if (objInvoke == null) {
                return;
            }
            this.f249_b = Proxy.newProxyInstance(activity.getClass().getClassLoader(), new Class[]{f243_d}, new C1453_a(runnable));
            Integer num = f247_h;
            f245_f.invoke(this.f248_a, Integer.valueOf(num != null ? num.intValue() : 0), this.f249_b);
        } catch (Throwable unused) {
            this.f248_a = null;
            this.f249_b = null;
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m395_b() {
        if (Build.VERSION.SDK_INT < 33 || this.f248_a == null || this.f249_b == null) {
            return;
        }
        m393_a();
        Method method = f246_g;
        if (method == null) {
            this.f248_a = null;
            this.f249_b = null;
        } else {
            try {
                method.invoke(this.f248_a, this.f249_b);
            } catch (Throwable unused) {
            }
            this.f248_a = null;
            this.f249_b = null;
        }
    }
}
