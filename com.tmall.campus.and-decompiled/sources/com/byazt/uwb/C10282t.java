package com.byazt.uwb;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.uwb.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, 1347, 15})
public class C10282t implements InterfaceC10283vf, InterfaceC10285y {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "title")
    public String f46660a;

    /* JADX INFO: renamed from: c */
    @InterfaceC7307vf(m30656vf = "icon.url")
    public String f46661c;

    /* JADX INFO: renamed from: cz */
    @InterfaceC7307vf(m30656vf = "req_id")
    public String f46662cz;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "is_open_web_page")
    public boolean f46663dt;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "open_video_detail_page_direct")
    public boolean f46664fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "landing_page_source")
    public int f46665g = -1;

    /* JADX INFO: renamed from: h */
    @InterfaceC7307vf(m30656vf = "get_phone_num_status")
    public int f46666h;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public boolean f46667i;

    /* JADX INFO: renamed from: jq */
    @InterfaceC7307vf(m30656vf = "gecko_id")
    public String f46668jq;

    /* JADX INFO: renamed from: ju */
    @InterfaceC7307vf(m30656vf = "interaction_type")
    public int f46669ju;

    /* JADX INFO: renamed from: l */
    @InterfaceC7307vf(m30656vf = "target_url")
    public String f46670l;

    /* JADX INFO: renamed from: lg */
    @InterfaceC7307vf(m30656vf = "ext")
    public String f46671lg;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f46672mj;

    /* JADX INFO: renamed from: ot */
    @InterfaceC7307vf(m30656vf = "union_session_key")
    public String f46673ot;

    /* JADX INFO: renamed from: qa */
    @InterfaceC7307vf(m30656vf = "live_interaction_type")
    public int f46674qa;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f46675t;

    /* JADX INFO: renamed from: tn */
    @InterfaceC7307vf(m30656vf = MediationConstant.EXTRA_ADID)
    public String f46676tn;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "url")
    public String f46677vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "pip_controller")
    public InterfaceC7747a f46678w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "landing_page_url")
    public String f46679y;

    /* JADX INFO: renamed from: z */
    @InterfaceC7307vf(m30656vf = "is_from_video_layout")
    public boolean f46680z;

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: ot */
    public String mo28330ot() {
        return this.f46673ot;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: a */
    public String mo28117a() {
        return this.f46661c;
    }

    @Override // com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: dt */
    public String mo28171dt() {
        return this.f46676tn;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: t */
    public String mo28389t() {
        return this.f46668jq;
    }

    @Override // com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: cp */
    public String mo28151cp() {
        return this.f46662cz;
    }

    @Override // com.byazt.uwb.InterfaceC10285y, com.byazt.uwb.InterfaceC10286z
    /* JADX INFO: renamed from: i */
    public int mo28235i() {
        return this.f46674qa;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: w_ */
    public String mo28488w_() {
        return this.f46671lg;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: mj */
    public int mo28301mj() {
        return this.f46666h;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: y */
    public String mo28513y() {
        return this.f46670l;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: g */
    public int mo28209g() {
        return this.f46669ju;
    }

    @Override // com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: v_ */
    public String mo28422v_() {
        return this.f46660a;
    }

    public Context getContext() {
        return this.f46675t;
    }

    /* JADX INFO: renamed from: z */
    public boolean m50311z() {
        return this.f46663dt;
    }

    /* JADX INFO: renamed from: l */
    public boolean m50308l() {
        return this.f46667i;
    }

    /* JADX INFO: renamed from: ju */
    public InterfaceC7747a m50307ju() {
        return this.f46678w;
    }

    /* JADX INFO: renamed from: h */
    public String m50306h() {
        return this.f46672mj;
    }

    /* JADX INFO: renamed from: lg */
    public String m50309lg() {
        if (!TextUtils.isEmpty(this.f46679y)) {
            return this.f46679y;
        }
        return this.f46677vf;
    }

    /* JADX INFO: renamed from: qa */
    public boolean m50310qa() {
        return this.f46664fo;
    }

    /* JADX INFO: renamed from: cz */
    public boolean m50305cz() {
        return this.f46680z;
    }

    @Override // com.byazt.uwb.InterfaceC10283vf
    /* JADX INFO: renamed from: vf */
    public Map<String, String> mo50288vf() {
        HashMap map = new HashMap();
        map.put("title", "title");
        map.put("button_text", "button_text");
        map.put("block_auto_open", "block_auto_open");
        map.put("disable_top_bar", "disable_top_bar");
        map.put("disable_safe_area", "disable_safe_area");
        map.put("disable_rtn_button", "disable_rtn_button");
        return map;
    }
}
