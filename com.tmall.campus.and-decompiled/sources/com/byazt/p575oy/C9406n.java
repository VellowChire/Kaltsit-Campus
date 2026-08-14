package com.byazt.p575oy;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p281bi.C7239a;
import com.byazt.p481ki.InterfaceC8624t;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p562oh.C9289dt;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ukq.InterfaceC10229vf;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.n */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 48})
public class C9406n {

    /* JADX INFO: renamed from: y */
    public Function<SparseArray<Object>, Object> f41863y;

    /* JADX INFO: renamed from: dt */
    public static final C9406n f41855dt = new C9406n();

    /* JADX INFO: renamed from: mj */
    public static int f41857mj = -1;

    /* JADX INFO: renamed from: g */
    public static String f41856g = "ext_plugin";

    /* JADX INFO: renamed from: vf */
    public volatile Function<SparseArray<Object>, Object> f41861vf = null;

    /* JADX INFO: renamed from: a */
    public volatile Function<SparseArray<Object>, Object> f41858a = null;

    /* JADX INFO: renamed from: t */
    public volatile Function<SparseArray<Object>, Object> f41860t = null;

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f41859i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f41862w = new AtomicBoolean(false);

    private C9406n() {
    }

    /* JADX INFO: renamed from: vf */
    public static C9406n m44688vf() {
        return f41855dt;
    }

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> m44693vf(int i) {
        try {
            if (C9414td.m44760vf() && i == 10003) {
                return m44685mj();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static int m44682a() {
        if (f41857mj == -1) {
            f41857mj = m44688vf().m44689w().intValue();
        }
        return f41857mj;
    }

    /* JADX INFO: renamed from: w */
    private Integer m44689w() {
        Function<SparseArray<Object>, Object> functionM44684g = m44684g();
        if (functionM44684g != null) {
            Object objApply = functionM44684g.apply(C9289dt.m43885vf().m43888vf(1004).m43890vf(Integer.class).m43887a());
            if (objApply instanceof Integer) {
                return (Integer) objApply;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: mj */
    private Function<SparseArray<Object>, Object> m44685mj() {
        InterfaceC8624t interfaceC8624t = (InterfaceC8624t) C9619dt.getService("pitaya");
        if (interfaceC8624t == null || !interfaceC8624t.isPitayaEnvAvailable()) {
            C8826qa.m41125dt(f41856g, "can use pitaya false");
            return null;
        }
        if (!m44691dt() || m44689w().intValue() < 1100) {
            return null;
        }
        if (this.f41860t == null) {
            synchronized (C9406n.class) {
                try {
                    if (this.f41860t == null) {
                        Function<SparseArray<Object>, Object> functionM44684g = m44684g();
                        if (functionM44684g != null) {
                            Object objApply = functionM44684g.apply(C9289dt.m43885vf().m43888vf(10003).m43890vf(Function.class).m43887a());
                            if (objApply instanceof Function) {
                                this.f41860t = (Function) objApply;
                            }
                        }
                    }
                } catch (Throwable th) {
                    C8826qa.m41125dt(f41856g, "getBridge:" + th.getMessage());
                } finally {
                }
            }
        }
        return this.f41860t;
    }

    /* JADX INFO: renamed from: t */
    public static void m44686t() {
        if (C9390c.m44357a().m52217ab()) {
            Bundle bundle = new Bundle();
            Bundle bundleM44687vf = m44687vf(C9420y.m44864qa().m44925ot());
            if (bundleM44687vf != null) {
                bundle.putBundle("com.byted.csj.ext", bundleM44687vf);
            }
            C9420y.m44864qa().m44944vf(bundle);
            return;
        }
        JSONObject jSONObjectM44964xj = C9420y.m44864qa().m44964xj();
        if (jSONObjectM44964xj != null) {
            jSONObjectM44964xj.remove("com.byted.csj.ext");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Bundle m44687vf(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", str);
            String strM44690y = m44690y();
            if (TextUtils.isEmpty(strM44690y)) {
                return null;
            }
            bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, strM44690y);
            bundle.putString(PluginConstants.KEY_SDK_VERSION, m44683a(C9414td.f41936w));
            return bundle;
        } catch (Throwable th) {
            C8826qa.m41125dt(f41856g, "error:" + th.getMessage());
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    private static String m44690y() {
        return (String) C9420y.m44864qa().m44907jr().apply(C9289dt.m43885vf().m43888vf(8).m43890vf(String.class).m43889vf(0, "com.byted.csj.ext").m43887a());
    }

    /* JADX INFO: renamed from: a */
    public static String m44683a(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(".");
            }
        }
        String string = sb.toString();
        if (i < 100 || i >= 1000) {
            return string;
        }
        return "0." + string;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m44691dt() {
        try {
        } catch (Throwable th) {
            C8826qa.m41125dt(f41856g, "pit_ext_error:" + th.getMessage());
        }
        if (!C9390c.m44357a().m52217ab()) {
            return false;
        }
        if (this.f41859i.get()) {
            return true;
        }
        if (this.f41862w.compareAndSet(false, true)) {
            final Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
            Object objApply = functionM44907jr.apply(C9289dt.m43885vf().m43888vf(6).m43890vf(Boolean.class).m43889vf(0, "com.byted.csj.ext").m43887a());
            if (objApply != null && ((Boolean) objApply).booleanValue()) {
                Object objApply2 = functionM44907jr.apply(C9289dt.m43885vf().m43888vf(7).m43890vf(Boolean.class).m43889vf(0, "com.byted.csj.ext").m43887a());
                if (objApply2 != null && ((Boolean) objApply2).booleanValue()) {
                    this.f41859i.set(true);
                    this.f41862w.set(false);
                    return true;
                }
                C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.oy.n.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C9406n.this.m44694vf(functionM44907jr, true);
                    }
                });
            } else {
                this.f41862w.set(false);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC10229vf m44692i() {
        if (C7239a.m29908vf(C9390c.m44357a().m52431yq()) && m44691dt()) {
            return (InterfaceC10229vf) C9619dt.getService("alog");
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private Function<SparseArray<Object>, Object> m44684g() {
        ClassLoader classLoader;
        try {
            if (this.f41863y == null && (classLoader = (ClassLoader) C9420y.m44864qa().m44907jr().apply(C9289dt.m43885vf().m43888vf(4).m43890vf(ClassLoader.class).m43889vf(0, "com.byted.csj.ext").m43887a())) != null) {
                this.f41863y = (Function) classLoader.loadClass("com.byted.csj.ext_impl.ServiceManager").getConstructor(new Class[0]).newInstance(new Object[0]);
            }
            return this.f41863y;
        } catch (Throwable th) {
            C8826qa.m41125dt(f41856g, "getServiceManager:" + th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m44694vf(Function<SparseArray<Object>, Object> function, boolean z) {
        try {
            if (this.f41859i.get()) {
                return true;
            }
            if (!z) {
                this.f41862w.set(true);
            }
            Object objApply = function.apply(C9289dt.m43885vf().m43888vf(5).m43890vf(Boolean.class).m43889vf(0, "com.byted.csj.ext").m43887a());
            boolean zBooleanValue = objApply != null ? ((Boolean) objApply).booleanValue() : false;
            this.f41859i.set(zBooleanValue);
            this.f41862w.set(false);
            return zBooleanValue;
        } catch (Throwable th) {
            C8826qa.m41125dt(f41856g, SymbolExpUtil.SYMBOL_COLON + th.getMessage());
            return false;
        }
    }
}
