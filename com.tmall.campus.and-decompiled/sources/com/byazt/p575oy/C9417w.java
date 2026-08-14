package com.byazt.p575oy;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.cxp.C7461dt;
import com.byazt.mad.C8891dt;
import com.byazt.p364fe.C7763dt;
import com.byazt.p479kg.C8607vf;
import com.byazt.p479kg.C8609y;
import com.byazt.p479kg.InterfaceC8604i;
import com.byazt.p479kg.InterfaceC8605mj;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8811fo;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p667sy.C10075vf;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11126ju;
import com.byazt.p817zn.C11135p;
import com.byazt.p817zn.C11137pw;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.C11144vf;
import com.byazt.wft.C10438t;
import com.byazt.xjb.C10735vf;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 80})
public class C9417w {

    /* JADX INFO: renamed from: a */
    public String f41998a;

    /* JADX INFO: renamed from: dt */
    public C11144vf.a f41999dt;

    /* JADX INFO: renamed from: t */
    public AtomicBoolean f42000t;

    /* JADX INFO: renamed from: vf */
    public volatile String f42001vf;

    /* JADX INFO: renamed from: com.byazt.oy.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 37, 480})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public static final C9417w f42009vf = new C9417w();
    }

    private C9417w() {
        this.f42001vf = null;
        this.f41998a = null;
        this.f42000t = new AtomicBoolean(false);
        m44839vf(C9390c.getContext());
    }

    /* JADX INFO: renamed from: vf */
    private void m44839vf(Context context) {
        C7763dt c7763dtM44880cz = C9420y.m44864qa().m44880cz();
        C8609y c8609y = new C8609y("164362", "unionser_slardar_applog");
        if (c7763dtM44880cz != null) {
            boolean zIsCanUsePhoneState = c7763dtM44880cz.isCanUsePhoneState();
            c8609y.m39863dt(zIsCanUsePhoneState);
            if (!zIsCanUsePhoneState) {
                c8609y.m39857a(c7763dtM44880cz.getDevImei());
            }
            c8609y.m39883t(c7763dtM44880cz.isCanUseWifiState());
            c8609y.m39870i(c7763dtM44880cz.isCanUseAndroidId());
            if (C9414td.m44762y()) {
                c8609y.m39890vf(c7763dtM44880cz.getAndroidId());
            }
        }
        c8609y.m39892w(!C10096vf.m49110a());
        c8609y.m39889vf(new InterfaceC8605mj() { // from class: com.byazt.oy.w.1
            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: vf */
            public String mo39820vf(Context context2) {
                return C8806c.m40977a(context2);
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: vf */
            public boolean mo39825vf() {
                return C9390c.m44357a().m52293if();
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: a */
            public boolean mo39817a() {
                return C11126ju.m54400vf();
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: t */
            public Looper mo39819t() {
                return C8811fo.m41000vf().getLooper();
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: dt */
            public Looper mo39818dt() {
                return C8811fo.m41000vf().getLooper();
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: vf */
            public String mo39821vf(String str) {
                return C11137pw.m54608vf(str);
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: vf */
            public JSONObject mo39822vf(JSONObject jSONObject) {
                if (jSONObject != null) {
                    JSONArray jSONArrayM54636vf = C11143tn.m54636vf(C10735vf.m52727i());
                    try {
                        if (jSONArrayM54636vf.length() != 0) {
                            jSONObject.put("ipv6_list", jSONArrayM54636vf);
                        }
                    } catch (Exception unused) {
                    }
                }
                return jSONObject;
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: vf */
            public void mo39824vf(String[] strArr, int[] iArr, boolean z) {
                C10075vf.m49046vf().m49050vf(iArr);
            }

            @Override // com.byazt.p479kg.InterfaceC8605mj
            /* JADX INFO: renamed from: vf */
            public void mo39823vf(JSONObject jSONObject, JSONObject jSONObject2) {
                C10944h.m53426vf().m53492vf(jSONObject, jSONObject2);
            }
        });
        c8609y.m39856a(C9390c.m44357a().m52260fj());
        c8609y.m39887vf(true);
        c8609y.m39855a(0);
        m44842y();
        C8607vf.m39844vf(context, c8609y);
        HashMap map = new HashMap();
        String strM44925ot = C9420y.m44864qa().m44925ot();
        map.put("host_appid", TextUtils.isEmpty(strM44925ot) ? "164362" : strM44925ot);
        map.put("is_plugin", Boolean.valueOf(C9414td.m44760vf()));
        map.put(PluginConstants.KEY_SDK_VERSION, "7.6.1.1");
        map.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
        map.put("sdk_api_version", C9414td.f41932i);
        map.put("channel", C9414td.m44761w());
        if (C9390c.m44357a().m52324mg()) {
            map.put("use_apm_sdk", "1");
        }
        C8607vf.m39850vf((HashMap<String, Object>) map);
        this.f41999dt = new C11144vf.a() { // from class: com.byazt.oy.w.2
            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppExit() {
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppStart() {
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppBackground() {
                C8607vf.m39835h();
            }

            @Override // com.byazt.p817zn.C11144vf.a
            public void onAppForeground() {
                C8607vf.m39839lg();
            }
        };
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t != null) {
            c11144vfM44932t.m54668vf(this.f41999dt);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m44842y() {
        final boolean zM44919mj = C9420y.m44864qa().m44919mj();
        boolean zM44968y = C9420y.m44864qa().m44968y();
        C8607vf.m39851vf(zM44919mj && !zM44968y);
        final boolean zM44895fo = C9420y.m44864qa().m44895fo();
        C8607vf.m39845vf(new InterfaceC8604i() { // from class: com.byazt.oy.w.3
            @Override // com.byazt.p479kg.InterfaceC8604i
            /* JADX INFO: renamed from: vf */
            public void mo39816vf(InterfaceC8604i.vf vfVar) {
                if (vfVar != null) {
                    C11135p.m54465vf(vfVar.f38158vf);
                }
                if (zM44895fo || !zM44919mj || C9417w.this.f42000t.get()) {
                    return;
                }
                C9417w.this.m44840vf(new C8891dt(vfVar));
            }
        });
        if (zM44968y) {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.oy.w.4
                @Override // java.lang.Runnable
                public void run() {
                    C9417w.this.m44840vf(new C8891dt(C11135p.m54458t(((InterfaceC9824t) C9619dt.getService("embed_applog")).getOAID(false))));
                }
            });
        } else {
            if (zM44895fo || !zM44919mj) {
                return;
            }
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.oy.w.5
                @Override // java.lang.Runnable
                public void run() {
                    if (C9417w.this.f42000t.get()) {
                        return;
                    }
                    C9417w.this.m44840vf(new C8891dt("timeout"));
                }
            }, C3774b.f5560a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m44840vf(C8891dt c8891dt) {
        this.f42000t.set(true);
        C11135p.m54464vf(c8891dt);
    }

    /* JADX INFO: renamed from: vf */
    public static C9417w m44837vf() {
        return vf.f42009vf;
    }

    /* JADX INFO: renamed from: a */
    public void m44843a() {
        C8607vf.m39851vf(C9420y.m44864qa().m44919mj());
        C8607vf.m39843vf();
    }

    /* JADX INFO: renamed from: t */
    public String m44847t() {
        if (TextUtils.isEmpty(this.f42001vf)) {
            this.f42001vf = C8607vf.m39834g();
            C10438t.m50957t(16, this.f42001vf);
            C7461dt.m31667vf().m31681fo(this.f42001vf == null ? "" : this.f42001vf);
        }
        return this.f42001vf;
    }

    public int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: dt */
    public String m44844dt() {
        if (TextUtils.isEmpty(this.f41998a)) {
            this.f41998a = C8607vf.m39854z();
        }
        return this.f41998a;
    }

    /* JADX INFO: renamed from: i */
    public String m44845i() {
        return (String) C8607vf.m39842vf("sdk_version_name", "");
    }

    /* JADX INFO: renamed from: w */
    public String m44849w() {
        return "164362";
    }

    /* JADX INFO: renamed from: mj */
    public String m44846mj() {
        return "unionser_slardar_applog";
    }

    /* JADX INFO: renamed from: vf */
    public void m44848vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        C8607vf.m39831a(str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m44836a(String str, JSONObject jSONObject) {
        C8607vf.m39848vf(str, jSONObject);
    }
}
