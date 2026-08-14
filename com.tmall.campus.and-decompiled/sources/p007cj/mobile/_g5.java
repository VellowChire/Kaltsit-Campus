package p007cj.mobile;

import android.content.Context;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.oaid.OaidManager;

/* JADX INFO: loaded from: classes.dex */
public final class _g5 implements _eg {

    /* JADX INFO: renamed from: _a */
    public Context f1061_a;

    /* JADX INFO: renamed from: cj.mobile._g5$_a */
    public class C1541_a implements InvocationHandler {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _a4 f1062_a;

        public C1541_a(_a4 _a4Var) {
            this.f1062_a = _a4Var;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String str;
            StringBuilder sb;
            try {
                if ("OnSupport".equals(method.getName())) {
                    Object objInvoke = objArr[1].getClass().getMethod("getOAID", new Class[0]).invoke(objArr[1], new Object[0]);
                    str = objInvoke != null ? (String) objInvoke : "";
                    _a4 _a4Var = this.f1062_a;
                    if (_a4Var != null) {
                        _a4Var.mo379_a(str);
                    }
                    sb = new StringBuilder();
                    sb.append("initOaid msa oaid 1: ");
                } else {
                    if (!"onSupport".equals(method.getName())) {
                        return null;
                    }
                    Object objInvoke2 = objArr[0].getClass().getMethod("getOAID", new Class[0]).invoke(objArr[0], new Object[0]);
                    str = objInvoke2 != null ? (String) objInvoke2 : "";
                    _a4 _a4Var2 = this.f1062_a;
                    if (_a4Var2 != null) {
                        _a4Var2.mo379_a(str);
                    }
                    sb = new StringBuilder();
                    sb.append("initOaid msa oaid 2: ");
                }
                sb.append(str);
                Logger.m1203d(OaidManager.TAG, sb.toString());
                return null;
            } catch (Exception e) {
                StringBuilder sbM779_a = _ib.m779_a("initOaid msa oaid getOAID() error： ");
                sbM779_a.append(e.getMessage());
                Logger.m1203d(OaidManager.TAG, sbM779_a.toString());
                return null;
            }
        }
    }

    public _g5(Context context) {
        this.f1061_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        try {
            Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
            Class.forName("com.bun.miitmdid.interfaces.IIdentifierListener");
            try {
                Class<?> cls = Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
                Class<?> cls2 = Class.forName("com.bun.miitmdid.interfaces.IIdentifierListener");
                cls.getMethod("InitSdk", Context.class, Boolean.TYPE, cls2).invoke(null, this.f1061_a, Boolean.TRUE, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new C1541_a(_a4Var)));
            } catch (Exception e) {
                StringBuilder sbM779_a = _ib.m779_a("initOaid msa oaid class error： ");
                sbM779_a.append(e.getMessage());
                Logger.m1203d(OaidManager.TAG, sbM779_a.toString());
            }
        } catch (Throwable unused) {
            if (_a4Var != null) {
                _a4Var.mo379_a("");
            }
        }
    }
}
