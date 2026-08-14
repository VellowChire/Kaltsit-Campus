package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: renamed from: com.xiaomi.push.cz */
/* JADX INFO: loaded from: classes8.dex */
public class C24240cz {
    /* JADX INFO: renamed from: a */
    public static int m84389a(Context context, int i) {
        int iM85057a = C24335gq.m85057a(context);
        if (-1 == iM85057a) {
            return -1;
        }
        return (i * (iM85057a == 0 ? 13 : 11)) / 10;
    }

    /* JADX INFO: renamed from: a */
    public static int m84390a(EnumC24351hf enumC24351hf) {
        return C24277ek.m84697a(enumC24351hf.m85139a());
    }

    /* JADX INFO: renamed from: a */
    public static int m84391a(InterfaceC24389iq interfaceC24389iq, EnumC24351hf enumC24351hf) {
        int iM84697a;
        int iM84698a;
        switch (C24242da.f76273a[enumC24351hf.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return C24277ek.m84697a(enumC24351hf.m85139a());
            case 11:
                iM84697a = C24277ek.m84697a(enumC24351hf.m85139a());
                if (interfaceC24389iq != null) {
                    try {
                        if (interfaceC24389iq instanceof C24368hw) {
                            String str = ((C24368hw) interfaceC24389iq).f77349d;
                            if (!TextUtils.isEmpty(str) && C24277ek.m84698a(C24277ek.m84705a(str)) != -1) {
                                iM84698a = C24277ek.m84698a(C24277ek.m84705a(str));
                                return iM84698a;
                            }
                        } else if (interfaceC24389iq instanceof C24377ie) {
                            String str2 = ((C24377ie) interfaceC24389iq).f77465d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (C24277ek.m84698a(C24277ek.m84705a(str2)) != -1) {
                                    iM84697a = C24277ek.m84698a(C24277ek.m84705a(str2));
                                }
                                if (EnumC24361hp.UploadTinyData.equals(C24277ek.m84705a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        AbstractC24090b.m83718d("PERF_ERROR : parse Notification type error");
                        return iM84697a;
                    }
                }
                return iM84697a;
            case 12:
                iM84697a = C24277ek.m84697a(enumC24351hf.m85139a());
                if (interfaceC24389iq != null) {
                    try {
                        if (interfaceC24389iq instanceof C24373ia) {
                            String strM85458b = ((C24373ia) interfaceC24389iq).m85458b();
                            if (!TextUtils.isEmpty(strM85458b) && EnumC24286ev.m84772a(strM85458b) != -1) {
                                iM84697a = EnumC24286ev.m84772a(strM85458b);
                            }
                        } else if (interfaceC24389iq instanceof C24371hz) {
                            String strM85391a = ((C24371hz) interfaceC24389iq).m85391a();
                            if (!TextUtils.isEmpty(strM85391a) && EnumC24286ev.m84772a(strM85391a) != -1) {
                                iM84698a = EnumC24286ev.m84772a(strM85391a);
                                return iM84698a;
                            }
                        }
                    } catch (Exception unused2) {
                        AbstractC24090b.m83718d("PERF_ERROR : parse Command type error");
                    }
                }
                return iM84697a;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m84392a(String str, Context context, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int iM84389a = m84389a(context, i2);
        if (i != C24277ek.m84698a(EnumC24361hp.UploadTinyData)) {
            C24278el.m84713a(context.getApplicationContext()).m84715a(str, i, 1L, iM84389a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m84393a(String str, Context context, C24374ib c24374ib, int i) {
        EnumC24351hf enumC24351hfM85471a;
        if (context == null || c24374ib == null || (enumC24351hfM85471a = c24374ib.m85471a()) == null) {
            return;
        }
        int iM84390a = m84390a(enumC24351hfM85471a);
        if (i <= 0) {
            byte[] bArrM85766a = C24388ip.m85766a(c24374ib);
            i = bArrM85766a != null ? bArrM85766a.length : 0;
        }
        m84392a(str, context, iM84390a, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m84394a(String str, Context context, InterfaceC24389iq interfaceC24389iq, EnumC24351hf enumC24351hf, int i) {
        m84392a(str, context, m84391a(interfaceC24389iq, enumC24351hf), i);
    }

    /* JADX INFO: renamed from: a */
    public static void m84395a(String str, Context context, byte[] bArr) {
        if (context == null || bArr == null || bArr.length <= 0) {
            return;
        }
        C24374ib c24374ib = new C24374ib();
        try {
            C24388ip.m85765a(c24374ib, bArr);
            m84393a(str, context, c24374ib, bArr.length);
        } catch (C24394iv unused) {
            AbstractC24090b.m83710a("fail to convert bytes to container");
        }
    }
}
