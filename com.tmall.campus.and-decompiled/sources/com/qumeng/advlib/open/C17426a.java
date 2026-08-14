package com.qumeng.advlib.open;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.qumeng.advlib.common.C17417d;
import com.qumeng.advlib.common.C17418e;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.qma.C17440e;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;

/* JADX INFO: renamed from: com.qumeng.advlib.open.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17426a implements InterfaceC17427b {

    /* JADX INFO: renamed from: c */
    private Object f64920c;

    /* JADX INFO: renamed from: d */
    private long f64921d;

    /* JADX INFO: renamed from: e */
    private Context f64922e;

    /* JADX INFO: renamed from: f */
    private boolean f64923f;

    /* JADX INFO: renamed from: a */
    private String f64918a = "";

    /* JADX INFO: renamed from: b */
    private String f64919b = "";

    /* JADX INFO: renamed from: g */
    public boolean f64924g = true;

    /* JADX INFO: renamed from: com.qumeng.advlib.open.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f64925a;

        public a(Context context) {
            this.f64925a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C17426a.this.acquireOAID(this.f64925a);
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.open.a$b */
    public class b implements InvocationHandler {
        public b() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method != null) {
                try {
                    Object objInvoke = "OnSupport".equals(method.getName()) ? objArr[1].getClass().getMethod("getOAID", new Class[0]).invoke(objArr[1], new Object[0]) : "onSupport".equals(method.getName()) ? objArr[0].getClass().getMethod("getOAID", new Class[0]).invoke(objArr[0], new Object[0]) : null;
                    if (objInvoke instanceof String) {
                        C17426a.this.f64918a = (String) objInvoke;
                    }
                    if (TextUtils.isEmpty(C17426a.this.f64918a)) {
                        if (TextUtils.isEmpty(C17426a.this.f64919b)) {
                            C17426a.this.m76399a();
                        } else {
                            C17426a c17426a = C17426a.this;
                            c17426a.f64918a = c17426a.f64919b;
                        }
                    }
                } catch (Throwable th) {
                    C17426a c17426a2 = C17426a.this;
                    c17426a2.m76401a("oaid_ref_exp", c17426a2.f64920c, String.valueOf(th.getMessage()), method);
                    th.printStackTrace();
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.qumeng.advlib.open.a$c */
    public class c implements InterfaceC17429a {
        public c() {
        }

        @Override // com.qumeng.advlib.open.oaid.InterfaceC17429a
        /* JADX INFO: renamed from: a */
        public void mo76407a(Exception exc) {
        }

        @Override // com.qumeng.advlib.open.oaid.InterfaceC17429a
        /* JADX INFO: renamed from: a */
        public void mo76408a(String str) {
            C17426a.this.f64918a = str;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m76404b() {
        return false;
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void acquireOAID(Context context) {
        Class<?> cls;
        if (this.f64924g && !this.f64923f && TextUtils.isEmpty(this.f64919b) && TextUtils.isEmpty(this.f64918a)) {
            this.f64923f = true;
            this.f64922e = context;
            if (context != null) {
                if (this.f64921d == 0 || System.currentTimeMillis() - this.f64921d > 1000) {
                    try {
                        if (m76404b()) {
                            this.f64921d = System.currentTimeMillis();
                            this.f64920c = -1000;
                            m76399a();
                            return;
                        }
                        Class<?> cls2 = Class.forName(new String(Base64.decode("Y29tLmJ1bi5taWl0bWRpZC5jb3JlLk1kaWRTZGtIZWxwZXI", 3)));
                        try {
                            cls = Class.forName(new String(Base64.decode("Y29tLmJ1bi5taWl0bWRpZC5pbnRlcmZhY2VzLklJZGVudGlmaWVyTGlzdGVuZXI", 3)));
                        } catch (ClassNotFoundException unused) {
                            cls = Class.forName(new String(Base64.decode("Y29tLmJ1bi5zdXBwbGllci5JSWRlbnRpZmllckxpc3RlbmVy", 3)));
                        }
                        Object objNewProxyInstance = Proxy.newProxyInstance(context.getClassLoader(), new Class[]{cls}, new b());
                        C17417d c17417dM76331a = C17417d.m76319b(cls2).m76331a("InitSdk", context, Boolean.TRUE, objNewProxyInstance);
                        if (c17417dM76331a != null) {
                            this.f64920c = c17417dM76331a.m76339d();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                        m76401a("oaid_exception", this.f64920c, String.valueOf(th.getMessage()), null);
                    }
                    try {
                        Object obj = this.f64920c;
                        if (obj == null || ((obj instanceof Integer) && ((Integer) obj).intValue() != 1008610 && ((Integer) this.f64920c).intValue() != 1008614)) {
                            m76399a();
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    this.f64921d = System.currentTimeMillis();
                }
            }
        }
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void asyncAcquireOAID(Context context) {
        C17418e.m76351a(new a(context));
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public String getOaid() {
        return this.f64918a;
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void setIsCanUseOaid(Context context, boolean z) {
        this.f64924g = z;
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void setOaid(String str) {
        if (TextUtils.isEmpty(str) || m76402a(str)) {
            return;
        }
        this.f64919b = str;
        if (TextUtils.isEmpty(this.f64918a)) {
            this.f64918a = this.f64919b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m76399a() {
        if (TextUtils.isEmpty(this.f64918a)) {
            C17440e.m76453a(this.f64922e).mo76411a(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m76401a(String str, Object obj, String str2, Method method) {
        try {
            HashMap map = new HashMap();
            map.put("op1", str);
            map.put("opt_oaid_code", "" + obj);
            if (!TextUtils.isEmpty(str2)) {
                map.put("op2", str2);
            }
            if (method != null) {
                map.put("opt_reflect_method", method.toString());
            }
            C17418e.m76354b(this.f64922e, "init_oaid", map);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m76402a(String str) {
        return str.equals("00000000000000000000000000000000") || str.equals("00000000-0000-0000-0000-000000000000");
    }
}
