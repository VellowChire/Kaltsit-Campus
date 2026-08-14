package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.ay */
/* JADX INFO: loaded from: classes8.dex */
public class C24188ay implements InterfaceC24182as {

    /* JADX INFO: renamed from: a */
    public static volatile C24188ay f76112a;

    /* JADX INFO: renamed from: a */
    public int f76113a = C24187ax.f76111a;

    /* JADX INFO: renamed from: a */
    public InterfaceC24182as f76114a;

    public C24188ay(Context context) {
        this.f76114a = C24187ax.m84090a(context);
        AbstractC24090b.m83710a("create id manager is: " + this.f76113a);
    }

    /* JADX INFO: renamed from: a */
    public static C24188ay m84091a(Context context) {
        if (f76112a == null) {
            synchronized (C24188ay.class) {
                try {
                    if (f76112a == null) {
                        f76112a = new C24188ay(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f76112a;
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public String mo84065a() {
        return m84092a(this.f76114a.mo84065a());
    }

    /* JADX INFO: renamed from: a */
    public final String m84092a(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public void m84093a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String strMo84065a = mo84065a();
        if (!TextUtils.isEmpty(strMo84065a)) {
            map.put("udid", strMo84065a);
        }
        String strMo84069b = mo84069b();
        if (!TextUtils.isEmpty(strMo84069b)) {
            map.put("oaid", strMo84069b);
        }
        String strMo84071c = mo84071c();
        if (!TextUtils.isEmpty(strMo84071c)) {
            map.put("vaid", strMo84071c);
        }
        String strMo84072d = mo84072d();
        if (!TextUtils.isEmpty(strMo84072d)) {
            map.put("aaid", strMo84072d);
        }
        map.put("oaid_type", String.valueOf(this.f76113a));
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: a */
    public boolean mo84068a() {
        return this.f76114a.mo84068a();
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: b */
    public String mo84069b() {
        return m84092a(this.f76114a.mo84069b());
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: c */
    public String mo84071c() {
        return m84092a(this.f76114a.mo84071c());
    }

    @Override // com.xiaomi.push.InterfaceC24182as
    /* JADX INFO: renamed from: d */
    public String mo84072d() {
        return m84092a(this.f76114a.mo84072d());
    }
}
