package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.xiaomi.push.aw */
/* JADX INFO: loaded from: classes8.dex */
public class C24186aw implements InterfaceC24182as {

    /* JADX INFO: renamed from: a */
    public Context f76104a;

    /* JADX INFO: renamed from: a */
    public Class<?> f76105a;

    /* JADX INFO: renamed from: a */
    public Object f76106a;

    /* JADX INFO: renamed from: a */
    public Method f76107a = null;

    /* JADX INFO: renamed from: b */
    public Method f76108b = null;

    /* JADX INFO: renamed from: c */
    public Method f76109c = null;

    /* JADX INFO: renamed from: d */
    public Method f76110d = null;

    public C24186aw(Context context) {
        this.f76104a = context;
        m84087a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m84087a(Context context) {
        try {
            Class<?> clsM86352a = C24526t.m86352a(context, "com.android.id.impl.IdProviderImpl");
            this.f76105a = clsM86352a;
            this.f76106a = clsM86352a.newInstance();
            this.f76107a = this.f76105a.getMethod("getUDID", Context.class);
            this.f76108b = this.f76105a.getMethod("getOAID", Context.class);
            this.f76109c = this.f76105a.getMethod("getVAID", Context.class);
            this.f76110d = this.f76105a.getMethod("getAAID", Context.class);
        } catch (Exception e) {
            AbstractC24090b.m83712a("miui load class error", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84088a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName());
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public String mo84065a() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final String m84089a(Context context, Method method) {
        Object obj = this.f76106a;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception e) {
            AbstractC24090b.m83712a("miui invoke error", e);
            return null;
        }
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public boolean mo84068a() {
        return (this.f76105a == null || this.f76106a == null) ? false : true;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: b */
    public String mo84069b() {
        return m84089a(this.f76104a, this.f76108b);
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: c */
    public String mo84071c() {
        return m84089a(this.f76104a, this.f76109c);
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: d */
    public String mo84072d() {
        return m84089a(this.f76104a, this.f76110d);
    }
}
