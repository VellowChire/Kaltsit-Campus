package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24396ix;
import com.xiaomi.push.C24407jh;

/* JADX INFO: renamed from: com.xiaomi.push.ip */
/* JADX INFO: loaded from: classes8.dex */
public class C24388ip {
    /* JADX INFO: renamed from: a */
    public static short m85764a(Context context, C24374ib c24374ib) {
        return (short) (C24318g.m84963a(context, c24374ib.f77431b, false).m84975a() + (C24172ai.m84027b(context) ? 4 : 0) + (C24172ai.m84026a(context) ? 8 : 0));
    }

    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> void m85765a(T t, byte[] bArr) {
        if (bArr == null) {
            throw new C24394iv("the message byte is empty.");
        }
        new C24393iu(new C24407jh.a(true, true, bArr.length)).m85786a(t, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static <T extends InterfaceC24389iq<T, ?>> byte[] m85766a(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new C24395iw(new C24396ix.a()).m85787a(t);
        } catch (C24394iv e) {
            AbstractC24090b.m83712a("convertThriftObjectToBytes catch TException.", e);
            return null;
        }
    }
}
