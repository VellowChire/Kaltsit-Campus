package com.byazt.p520mg;

import com.byazt.p505ln.C8826qa;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.mg.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1719, 63})
public class C8930a implements InterfaceC9823s {

    /* JADX INFO: renamed from: a */
    public Method f39612a;

    /* JADX INFO: renamed from: dt */
    public Method f39613dt;

    /* JADX INFO: renamed from: i */
    public Method f39614i;

    /* JADX INFO: renamed from: t */
    public Method f39615t;

    /* JADX INFO: renamed from: vf */
    public Class f39616vf;

    /* JADX INFO: renamed from: w */
    public boolean f39617w;

    @Override // com.byazt.p634rp.InterfaceC9823s
    public void set(String str, String str2) {
    }

    public C8930a() {
        try {
            Class<?> clsLoadClass = getClass().getClassLoader().loadClass("android.os.SystemProperties");
            this.f39616vf = clsLoadClass;
            Method declaredMethod = clsLoadClass.getDeclaredMethod("get", String.class);
            this.f39612a = declaredMethod;
            declaredMethod.setAccessible(true);
            this.f39617w = true;
        } catch (Exception unused) {
            this.f39616vf = null;
            this.f39617w = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private Method m41757vf(String str, Class<?>... clsArr) {
        try {
            Method declaredMethod = this.f39616vf.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private <T> T m41756vf(Method method, String str) {
        if (method == null) {
            return null;
        }
        try {
            return (T) method.invoke(this.f39616vf, str);
        } catch (Exception e) {
            C8826qa.m41122a("SystemPropRefect", "invoke failed", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41758vf() {
        return this.f39617w;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public String get(String str) {
        return (String) m41756vf(this.f39612a, str);
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public int getInt(String str) {
        if (this.f39615t == null) {
            this.f39615t = m41757vf("getInt", String.class, Integer.TYPE);
        }
        Integer num = (Integer) m41756vf(this.f39615t, str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public long getLong(String str) {
        if (this.f39613dt == null) {
            this.f39613dt = m41757vf("getLong", String.class, Long.TYPE);
        }
        Long l = (Long) m41756vf(this.f39613dt, str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public boolean getBoolean(String str) {
        if (this.f39614i == null) {
            this.f39614i = m41757vf("getBoolean", String.class, Boolean.TYPE);
        }
        Boolean bool = (Boolean) m41756vf(this.f39614i, str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
