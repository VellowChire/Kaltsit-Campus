package com.byazt.uwb;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p271az.C7064cp;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7068dd;
import com.byazt.p271az.C7074f;
import com.byazt.p271az.C7081h;
import com.byazt.p271az.C7124xp;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uwb.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, 1347, 73})
public class C10280i implements InterfaceC10279g, InterfaceC10283vf {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "coupon_scene")
    public int f46625a;

    /* JADX INFO: renamed from: c */
    @InterfaceC7307vf(m30656vf = "union_session_key")
    public String f46626c;

    /* JADX INFO: renamed from: cp */
    @InterfaceC7307vf(m30656vf = MediationConstant.EXTRA_ADID)
    public String f46627cp;

    /* JADX INFO: renamed from: cz */
    @InterfaceC7307vf(m30656vf = "sub_convert_link")
    public JSONObject f46628cz;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "amount")
    public int f46629dt;

    /* JADX INFO: renamed from: e */
    @InterfaceC7307vf(m30656vf = "ext")
    public String f46630e;

    /* JADX INFO: renamed from: fj */
    public C7124xp f46631fj;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f46632fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "live_params")
    public String f46633g;

    /* JADX INFO: renamed from: gn */
    public C7074f f46634gn;

    /* JADX INFO: renamed from: h */
    @InterfaceC7307vf(m30656vf = "view")
    public View f46635h;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "link_url")
    public String f46636i;

    /* JADX INFO: renamed from: jq */
    @InterfaceC7307vf(m30656vf = MeishuOpenDeepLinkActivity.KEY_DEEP_LINK)
    public JSONObject f46637jq;

    /* JADX INFO: renamed from: ju */
    @InterfaceC7307vf(m30656vf = "live_saas_interaction_type")
    public int f46638ju = -1;

    /* JADX INFO: renamed from: l */
    @InterfaceC7307vf(m30656vf = "dpa_tag")
    public String f46639l;

    /* JADX INFO: renamed from: lg */
    @InterfaceC7307vf(m30656vf = "handle_chain_data")
    public Map<String, Object> f46640lg;

    /* JADX INFO: renamed from: mg */
    public C7081h f46641mg;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "live_type")
    public int f46642mj;

    /* JADX INFO: renamed from: n */
    public JSONObject f46643n;

    /* JADX INFO: renamed from: ot */
    @InterfaceC7307vf(m30656vf = "dynamic_configs")
    public String f46644ot;

    /* JADX INFO: renamed from: p */
    @InterfaceC7307vf(m30656vf = "reward_live")
    public JSONObject f46645p;

    /* JADX INFO: renamed from: pw */
    @InterfaceC7307vf(m30656vf = "req_id")
    public String f46646pw;

    /* JADX INFO: renamed from: qa */
    @InterfaceC7307vf(m30656vf = "live_info")
    public JSONObject f46647qa;

    /* JADX INFO: renamed from: r */
    public C7064cp f46648r;

    /* JADX INFO: renamed from: s */
    public C7065cz f46649s;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "has_coupon")
    public boolean f46650t;

    /* JADX INFO: renamed from: td */
    @InterfaceC7307vf(m30656vf = "saas_on_click_material")
    public JSONObject f46651td;

    /* JADX INFO: renamed from: tn */
    @InterfaceC7307vf(m30656vf = "saas_info")
    public JSONObject f46652tn;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "ec_schema")
    public String f46653vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "toast")
    public String f46654w;

    /* JADX INFO: renamed from: ww */
    @InterfaceC7307vf(m30656vf = "coupon")
    public JSONObject f46655ww;

    /* JADX INFO: renamed from: xj */
    public C7068dd f46656xj;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "room_id")
    public String f46657y;

    /* JADX INFO: renamed from: yz */
    @InterfaceC7307vf(m30656vf = "live_sdk_status_while_first_click")
    public int f46658yz;

    /* JADX INFO: renamed from: z */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f46659z;

    public Context getContext() {
        return this.f46632fo;
    }

    /* JADX INFO: renamed from: a */
    public String m50298a() {
        return this.f46659z;
    }

    /* JADX INFO: renamed from: t */
    public String m50302t() {
        return this.f46639l;
    }

    /* JADX INFO: renamed from: mj */
    public int m50300mj() {
        return this.f46638ju;
    }

    /* JADX INFO: renamed from: y */
    public View m50304y() {
        return this.f46635h;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, Object> m50299g() {
        return this.f46640lg;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: fo */
    public String mo28200fo() {
        return this.f46657y;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: i */
    public int mo28235i() {
        return this.f46642mj;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: z */
    public C7074f mo28533z() {
        JSONObject jSONObject = this.f46647qa;
        if (jSONObject != null && this.f46634gn == null) {
            this.f46634gn = C7074f.m27826vf(jSONObject);
        }
        return this.f46634gn;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: l */
    public String mo28278l() {
        return this.f46633g;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: ju */
    public C7064cp mo28264ju() {
        JSONObject jSONObject;
        if (this.f46648r == null && (jSONObject = this.f46628cz) != null) {
            this.f46648r = new C7064cp(jSONObject, false);
        }
        return this.f46648r;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: h */
    public C7065cz mo28227h() {
        if (this.f46649s == null) {
            this.f46649s = new C7065cz(this.f46637jq);
            if (!TextUtils.isEmpty(this.f46636i)) {
                this.f46649s.m27666a(this.f46636i);
            }
        }
        return this.f46649s;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: C_ */
    public C7068dd mo28114C_() {
        JSONObject jSONObject;
        if (this.f46656xj == null && (jSONObject = this.f46652tn) != null) {
            this.f46656xj = C7068dd.m27744vf(jSONObject);
        }
        return this.f46656xj;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: ot */
    public String mo28330ot() {
        return this.f46626c;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: qa */
    public String mo28352qa() {
        return this.f46644ot;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: dt */
    public String mo28171dt() {
        return this.f46627cp;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: y_ */
    public boolean mo28519y_() {
        return this.f46645p != null;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj
    /* JADX INFO: renamed from: q_ */
    public JSONObject mo28351q_() {
        if (this.f46630e != null && this.f46643n == null) {
            try {
                this.f46643n = new JSONObject(this.f46630e);
            } catch (JSONException unused) {
            }
        }
        return this.f46643n;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: t_ */
    public String mo28396t_() {
        return this.f46653vf;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10281mj, com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: cp */
    public String mo28151cp() {
        return this.f46646pw;
    }

    @Override // com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: w_ */
    public String mo28488w_() {
        return this.f46630e;
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: tn */
    public C7081h mo28407tn() {
        JSONObject jSONObject = this.f46655ww;
        if (jSONObject != null && this.f46641mg == null) {
            C7081h c7081hM28000vf = C7081h.m28000vf(jSONObject);
            this.f46641mg = c7081hM28000vf;
            c7081hM28000vf.m28008vf(this.f46654w);
            this.f46641mg.m28006vf(this.f46625a);
            this.f46641mg.m28009vf(this.f46650t);
            this.f46641mg.m28007vf(this.f46629dt);
        }
        return this.f46641mg;
    }

    @Override // com.byazt.uwb.InterfaceC10283vf
    /* JADX INFO: renamed from: vf */
    public Map<String, String> mo50288vf() {
        return new HashMap();
    }

    @Override // com.byazt.uwb.InterfaceC10279g
    /* JADX INFO: renamed from: D_ */
    public C7124xp mo28115D_() {
        JSONObject jSONObject = this.f46651td;
        if (jSONObject != null && this.f46631fj == null) {
            this.f46631fj = C7124xp.m29014vf(jSONObject);
        }
        return this.f46631fj;
    }

    /* JADX INFO: renamed from: p */
    public int m50301p() {
        return this.f46658yz;
    }

    /* JADX INFO: renamed from: vf */
    public void m50303vf(int i) {
        this.f46658yz = i;
    }
}
