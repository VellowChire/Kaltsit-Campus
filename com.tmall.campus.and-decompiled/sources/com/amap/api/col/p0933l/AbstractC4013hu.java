package com.amap.api.col.p0933l;

import android.content.Context;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.3l.hu */
/* JADX INFO: compiled from: BinaryRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4013hu extends AbstractC3951fm {

    /* JADX INFO: renamed from: a */
    protected Context f7255a;

    /* JADX INFO: renamed from: b */
    protected C3956fr f7256b;

    /* JADX INFO: renamed from: c */
    protected byte[] f7257c;

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo4349c();

    /* JADX INFO: renamed from: d */
    public abstract byte[] mo4350d();

    /* JADX INFO: renamed from: f */
    public boolean mo4979f() {
        return true;
    }

    /* JADX INFO: renamed from: h */
    public boolean mo4981h() {
        return false;
    }

    public AbstractC4013hu(Context context, C3956fr c3956fr) {
        if (context != null) {
            this.f7255a = context.getApplicationContext();
        }
        this.f7256b = c3956fr;
        setBinary(true);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getParams() {
        String strM4293f = C3945fg.m4293f(this.f7255a);
        String strM4359a = C3947fi.m4359a();
        String strM4361a = C3947fi.m4361a(this.f7255a, strM4359a, "key=".concat(String.valueOf(strM4293f)));
        HashMap map = new HashMap();
        map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
        map.put("key", strM4293f);
        map.put("scode", strM4361a);
        return map;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final byte[] getEntityBytes() {
        byte[] bArr = this.f7257c;
        if (bArr != null) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(m4975i());
            byteArrayOutputStream.write(m4976j());
            byteArrayOutputStream.write(m4977k());
            byteArrayOutputStream.write(m4978l());
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            this.f7257c = byteArray;
            return byteArray;
        } catch (Throwable th) {
            try {
                C3984gs.m4765a(th, "bre", "geb");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C3984gs.m4765a(th2, "bre", "geb");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C3984gs.m4765a(th3, "bre", "geb");
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static byte[] m4975i() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(C3957fs.m4537a("PANDORA$"));
            byteArrayOutputStream.write(new byte[]{1});
            byteArrayOutputStream.write(new byte[]{0});
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C3984gs.m4765a(th, "bre", "gbh");
                try {
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    C3984gs.m4765a(th2, "bre", "gbh");
                    return null;
                }
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C3984gs.m4765a(th3, "bre", "gbh");
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private byte[] m4976j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{3});
            if (mo4979f()) {
                Context context = this.f7255a;
                boolean zMo4981h = mo4981h();
                C3956fr c3956fr = this.f7256b;
                byte[] bArrM4364a = C3947fi.m4364a(context, zMo4981h, c3956fr != null && "navi".equals(c3956fr.m4505a()));
                byteArrayOutputStream.write(m4974a(bArrM4364a));
                byteArrayOutputStream.write(bArrM4364a);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrM4537a = C3957fs.m4537a(mo4351e());
            if (bArrM4537a != null && bArrM4537a.length > 0) {
                byteArrayOutputStream.write(m4974a(bArrM4537a));
                byteArrayOutputStream.write(bArrM4537a);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            byte[] bArrM4537a2 = C3957fs.m4537a(mo4980g());
            if (bArrM4537a2 != null && bArrM4537a2.length > 0) {
                byteArrayOutputStream.write(m4974a(bArrM4537a2));
                byteArrayOutputStream.write(bArrM4537a2);
            } else {
                byteArrayOutputStream.write(new byte[]{0, 0});
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                C3984gs.m4765a(th, "bre", "gpd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    C3984gs.m4765a(th2, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C3984gs.m4765a(th3, "bre", "gred");
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public String mo4980g() {
        return String.format("platform=Android&sdkversion=%s&product=%s", this.f7256b.m4508c(), this.f7256b.m4505a());
    }

    /* JADX INFO: renamed from: e */
    public String mo4351e() {
        return XStateConstants.VALUE_SSR_PV;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4974a(byte[] bArr) {
        return C3957fs.m4536a(bArr.length);
    }

    /* JADX INFO: renamed from: k */
    private byte[] m4977k() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrMo4349c = mo4349c();
            if (bArrMo4349c != null && bArrMo4349c.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byteArrayOutputStream.write(m4974a(bArrMo4349c));
                byteArrayOutputStream.write(bArrMo4349c);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                C3984gs.m4765a(th, "bre", "grrd");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                C3984gs.m4765a(th2, "bre", "grrd");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C3984gs.m4765a(th3, "bre", "grrd");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    C3984gs.m4765a(th4, "bre", "grrd");
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private byte[] m4978l() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArrMo4350d = mo4350d();
            if (bArrMo4350d != null && bArrMo4350d.length != 0) {
                byteArrayOutputStream.write(new byte[]{1});
                byte[] bArrM4365a = C3947fi.m4365a(bArrMo4350d);
                byteArrayOutputStream.write(m4974a(bArrM4365a));
                byteArrayOutputStream.write(bArrM4365a);
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(new byte[]{0});
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                C3984gs.m4765a(th, "bre", "gred");
            }
            return byteArray;
        } catch (Throwable th2) {
            try {
                C3984gs.m4765a(th2, "bre", "gred");
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    C3984gs.m4765a(th3, "bre", "gred");
                }
                return new byte[]{0};
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    C3984gs.m4765a(th4, "bre", "gred");
                }
            }
        }
    }
}
