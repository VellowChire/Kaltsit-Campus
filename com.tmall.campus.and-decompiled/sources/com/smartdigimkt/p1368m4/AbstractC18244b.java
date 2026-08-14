package com.smartdigimkt.p1368m4;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4913q;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1332g4.C17995a;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1344i4.C18085c;
import com.smartdigimkt.p1344i4.C18086d;
import com.smartdigimkt.p1350j4.C18114f;
import com.smartdigimkt.p1356k4.C18151d;
import com.smartdigimkt.p1362l4.C18192a;
import com.smartdigimkt.p1362l4.C18193b;
import com.smartdigimkt.p1374n4.AbstractC18349d;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.AdError;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m4.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18244b {

    /* JADX INFO: renamed from: a */
    public String f67798a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18021b f67799b;

    /* JADX INFO: renamed from: c */
    public final C18114f f67800c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18349d f67801d;

    /* JADX INFO: renamed from: e */
    public C18085c f67802e;

    /* JADX INFO: renamed from: f */
    public C18192a f67803f;

    /* JADX INFO: renamed from: g */
    public long f67804g;

    /* JADX INFO: renamed from: h */
    public boolean f67805h;

    /* JADX INFO: renamed from: i */
    public long f67806i;

    public AbstractC18244b(AbstractC18349d abstractC18349d) {
        this.f67801d = abstractC18349d;
        C19229g c19229gM78213f = C19229g.m78213f();
        if (c19229gM78213f.f70881p == null) {
            synchronized (C19229g.f70854N) {
                try {
                    if (c19229gM78213f.f70881p == null) {
                        c19229gM78213f.f70881p = new C18114f(c19229gM78213f.f70868c);
                    }
                } finally {
                }
            }
        }
        this.f67800c = c19229gM78213f.f70881p;
    }

    /* JADX INFO: renamed from: a */
    public Object mo76527a(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public void mo77304a(int i) {
    }

    /* JADX INFO: renamed from: a */
    public void mo76529a(AdError adError) {
    }

    /* JADX INFO: renamed from: a */
    public boolean mo77308a() {
        return this instanceof C18246d;
    }

    /* JADX INFO: renamed from: b */
    public void mo76530b(AdError adError) {
    }

    /* JADX INFO: renamed from: b */
    public boolean mo77310b() {
        return this instanceof C18247e;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo77311b(int i) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m77302a(AbstractC18244b abstractC18244b, AbstractC18349d abstractC18349d, byte[] bArr) {
        abstractC18244b.getClass();
        if (abstractC18349d == null) {
            throw new IllegalArgumentException("reqEntity is null.");
        }
        if (TextUtils.isEmpty(abstractC18349d.mo76539k())) {
            throw new IllegalArgumentException("req url is null or empty.");
        }
        AbstractC18349d abstractC18349d2 = abstractC18244b.f67801d;
        int iMo76538j = abstractC18349d2 != null ? abstractC18349d2.mo76538j() : 2;
        if ((((iMo76538j == 1 || iMo76538j == 2) && iMo76538j != 2) ? "POST" : "GET").equals("POST") && bArr == null) {
            throw new IllegalArgumentException("req content is null when request method is POST.");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m77303b(AbstractC18244b abstractC18244b, C18151d c18151d, int i) {
        String str;
        boolean z;
        abstractC18244b.getClass();
        Throwable th = c18151d.f67492c;
        int i2 = c18151d.f67491b;
        String str2 = "";
        if (i2 != 0) {
            str = "code='" + String.valueOf(i2) + "', msg='" + (th + "") + DXBindingXConstant.SINGLE_QUOTE;
        } else {
            str = th + "";
        }
        String str3 = str;
        if ((th instanceof UnknownHostException) || (th instanceof ConnectException)) {
            z = true;
        } else {
            if (!(th instanceof SSLException) && !(th instanceof SocketException) && !(th instanceof SocketTimeoutException)) {
                boolean z2 = th instanceof ConnectTimeoutException;
            }
            z = false;
        }
        C17995a c17995aM77003a = AbstractC17996b.m77003a("90002", str3);
        Map map = c18151d.f67494e;
        if (map != null && !map.isEmpty() && c18151d.f67491b == 699) {
            try {
                List list = (List) map.get("Req-Next-Time");
                if (list != null && !list.isEmpty()) {
                    str2 = (String) list.get(0);
                }
                if (!TextUtils.isEmpty(str2)) {
                    abstractC18244b.f67804g = Long.parseLong(str2) * 1000;
                }
            } catch (Throwable unused) {
            }
        }
        abstractC18244b.m77306a(i, i2, str3, c17995aM77003a, true, z);
    }

    /* JADX INFO: renamed from: a */
    public static void m77301a(AbstractC18244b abstractC18244b, C18151d c18151d, int i) {
        String strM77268a;
        JSONObject jSONObject;
        String strTrim;
        abstractC18244b.getClass();
        int i2 = c18151d.f67491b;
        try {
            C18193b c18193b = c18151d.f67493d;
            if (c18193b == null) {
                strM77268a = "";
            } else if (abstractC18244b instanceof C18249g) {
                strM77268a = c18193b.m77268a(true);
            } else {
                strM77268a = c18193b.m77268a(false);
            }
            if (!abstractC18244b.mo77311b(i2) && (i2 == 201 || i2 == 204)) {
                abstractC18244b.mo77309b(i, abstractC18244b.mo76527a((Object) null));
                return;
            }
            if (abstractC18244b.mo77310b()) {
                if (!TextUtils.isEmpty(strM77268a)) {
                    strTrim = strM77268a.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                    strTrim = "";
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    abstractC18244b.mo77309b(i, abstractC18244b.mo76527a(jSONObjectOptJSONObject));
                    return;
                }
                abstractC18244b.m77305a(i, C4913q.f15306l, strTrim, AbstractC17996b.m77003a("90001", "code='" + String.valueOf(iOptInt) + "', msg='" + jSONObject.optString("msg") + DXBindingXConstant.SINGLE_QUOTE));
                return;
            }
            abstractC18244b.mo77309b(i, abstractC18244b.mo76527a(strM77268a != null ? strM77268a.trim() : null));
        } catch (Throwable th) {
            abstractC18244b.m77305a(i, i2, th.getMessage(), AbstractC17996b.m77003a("90002", th + ""));
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo77309b(int i, Object obj) {
        if (this.f67805h) {
            return;
        }
        this.f67805h = true;
        InterfaceC18021b interfaceC18021b = this.f67799b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76495a(i, obj);
        }
        m77307a(200, obj);
    }

    /* JADX INFO: renamed from: a */
    public void mo76528a(int i, InterfaceC18021b interfaceC18021b) {
        this.f67806i = System.currentTimeMillis();
        this.f67799b = interfaceC18021b;
        C18243a c18243a = new C18243a(this, i);
        if (mo77308a()) {
            C19202e.m78157a().m78161a(c18243a, 1);
        } else {
            C19202e.m78157a().m78161a(c18243a, 10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77305a(int i, int i2, String str, C17995a c17995a) {
        m77306a(i, i2, str, c17995a, true, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m77306a(int i, int i2, String str, C17995a c17995a, boolean z, boolean z2) {
        if (this.f67805h) {
            return;
        }
        this.f67805h = true;
        InterfaceC18021b interfaceC18021b = this.f67799b;
        if (interfaceC18021b != null) {
            interfaceC18021b.mo76496a(i, str, c17995a);
        }
        mo77304a(i2);
        if (z) {
            m77307a(i2, (Object) null);
        }
        if (z2) {
            mo76529a((AdError) c17995a);
        }
        mo76530b(c17995a);
    }

    /* JADX INFO: renamed from: a */
    public final void m77307a(int i, Object obj) {
        C18085c c18085c;
        if (this.f67800c == null || (c18085c = this.f67802e) == null) {
            return;
        }
        String str = c18085c.f67095b;
        String str2 = c18085c.f67094a;
        C18086d c18086d = new C18086d();
        if (obj != null && (C4875g.f14988c.equals(str2) || C4875g.f14989d.equals(str2))) {
            c18086d.f67101f = obj;
        }
        long j = this.f67804g;
        if (j > 0) {
            c18086d.f67098c = j;
        }
        c18086d.f67097b = i;
        c18086d.f67096a = str;
        this.f67800c.mo77199a(this.f67802e, c18086d);
    }
}
