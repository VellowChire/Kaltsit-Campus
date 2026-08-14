package com.kwad.sdk.p1147e;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.e.b */
/* JADX INFO: loaded from: classes5.dex */
public class C15333b implements InterfaceC15332a {
    private static volatile C15333b bgt;
    private static InterfaceC15334c bgu;

    private C15333b() {
    }

    /* JADX INFO: renamed from: QY */
    public static synchronized C15333b m69903QY() {
        try {
            if (bgt == null) {
                synchronized (C15333b.class) {
                    try {
                        if (bgt == null) {
                            bgt = new C15333b();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return bgt;
    }

    /* JADX INFO: renamed from: a */
    public static void m69906a(InterfaceC15334c interfaceC15334c) {
        bgu = interfaceC15334c;
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getIMEI() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getIMEI();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getOaid() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getOaid();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QO */
    public final String mo69893QO() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69893QO();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getMac() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getMac();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QP */
    public final String mo69894QP() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69894QP();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QQ */
    public final String mo69895QQ() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69895QQ();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QR */
    public final String mo69896QR() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69896QR();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getIccId() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getIccId();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QS */
    public final String mo69897QS() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69897QS();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QT */
    public final String mo69898QT() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69898QT();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QU */
    public final String mo69899QU() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69899QU();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getDeviceId() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getDeviceId();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getIp() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getIp();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QV */
    public final String mo69900QV() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69900QV();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getLocation() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getLocation();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QW */
    public final String mo69901QW() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69901QW();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    /* JADX INFO: renamed from: QX */
    public final String mo69902QX() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.mo69902QX();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getSdkVersion() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getSdkVersion();
        }
        return m69904QZ();
    }

    @Override // com.kwad.sdk.p1147e.InterfaceC15332a
    public final String getAppId() {
        InterfaceC15334c interfaceC15334c = bgu;
        if (interfaceC15334c != null) {
            return interfaceC15334c.getAppId();
        }
        return m69904QZ();
    }

    /* JADX INFO: renamed from: QZ */
    private static String m69904QZ() {
        return m69905a(false, "", 2);
    }

    /* JADX INFO: renamed from: a */
    public static String m69905a(boolean z, Object obj, int i) {
        HashMap map = new HashMap();
        map.put("userSet", String.valueOf(z));
        map.put("value", obj);
        map.put("errorCode", String.valueOf(i));
        return new JSONObject((Map<?, ?>) map).toString();
    }
}
