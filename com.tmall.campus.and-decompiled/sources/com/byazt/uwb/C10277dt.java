package com.byazt.uwb;

import android.content.Context;
import com.byazt.p271az.C7120wh;
import com.byazt.p292bz.InterfaceC7306a;
import com.byazt.p292bz.InterfaceC7307vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.uwb.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7306a
@InterfaceC10114vf(m49241vf = {0, 1, 1347, 71})
public class C10277dt implements InterfaceC10278fo, InterfaceC10283vf {

    /* JADX INFO: renamed from: a */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "name")
    public String f46615a;

    /* JADX INFO: renamed from: dt */
    @InterfaceC7307vf(m30656vf = "wc_miniapp_info")
    public JSONObject f46616dt;

    /* JADX INFO: renamed from: fo */
    @InterfaceC7307vf(m30656vf = "landing_page_source")
    public int f46617fo;

    /* JADX INFO: renamed from: g */
    @InterfaceC7307vf(m30656vf = "event_tag")
    public String f46618g;

    /* JADX INFO: renamed from: i */
    @InterfaceC7307vf(m30656vf = "target_url")
    public String f46619i;

    /* JADX INFO: renamed from: mj */
    @InterfaceC7307vf(m30656vf = AtomString.ATOM_EXT_context)
    public Context f46620mj;

    /* JADX INFO: renamed from: t */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = "type")
    public int f46621t;

    /* JADX INFO: renamed from: vf */
    @InterfaceC7307vf(m30655a = "DSL", m30656vf = FileProvider.ATTR_PATH)
    public String f46622vf;

    /* JADX INFO: renamed from: w */
    @InterfaceC7307vf(m30656vf = "ext")
    public String f46623w;

    /* JADX INFO: renamed from: y */
    @InterfaceC7307vf(m30656vf = "convert_from_landing_page")
    public boolean f46624y;

    public Context getContext() {
        return this.f46620mj;
    }

    /* JADX INFO: renamed from: a */
    public boolean m50292a() {
        return this.f46624y;
    }

    /* JADX INFO: renamed from: t */
    public String m50297t() {
        return this.f46618g;
    }

    /* JADX INFO: renamed from: dt */
    public int m50293dt() {
        return this.f46617fo;
    }

    @Override // com.byazt.uwb.InterfaceC10278fo
    /* JADX INFO: renamed from: A_ */
    public C7120wh mo28112A_() {
        return C7120wh.m28952vf(this.f46616dt);
    }

    /* JADX INFO: renamed from: mj */
    public String m50296mj() {
        return this.f46622vf;
    }

    /* JADX INFO: renamed from: g */
    public String m50295g() {
        return this.f46615a;
    }

    @Override // com.byazt.uwb.InterfaceC10278fo, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: y */
    public String mo28513y() {
        return this.f46619i;
    }

    @Override // com.byazt.uwb.InterfaceC10278fo, com.byazt.uwb.InterfaceC10279g, com.byazt.uwb.InterfaceC10285y
    /* JADX INFO: renamed from: w_ */
    public String mo28488w_() {
        return this.f46623w;
    }

    /* JADX INFO: renamed from: fo */
    public int m50294fo() {
        return this.f46621t;
    }

    @Override // com.byazt.uwb.InterfaceC10283vf
    /* JADX INFO: renamed from: vf */
    public Map<String, String> mo50288vf() {
        return new HashMap();
    }
}
