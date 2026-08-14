package com.byazt.uwb;

import android.content.Context;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7119w;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p480kh.C8613t;
import com.byazt.p575oy.C9416vf;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uwb.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, 1347, 63})
public class C10276a implements InterfaceC10281mj, InterfaceC10283vf {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "url")
    public String f46588a;

    /* JADX INFO: renamed from: c */
    @InterfaceC7307vf(m30656vf = "app_manage")
    public JSONObject f46589c;

    /* JADX INFO: renamed from: cp */
    @InterfaceC7307vf(m30656vf = "union_session_key")
    public String f46590cp;

    /* JADX INFO: renamed from: cz */
    @InterfaceC7307vf(m30656vf = MediationConstant.EXTRA_ADID)
    public String f46591cz;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "download_status_listener")
    public DownloadStatusChangeListener f46592dt;

    /* JADX INFO: renamed from: e */
    @InterfaceC7307vf(m30656vf = "market_url")
    public String f46593e;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "is_click_button")
    public volatile boolean f46594fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "is_open_market_intercept_for_dsp")
    public volatile boolean f46595g;

    /* JADX INFO: renamed from: h */
    @InterfaceC7307vf(m30656vf = "dialog_to_landing_page_convert")
    public InterfaceC9607vf f46596h;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "download_popup_manager")
    public C8613t f46597i;

    /* JADX INFO: renamed from: jq */
    @InterfaceC7307vf(m30656vf = "if_both_open")
    public int f46598jq;

    /* JADX INFO: renamed from: ju */
    @InterfaceC7307vf(m30656vf = "app")
    public JSONObject f46599ju;

    /* JADX INFO: renamed from: l */
    @InterfaceC7307vf(m30656vf = "download_conf")
    public JSONObject f46600l;

    /* JADX INFO: renamed from: lg */
    @InterfaceC7307vf(m30656vf = "pip_controller")
    public InterfaceC7747a f46601lg;

    /* JADX INFO: renamed from: ot */
    @InterfaceC7307vf(m30656vf = "enable_update_download_model")
    public boolean f46603ot;

    /* JADX INFO: renamed from: p */
    @InterfaceC7307vf(m30656vf = "req_id")
    public String f46604p;

    /* JADX INFO: renamed from: pw */
    public C7119w f46605pw;

    /* JADX INFO: renamed from: qa */
    @InterfaceC7307vf(m30656vf = "ext")
    public String f46606qa;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f46607t;

    /* JADX INFO: renamed from: td */
    public C7083i f46608td;

    /* JADX INFO: renamed from: tn */
    @InterfaceC7307vf(m30656vf = "not_valid_download_url")
    public boolean f46609tn;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "id")
    public String f46610vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f46611w;

    /* JADX INFO: renamed from: ww */
    public C7063c f46612ww;

    /* JADX INFO: renamed from: z */
    @InterfaceC7307vf(m30656vf = "download_url")
    public String f46614z;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public volatile boolean f46602mj = false;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "need_check_compliance")
    public int f46613y = 0;

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: B_ */
    public boolean mo28113B_() {
        return this.f46609tn;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: x_ */
    public boolean mo28500x_() {
        return this.f46598jq == 1;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: dt */
    public String mo28171dt() {
        return this.f46591cz;
    }

    /* JADX INFO: renamed from: i */
    public String m50283i() {
        return this.f46606qa;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: q_ */
    public JSONObject mo28351q_() {
        try {
            return new JSONObject(m50283i());
        } catch (JSONException unused) {
            return null;
        }
    }

    public Context getContext() {
        return this.f46611w;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m50286mj() {
        return this.f46602mj;
    }

    /* JADX INFO: renamed from: y */
    public String m50290y() {
        return this.f46607t;
    }

    /* JADX INFO: renamed from: g */
    public DownloadStatusChangeListener m50281g() {
        return this.f46592dt;
    }

    /* JADX INFO: renamed from: fo */
    public C8613t m50280fo() {
        return this.f46597i;
    }

    /* JADX INFO: renamed from: z */
    public int m50291z() {
        return this.f46613y;
    }

    /* JADX INFO: renamed from: l */
    public boolean m50285l() {
        return this.f46595g;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m50284ju() {
        return this.f46594fo;
    }

    /* JADX INFO: renamed from: h */
    public String m50282h() {
        return this.f46614z;
    }

    /* JADX INFO: renamed from: vf */
    public void m50289vf(String str) {
        this.f46614z = str;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: lg */
    public C7083i mo28284lg() {
        JSONObject jSONObject;
        if (this.f46608td == null && (jSONObject = this.f46599ju) != null) {
            C7083i c7083iM44816a = C9416vf.m44816a(jSONObject);
            this.f46608td = c7083iM44816a;
            c7083iM44816a.m28038dt(this.f46610vf);
            this.f46608td.m28036a(this.f46588a);
        }
        return this.f46608td;
    }

    /* JADX INFO: renamed from: qa */
    public InterfaceC9607vf m50287qa() {
        return this.f46596h;
    }

    /* JADX INFO: renamed from: cz */
    public InterfaceC7747a m50279cz() {
        return this.f46601lg;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: jq */
    public C7119w mo28259jq() {
        JSONObject jSONObject;
        if (this.f46605pw == null && (jSONObject = this.f46589c) != null) {
            this.f46605pw = new C7119w(jSONObject);
        }
        return this.f46605pw;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: u_ */
    public C7063c mo28414u_() {
        JSONObject jSONObject;
        if (this.f46612ww == null && (jSONObject = this.f46600l) != null) {
            this.f46612ww = new C7063c(jSONObject);
        }
        return this.f46612ww;
    }

    /* JADX INFO: renamed from: c */
    public boolean m50278c() {
        return this.f46603ot;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: ot */
    public String mo28330ot() {
        return this.f46590cp;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: cp */
    public String mo28151cp() {
        return this.f46604p;
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: p */
    public String mo28335p() {
        if (mo28351q_() != null) {
            return mo28351q_().optString(MediationConstant.EXTRA_ADID);
        }
        return "";
    }

    @Override // com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: e */
    public String mo28178e() {
        return this.f46593e;
    }

    @Override // com.byazt.uwb.InterfaceC10283vf
    /* JADX INFO: renamed from: vf */
    public Map<String, String> mo50288vf() {
        return new HashMap();
    }
}
