package com.amap.api.col.p094s;

import android.content.Context;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.s.dp */
/* JADX INFO: compiled from: BinaryRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4213dp extends AbstractC4168by {

    /* JADX INFO: renamed from: a */
    public Context f8764a;

    /* JADX INFO: renamed from: b */
    public C4173cc f8765b;

    /* JADX INFO: renamed from: c */
    public byte[] f8766c;

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo5980b();

    public AbstractC4213dp(Context context, C4173cc c4173cc) {
        if (context != null) {
            this.f8764a = context.getApplicationContext();
        }
        this.f8765b = c4173cc;
        m6508q();
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        String strM5925f = C4161br.m5925f(this.f8764a);
        String strM5991a = C4164bu.m5991a();
        String strM5993a = C4164bu.m5993a(this.f8764a, strM5991a, "key=".concat(String.valueOf(strM5925f)));
        HashMap map = new HashMap();
        map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM5991a);
        map.put("key", strM5925f);
        map.put("scode", strM5993a);
        return map;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public final byte[] mo5810g() {
        byte[] bArr = this.f8766c;
        if (bArr != null) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(m6425z());
            byteArrayOutputStream.write(m6426A());
            byteArrayOutputStream.write(m6423B());
            byteArrayOutputStream.write(m6427C());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.f8766c = byteArray;
            return byteArray;
        } catch (Throwable th) {
            try {
                C4194cx.m6297a(th, "bre", "geb");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C4194cx.m6297a(th2, "bre", "geb");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C4194cx.m6297a(th3, "bre", "geb");
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static byte[] m6425z() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(C4174cd.m6162a("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C4194cx.m6297a(th, "bre", "gbh");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C4194cx.m6297a(th2, "bre", "gbh");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C4194cx.m6297a(th3, "bre", "gbh");
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final byte[] m6426A() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            Context context = this.f8764a;
            C4173cc c4173cc = this.f8765b;
            byte[] bArrM5996a = C4164bu.m5996a(context, c4173cc != null && "navi".equals(c4173cc.m6130b()));
            byteArrayOutputStream.write(m6424a(bArrM5996a));
            byteArrayOutputStream.write(bArrM5996a);
            byte[] bArrM6162a = C4174cd.m6162a(mo5981d());
            if (bArrM6162a != null && bArrM6162a.length > 0) {
                byteArrayOutputStream.write(m6424a(bArrM6162a));
                byteArrayOutputStream.write(bArrM6162a);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrM6162a2 = C4174cd.m6162a(m6428j());
            if (bArrM6162a2 != null && bArrM6162a2.length > 0) {
                byteArrayOutputStream.write(m6424a(bArrM6162a2));
                byteArrayOutputStream.write(bArrM6162a2);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C4194cx.m6297a(th, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    C4194cx.m6297a(th2, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C4194cx.m6297a(th3, "bre", "gred");
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final String m6428j() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.f8765b.m6132d(), this.f8765b.m6130b());
    }

    /* JADX INFO: renamed from: d */
    public String mo5981d() {
        return XStateConstants.VALUE_SSR_PV;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6424a(byte[] bArr) {
        return C4174cd.m6161a(bArr.length);
    }

    /* JADX INFO: renamed from: B */
    public static byte[] m6423B() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{0});
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C4194cx.m6297a(th, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    C4194cx.m6297a(th2, "bre", "grrd");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C4194cx.m6297a(th3, "bre", "grrd");
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final byte[] m6427C() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrMo5980b = mo5980b();
            if (bArrMo5980b != null && bArrMo5980b.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrM5997a = C4164bu.m5997a(bArrMo5980b);
                byteArrayOutputStream.write(m6424a(bArrM5997a));
                byteArrayOutputStream.write(bArrM5997a);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                C4194cx.m6297a(th, "bre", "gred");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                C4194cx.m6297a(th2, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C4194cx.m6297a(th3, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    C4194cx.m6297a(th4, "bre", "gred");
                }
            }
        }
    }
}
