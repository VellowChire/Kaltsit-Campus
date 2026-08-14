package com.byazt.uwb;

import android.content.Context;
import com.byazt.p271az.C7059ab;
import com.byazt.p271az.C7064cp;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7083i;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uwb.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, 1347, 80})
public class C10284w implements InterfaceC10283vf, InterfaceC10286z {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "type")
    public int f46681a;

    /* JADX INFO: renamed from: c */
    @InterfaceC7307vf(m30656vf = "is_click_button")
    public volatile boolean f46682c;

    /* JADX INFO: renamed from: cp */
    public C7065cz f46683cp;

    /* JADX INFO: renamed from: cz */
    @InterfaceC7307vf(m30656vf = "req_id")
    public String f46684cz;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f46685dt;

    /* JADX INFO: renamed from: e */
    public C7059ab f46686e;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "download_adapter")
    public InterfaceC8941t f46687fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "convert_from_downloader")
    public boolean f46688g;

    /* JADX INFO: renamed from: h */
    @InterfaceC7307vf(m30656vf = MediationConstant.EXTRA_ADID)
    public String f46689h;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f46690i;

    /* JADX INFO: renamed from: jq */
    @InterfaceC7307vf(m30656vf = "live_interaction_type")
    public int f46691jq;

    /* JADX INFO: renamed from: ju */
    @InterfaceC7307vf(m30656vf = "if_double_deeplink")
    public int f46692ju;

    /* JADX INFO: renamed from: l */
    @InterfaceC7307vf(m30656vf = "sub_convert_link")
    public JSONObject f46693l;

    /* JADX INFO: renamed from: lg */
    @InterfaceC7307vf(m30656vf = "reward_live_deep_link_params")
    public JSONObject f46694lg;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "app")
    public JSONObject f46695mj;

    /* JADX INFO: renamed from: ot */
    public C7064cp f46696ot;

    /* JADX INFO: renamed from: p */
    public C7083i f46697p;

    /* JADX INFO: renamed from: qa */
    @InterfaceC7307vf(m30656vf = "reward_live")
    public JSONObject f46698qa;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = "download_conf.download_type")
    public int f46699t = -1;

    /* JADX INFO: renamed from: tn */
    @InterfaceC7307vf(m30656vf = "is_web_meta")
    public boolean f46700tn;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "url")
    public String f46701vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = MeishuOpenDeepLinkActivity.KEY_DEEP_LINK)
    public JSONObject f46702w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public boolean f46703y;

    /* JADX INFO: renamed from: z */
    @InterfaceC7307vf(m30656vf = "convert_tag")
    public String f46704z;

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: lg */
    public C7083i mo28284lg() {
        if (this.f46697p == null) {
            this.f46697p = C9416vf.m44816a(this.f46695mj);
        }
        return this.f46697p;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m50312a() {
        return this.f46694lg;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: dt */
    public String mo28171dt() {
        return this.f46689h;
    }

    /* JADX INFO: renamed from: t */
    public String m50319t() {
        return this.f46701vf;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: w */
    public int mo28482w() {
        return this.f46699t;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m50317mj() {
        return this.f46682c;
    }

    /* JADX INFO: renamed from: y */
    public int m50320y() {
        return this.f46681a;
    }

    public Context getContext() {
        return this.f46685dt;
    }

    /* JADX INFO: renamed from: g */
    public String m50314g() {
        return this.f46690i;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: h */
    public C7065cz mo28227h() {
        if (this.f46683cp == null) {
            this.f46683cp = new C7065cz(this.f46702w);
        }
        return this.f46683cp;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m50313fo() {
        return this.f46703y;
    }

    /* JADX INFO: renamed from: z */
    public boolean m50321z() {
        return this.f46688g;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC8941t m50316l() {
        return this.f46687fo;
    }

    /* JADX INFO: renamed from: qa */
    public String m50318qa() {
        return this.f46704z;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: ju */
    public C7064cp mo28264ju() {
        if (this.f46696ot == null) {
            this.f46696ot = new C7064cp(this.f46693l, false);
        }
        return this.f46696ot;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: cz */
    public boolean mo28157cz() {
        return this.f46692ju == 1;
    }

    /* JADX INFO: renamed from: jq */
    public JSONObject m50315jq() {
        return this.f46698qa;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: cp */
    public String mo28151cp() {
        return this.f46684cz;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: i */
    public int mo28235i() {
        return this.f46691jq;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: s_ */
    public boolean mo28378s_() {
        return this.f46700tn;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: c */
    public C7059ab mo28143c() {
        if (this.f46686e == null && m50312a() != null) {
            this.f46686e = new C7059ab(m50312a());
        }
        return this.f46686e;
    }

    @Override // com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: z_ */
    public boolean mo28538z_() {
        return m50315jq() != null && m50315jq().optBoolean("isValid", false);
    }

    @Override // com.byazt.uwb.InterfaceC10283vf
    /* JADX INFO: renamed from: vf */
    public Map<String, String> mo50288vf() {
        return new HashMap();
    }
}
