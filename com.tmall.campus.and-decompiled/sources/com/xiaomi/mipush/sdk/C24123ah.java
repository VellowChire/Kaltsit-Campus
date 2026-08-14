package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24201bk;
import com.xiaomi.push.C24345h;
import com.xiaomi.push.C24366hu;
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
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ah */
/* JADX INFO: loaded from: classes8.dex */
public class C24123ah {
    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> C24374ib m83833a(Context context, T t, EnumC24351hf enumC24351hf) {
        return m83834a(context, t, enumC24351hf, !enumC24351hf.equals(EnumC24351hf.Registration), context.getPackageName(), C24138b.m83918a(context).m83920a());
    }

    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> C24374ib m83834a(Context context, T t, EnumC24351hf enumC24351hf, boolean z, String str, String str2) {
        return m83835a(context, t, enumC24351hf, z, str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> C24374ib m83835a(Context context, T t, EnumC24351hf enumC24351hf, boolean z, String str, String str2, boolean z2) {
        String str3;
        byte[] bArrM85766a = C24388ip.m85766a(t);
        if (bArrM85766a != null) {
            C24374ib c24374ib = new C24374ib();
            if (z) {
                String strM83936d = C24138b.m83918a(context).m83936d();
                if (TextUtils.isEmpty(strM83936d)) {
                    str3 = "regSecret is empty, return null";
                } else {
                    try {
                        bArrM85766a = C24345h.m85113b(C24201bk.m84183a(strM83936d), bArrM85766a);
                    } catch (Exception unused) {
                        AbstractC24090b.m83718d("encryption error. ");
                    }
                }
            }
            C24366hu c24366hu = new C24366hu();
            c24366hu.f77282a = 5L;
            c24366hu.f77283a = "fakeid";
            c24374ib.m85475a(c24366hu);
            c24374ib.m85477a(ByteBuffer.wrap(bArrM85766a));
            c24374ib.m85473a(enumC24351hf);
            c24374ib.m85486b(z2);
            c24374ib.m85485b(str);
            c24374ib.m85478a(z);
            c24374ib.m85476a(str2);
            return c24374ib;
        }
        str3 = "invoke convertThriftObjectToBytes method, return null.";
        AbstractC24090b.m83710a(str3);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC24389iq m83836a(Context context, C24374ib c24374ib) {
        byte[] bArrM85484a;
        if (c24374ib.m85489b()) {
            try {
                bArrM85484a = C24345h.m85112a(C24201bk.m84183a(C24138b.m83918a(context).m83936d()), c24374ib.m85484a());
            } catch (Exception e) {
                throw new C24156t("the aes decrypt failed.", e);
            }
        } else {
            bArrM85484a = c24374ib.m85484a();
        }
        InterfaceC24389iq interfaceC24389iqM83837a = m83837a(c24374ib.m85471a(), c24374ib.f77432b);
        if (interfaceC24389iqM83837a != null) {
            C24388ip.m85765a(interfaceC24389iqM83837a, bArrM85484a);
        }
        return interfaceC24389iqM83837a;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC24389iq m83837a(EnumC24351hf enumC24351hf, boolean z) {
        switch (C24124ai.f75943a[enumC24351hf.ordinal()]) {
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

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC24389iq<T, ?>> C24374ib m83838b(Context context, T t, EnumC24351hf enumC24351hf, boolean z, String str, String str2) {
        return m83835a(context, t, enumC24351hf, z, str, str2, false);
    }
}
