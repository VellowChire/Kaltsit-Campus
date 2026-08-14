package com.kwad.sdk.core.request.model;

import android.content.Context;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.app.C14440b;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14517h;
import com.kwad.sdk.components.InterfaceC14525p;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15560ao;
import com.kwad.sdk.utils.C15575ba;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.utils.C15632t;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kwad.sdk.core.request.model.b */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C15125b extends C15131a {
    private static final AtomicBoolean aWP = new AtomicBoolean(false);
    private static volatile JSONArray aWQ;

    /* JADX INFO: renamed from: Np */
    public String f59634Np;

    /* JADX INFO: renamed from: Nq */
    public String f59635Nq;

    /* JADX INFO: renamed from: Nr */
    public String f59636Nr;

    /* JADX INFO: renamed from: Ns */
    public String f59637Ns;

    /* JADX INFO: renamed from: Nt */
    public String f59638Nt;

    /* JADX INFO: renamed from: Sp */
    public int f59639Sp;

    /* JADX INFO: renamed from: Sq */
    public int f59640Sq;
    public String aQZ;
    public String aRa;
    public String aWR;
    public String aWS;
    public String aWT;
    public String aWU;
    public String aWV;
    public int aWW;
    public int aWX;
    public String aWY;
    public String aWZ;
    public String aXa;
    public String aXb;
    public JSONArray aXc;
    public String aXd;
    public String aXe;
    public String aXg;
    public String aXh;
    public String aXi;

    @Deprecated
    public String aXk;
    public String aXl;
    public int aXm;
    public int apb;
    public int aqw;
    public int aqy;
    public String aqz;
    public String uaid;
    public int aXf = 0;
    public long aXj = 0;

    /* JADX INFO: renamed from: Nr */
    public static C15125b m68755Nr() {
        C15125b c15125b = new C15125b();
        try {
            c15125b.aRa = C15580bf.getOaid();
            c15125b.f59638Nt = C15580bf.getDeviceId();
            c15125b.f59634Np = C15594bt.m71225WK();
            c15125b.aqw = 1;
            c15125b.aqy = C15594bt.m71238WX();
            c15125b.f59636Nr = C15594bt.getOsVersion();
            c15125b.aXb = C15554ai.getEGid();
            if (C15554ai.m70881Vr()) {
                c15125b.aXd = C15554ai.m70880Vq();
            }
            if (C15554ai.m70882Vs() && !TextUtils.isEmpty(C15554ai.m70879Vp())) {
                c15125b.uaid = C15554ai.m70879Vp();
            }
            InterfaceC14517h interfaceC14517h = (InterfaceC14517h) C14513d.m67002f(InterfaceC14517h.class);
            if (interfaceC14517h != null) {
                c15125b.aXa = interfaceC14517h.mo63379qQ();
            }
            if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)) != null) {
                c15125b.aQZ = C15580bf.m71103dO(ServiceProvider.m70651Ud());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return c15125b;
    }

    /* JADX INFO: renamed from: h */
    public static C15125b m68759h(boolean z, int i) {
        C15125b c15125b = new C15125b();
        try {
            Context contextM70651Ud = ServiceProvider.m70651Ud();
            c15125b.aQZ = C15580bf.m71103dO(contextM70651Ud);
            c15125b.aWR = C15580bf.m71106dR(contextM70651Ud);
            c15125b.aWS = C15580bf.m71107dS(contextM70651Ud);
            c15125b.aWT = C15594bt.m71257ev(contextM70651Ud);
            c15125b.aRa = C15580bf.getOaid();
            c15125b.f59634Np = C15594bt.m71225WK();
            c15125b.f59635Nq = C15594bt.m71227WM();
            c15125b.aqw = 1;
            c15125b.aqy = C15594bt.m71238WX();
            c15125b.f59636Nr = C15594bt.getOsVersion();
            c15125b.aqz = C15626n.getLanguage();
            c15125b.f59639Sp = C15626n.getScreenHeight(contextM70651Ud);
            c15125b.f59640Sq = C15626n.getScreenWidth(contextM70651Ud);
            c15125b.aWW = C15626n.m71403dd(contextM70651Ud);
            c15125b.aWX = C15626n.m71404de(contextM70651Ud);
            c15125b.aWY = C15580bf.m71104dP(contextM70651Ud);
            if (z) {
                c15125b.aXc = m68757ca(contextM70651Ud);
            }
            c15125b.aXm = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70159Gl();
            c15125b.aXe = C15594bt.m71237WW();
            if (C15554ai.m70881Vr()) {
                c15125b.aXd = C15554ai.m70880Vq();
            }
            if (C15554ai.m70882Vs() && !TextUtils.isEmpty(C15554ai.m70879Vp())) {
                c15125b.uaid = C15554ai.m70879Vp();
            }
            c15125b.f59638Nt = C15580bf.getDeviceId();
            c15125b.aXj = C15594bt.m71226WL();
            c15125b.aWZ = C15594bt.m71235WU();
            c15125b.aXb = C15554ai.getEGid();
            InterfaceC14517h interfaceC14517h = (InterfaceC14517h) C14513d.m67002f(InterfaceC14517h.class);
            if (interfaceC14517h != null) {
                c15125b.aXa = interfaceC14517h.mo63379qQ();
            }
            c15125b.apb = C15594bt.m71236WV();
            try {
                C14994c.m68243W("DeviceInfo", m68756a((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class), c15125b, contextM70651Ud));
            } catch (Exception unused) {
            }
            c15125b.aXe = C15594bt.m71237WW();
            c15125b.aXf = i;
            if (m68753FM() && C14440b.m66581HO() != null) {
                c15125b.aXg = C14440b.m66581HO().getVersion(contextM70651Ud, "com.smile.gifmaker");
                c15125b.aXh = C14440b.m66581HO().getVersion(contextM70651Ud, "com.kuaishou.nebula");
                c15125b.aXi = C14440b.m66581HO().getVersion(contextM70651Ud, "com.tencent.mm");
            }
            c15125b.f59637Ns = C15594bt.m71233WS();
            c15125b.aWV = C15560ao.m70983dx(contextM70651Ud);
            c15125b.aXl = C15594bt.m71266iq("/data/data");
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return c15125b;
    }

    /* JADX INFO: renamed from: i */
    public final void m68760i(boolean z, int i) {
        JSONArray jSONArray;
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (TextUtils.isEmpty(this.aQZ)) {
            this.aQZ = C15580bf.m71103dO(contextM70651Ud);
        }
        if (TextUtils.isEmpty(this.aWR)) {
            this.aWR = C15580bf.m71106dR(contextM70651Ud);
        }
        if (TextUtils.isEmpty(this.aWS)) {
            this.aWS = C15580bf.m71107dS(contextM70651Ud);
        }
        if (TextUtils.isEmpty(this.aWT)) {
            this.aWT = C15594bt.m71257ev(contextM70651Ud);
        }
        if (TextUtils.isEmpty(this.aRa)) {
            this.aRa = C15580bf.getOaid();
        }
        if (TextUtils.isEmpty(this.aWY)) {
            this.aWY = C15580bf.m71104dP(contextM70651Ud);
        }
        if (TextUtils.isEmpty(this.f59638Nt)) {
            this.f59638Nt = C15580bf.getDeviceId();
        }
        if (z && ((jSONArray = this.aXc) == null || jSONArray.length() == 0)) {
            this.aXc = m68757ca(contextM70651Ud);
        }
        this.aXf = i;
    }

    /* JADX INFO: renamed from: FM */
    private static boolean m68753FM() {
        return ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70134FM();
    }

    /* JADX INFO: renamed from: FN */
    private static boolean m68754FN() {
        return ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70135FN();
    }

    /* JADX INFO: renamed from: a */
    private static String m68756a(InterfaceC15528f interfaceC15528f, C15125b c15125b, Context context) {
        StringBuilder sb = new StringBuilder("i=");
        sb.append(interfaceC15528f.getAppId());
        sb.append(",n=");
        sb.append(interfaceC15528f.getAppName());
        sb.append(",external:");
        sb.append(interfaceC15528f.mo70114Fu());
        sb.append(",v1:");
        sb.append(interfaceC15528f.getApiVersion());
        sb.append(",v2:5.4.10.2");
        sb.append(",d:");
        sb.append(c15125b.f59638Nt);
        sb.append(",dh:");
        String str = c15125b.f59638Nt;
        sb.append(str != null ? Integer.valueOf(str.hashCode()) : "");
        sb.append(",b:5560136");
        sb.append(",p:");
        sb.append(C15575ba.isInMainProcess(context));
        sb.append(",dy:");
        sb.append(C14250a.ayN);
        String string = sb.toString();
        if (m68754FN()) {
            return string;
        }
        return string + ",o:" + c15125b.aRa;
    }

    /* JADX INFO: renamed from: ca */
    private static JSONArray m68757ca(Context context) {
        if (aWP.compareAndSet(false, true)) {
            InterfaceC14525p interfaceC14525p = (InterfaceC14525p) C14513d.m67002f(InterfaceC14525p.class);
            C14994c.m68247d("DeviceInfo", "getAppList: OptDataFetchComponent: " + interfaceC14525p);
            if (interfaceC14525p != null && C15632t.m71425UK()) {
                interfaceC14525p.mo60089a(context, new InterfaceC15341a<JSONArray>() { // from class: com.kwad.sdk.core.request.model.b.1
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(JSONArray jSONArray) {
                        m68761g(jSONArray);
                    }

                    /* JADX INFO: renamed from: g */
                    private static void m68761g(JSONArray jSONArray) {
                        JSONArray unused = C15125b.aWQ = jSONArray;
                    }
                });
            }
        }
        JSONArray jSONArray = aWQ;
        if (jSONArray == null) {
            return null;
        }
        aWQ = null;
        return jSONArray;
    }
}
