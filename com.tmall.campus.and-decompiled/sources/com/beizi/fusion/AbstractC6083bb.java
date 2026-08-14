package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6336kd;

/* JADX INFO: renamed from: com.beizi.fusion.bb */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6083bb {

    /* JADX INFO: renamed from: a */
    protected Context f23200a;

    public AbstractC6083bb(Context context) {
        this.f23200a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public void mo19385a(String str, InterfaceC6195fb interfaceC6195fb, InterfaceC6628ua interfaceC6628ua) {
        m20129a(str, interfaceC6195fb, interfaceC6628ua, "101,1001");
    }

    /* JADX INFO: renamed from: a */
    public void m20129a(String str, InterfaceC6195fb interfaceC6195fb, InterfaceC6628ua interfaceC6628ua, String str2) {
        if (TextUtils.isEmpty(str)) {
            m20128a(EnumC6445nm.ERROR_INVALID_URL, interfaceC6628ua);
            return;
        }
        if (interfaceC6195fb == null) {
            m20128a(EnumC6445nm.ERROR_NULL_MODEL_BUILD, interfaceC6628ua);
            return;
        }
        C6010an c6010an = new C6010an(this.f23200a, true);
        c6010an.m23766a(str2);
        String strMo21184a = interfaceC6195fb.mo21184a();
        if (AbstractC6495pg.m23786a(strMo21184a)) {
            c6010an.m21482a(str, ((InterfaceC6336kd) C6229gh.m21489a().m25701b(this.f23200a)).mo21205b(strMo21184a.getBytes(), str2, InterfaceC6336kd.a.NOT_APPEND, true), interfaceC6628ua);
        } else {
            m20128a(EnumC6445nm.ERROR_EMPTY_CONTENT, interfaceC6628ua);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20128a(EnumC6445nm enumC6445nm, InterfaceC6628ua interfaceC6628ua) {
        if (interfaceC6628ua != null) {
            interfaceC6628ua.mo19408a(enumC6445nm);
        }
    }
}
