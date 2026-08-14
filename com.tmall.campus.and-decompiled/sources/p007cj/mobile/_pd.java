package p007cj.mobile;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class _pd implements _eg {

    /* JADX INFO: renamed from: _a */
    public Context f2353_a;

    /* JADX INFO: renamed from: _b */
    public Class<?> f2354_b;

    /* JADX INFO: renamed from: _c */
    public Object f2355_c;

    public _pd(Context context) {
        this.f2353_a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.f2354_b = cls;
            this.f2355_c = cls.newInstance();
        } catch (Exception unused) {
        }
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        String str = "";
        try {
            try {
                str = (String) this.f2354_b.getMethod("getOAID", Context.class).invoke(this.f2355_c, this.f2353_a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (_a4Var != null) {
                _a4Var.mo379_a(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
