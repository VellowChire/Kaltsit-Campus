package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.C24367hv;
import com.xiaomi.push.C24368hw;
import com.xiaomi.push.C24373ia;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24379ig;
import com.xiaomi.push.C24380ih;
import com.xiaomi.push.C24381ii;
import com.xiaomi.push.C24383ik;
import com.xiaomi.push.C24385im;
import com.xiaomi.push.C24387io;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.InterfaceC24389iq;

/* JADX INFO: renamed from: com.xiaomi.push.service.bs */
/* JADX INFO: loaded from: classes8.dex */
public class C24485bs {
    /* JADX INFO: renamed from: a */
    public static InterfaceC24389iq m86214a(Context context, C24374ib c24374ib) {
        if (c24374ib.m85489b()) {
            return null;
        }
        byte[] bArrM85484a = c24374ib.m85484a();
        InterfaceC24389iq interfaceC24389iqM86215a = m86215a(c24374ib.m85471a(), c24374ib.f77432b);
        if (interfaceC24389iqM86215a != null) {
            C24388ip.m85765a(interfaceC24389iqM86215a, bArrM85484a);
        }
        return interfaceC24389iqM86215a;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC24389iq m86215a(EnumC24351hf enumC24351hf, boolean z) {
        switch (C24486bt.f78063a[enumC24351hf.ordinal()]) {
            case 1:
                return new C24379ig();
            case 2:
                return new C24385im();
            case 3:
                return new C24383ik();
            case 4:
                return new C24387io();
            case 5:
                return new C24381ii();
            case 6:
                return new C24367hv();
            case 7:
                return new C24373ia();
            case 8:
                return new C24380ih();
            case 9:
                if (z) {
                    return new C24377ie();
                }
                C24368hw c24368hw = new C24368hw();
                c24368hw.m85357a(true);
                return c24368hw;
            case 10:
                return new C24373ia();
            default:
                return null;
        }
    }
}
