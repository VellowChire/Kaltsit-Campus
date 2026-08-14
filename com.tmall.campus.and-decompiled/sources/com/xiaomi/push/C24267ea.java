package com.xiaomi.push;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.push.service.C24445ad;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.push.ea */
/* JADX INFO: loaded from: classes8.dex */
public final class C24267ea {

    /* JADX INFO: renamed from: a */
    public static volatile C24267ea f76467a;

    /* JADX INFO: renamed from: a */
    public int f76468a;

    /* JADX INFO: renamed from: a */
    public Context f76469a;

    /* JADX INFO: renamed from: a */
    public InterfaceC24271ee f76470a;

    /* JADX INFO: renamed from: a */
    public String f76471a;

    /* JADX INFO: renamed from: a */
    public HashMap<EnumC24269ec, InterfaceC24270ed> f76472a;

    /* JADX INFO: renamed from: b */
    public String f76473b;

    public C24267ea(Context context) {
        HashMap<EnumC24269ec, InterfaceC24270ed> map = new HashMap<>();
        this.f76472a = map;
        this.f76469a = context;
        map.put(EnumC24269ec.SERVICE_ACTION, new C24273eg());
        this.f76472a.put(EnumC24269ec.SERVICE_COMPONENT, new C24274eh());
        this.f76472a.put(EnumC24269ec.ACTIVITY, new C24264dy());
        this.f76472a.put(EnumC24269ec.PROVIDER, new C24272ef());
    }

    /* JADX INFO: renamed from: a */
    public static C24267ea m84676a(Context context) {
        if (f76467a == null) {
            synchronized (C24267ea.class) {
                try {
                    if (f76467a == null) {
                        f76467a = new C24267ea(context);
                    }
                } finally {
                }
            }
        }
        return f76467a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84678a(Context context) {
        return C24445ad.m85994a(context, context.getPackageName());
    }

    /* JADX INFO: renamed from: a */
    public int m84679a() {
        return this.f76468a;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC24271ee m84680a() {
        return this.f76470a;
    }

    /* JADX INFO: renamed from: a */
    public String m84681a() {
        return this.f76471a;
    }

    /* JADX INFO: renamed from: a */
    public void m84682a(int i) {
        this.f76468a = i;
    }

    /* JADX INFO: renamed from: a */
    public void m84683a(Context context, String str, int i, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            m84682a(i);
            C24173aj.m84029a(this.f76469a).m84034a(new RunnableC24268eb(this, str, context, str2, str3));
        } else {
            C24262dw.m84651a(context, "" + str, 1008, "A receive a incorrect message");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84684a(EnumC24269ec enumC24269ec, Context context, Intent intent, String str) {
        if (enumC24269ec != null) {
            this.f76472a.get(enumC24269ec).mo84658a(context, intent, str);
        } else {
            C24262dw.m84651a(context, "null", 1008, "A receive a incorrect message with empty type");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m84685a(EnumC24269ec enumC24269ec, Context context, C24265dz c24265dz) {
        this.f76472a.get(enumC24269ec).mo84659a(context, c24265dz);
    }

    /* JADX INFO: renamed from: a */
    public void m84686a(InterfaceC24271ee interfaceC24271ee) {
        this.f76470a = interfaceC24271ee;
    }

    /* JADX INFO: renamed from: a */
    public void m84687a(String str) {
        this.f76471a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m84688a(String str, String str2, int i, InterfaceC24271ee interfaceC24271ee) {
        m84687a(str);
        m84690b(str2);
        m84682a(i);
        m84686a(interfaceC24271ee);
    }

    /* JADX INFO: renamed from: b */
    public String m84689b() {
        return this.f76473b;
    }

    /* JADX INFO: renamed from: b */
    public void m84690b(String str) {
        this.f76473b = str;
    }
}
