package com.byazt.p759wz;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p256af.C6969vf;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p285bo.AbstractC7260t;
import com.byazt.p516mc.InterfaceC8899i;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p582pf.C9455vf;
import com.byazt.p608qk.InterfaceC9607vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11139r;
import com.byazt.rzt.C9870t;
import com.byazt.wuu.C10556t;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wz.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, 80})
public class C10634w extends AbstractC10633vf {

    /* JADX INFO: renamed from: mg */
    public boolean f48449mg;

    /* JADX INFO: renamed from: yz */
    public volatile Map<String, Object> f48450yz;

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: cz */
    public boolean mo51811cz() {
        return false;
    }

    @Override // com.byazt.p759wz.AbstractC10633vf, com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: t */
    public boolean mo51822t(JSONObject jSONObject, boolean z) {
        return false;
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: z */
    public boolean mo51794z() {
        return false;
    }

    public C10634w(Context context, C7088k c7088k, String str, String str2) {
        super(context, c7088k, str, str2);
        this.f48449mg = false;
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: tn */
    public void mo51759tn() {
        if (!TextUtils.isEmpty(this.f48395cp)) {
            mo41823w().put("enable_update_download_model", Boolean.TRUE);
            mo41823w().put("download_url", this.f48395cp);
            C9870t.m47431vf(this.f48395cp, this.f48397dt, this.f48414t, (JSONObject) null, m51741c());
        } else {
            C9870t.m47430vf(this.f48397dt, this.f48414t, (JSONObject) null, m51741c());
        }
        C9870t.m47426vf(this.f48414t, m51741c(), false);
    }

    @Override // com.byazt.p759wz.AbstractC10633vf, com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: dt */
    public boolean mo41808dt() {
        Function<SparseArray<Object>, Object> function = this.f48404jq;
        return function != null && C9870t.m47423vf(function, m51741c()) == 2;
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: jq */
    public synchronized void mo51757jq() {
        m51833ot();
        this.f48409mj.set(true);
        if (this.f48404jq != null) {
            this.f48404jq.apply(C9289dt.m43885vf().m43888vf(5).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c())).m54614vf("downloadStatusChangeListener", this.f48411p).m54614vf("marketStatusChangeListener", this.f48412pw)).m43887a());
        }
    }

    /* JADX INFO: renamed from: ot */
    private void m51833ot() {
        C7083i c7083iMo28284lg = this.f48414t.mo28284lg();
        if (c7083iMo28284lg != null) {
            mo41823w().put("download_url", c7083iMo28284lg.m28034a());
        }
        mo41823w().put("download_status_listener", this.f48411p);
        mo41823w().put("event_tag", this.f48397dt);
        mo41823w().put("dialog_to_landing_page_convert", new InterfaceC9607vf() { // from class: com.byazt.wz.w.1
            @Override // com.byazt.p608qk.InterfaceC9607vf
            /* JADX INFO: renamed from: vf */
            public boolean mo35721vf(Map<String, Object> map) {
                C10634w c10634w = C10634w.this;
                Context context = c10634w.getContext();
                C10634w c10634w2 = C10634w.this;
                return c10634w.m51742vf(context, c10634w2.f48414t, c10634w2.f48397dt);
            }
        });
        mo41823w().put("download_popup_manager", m51827y());
        mo41823w().put("activity", getContext());
        mo41823w().put("open_market_in_app", Boolean.valueOf(C7063c.m27638tn(this.f48414t)));
        mo41823w().put("download_manager_hash_code", Integer.valueOf(hashCode()));
    }

    @Override // com.byazt.p759wz.AbstractC10633vf, com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41817vf(C7088k c7088k, boolean z) {
        if (getContext() == null) {
            return;
        }
        mo41821vf(C11136po.m54482cp(c7088k), z);
    }

    @Override // com.byazt.p759wz.AbstractC10633vf, com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41814vf(int i) {
        mo41823w().put("need_check_compliance", Integer.valueOf(i));
    }

    @Override // com.byazt.p759wz.AbstractC10633vf, com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: w */
    public Map<String, Object> mo41823w() {
        if (this.f48450yz == null) {
            this.f48450yz = new HashMap();
        }
        return this.f48450yz;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: a */
    public void mo41806a(boolean z) {
        mo41823w().put("is_open_market_intercept_for_dsp", Boolean.valueOf(z));
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: w */
    public void mo51826w(boolean z) {
        mo41823w().put("convert_from_landing_page", Boolean.valueOf(z));
    }

    @Override // com.byazt.p759wz.AbstractC10633vf
    /* JADX INFO: renamed from: ju */
    public synchronized void mo51758ju() {
        try {
            if (this.f48393a == null) {
                return;
            }
            if (this.f48404jq != null && C9414td.f41929dt >= 6400 && !C9414td.m44762y()) {
                C9870t.m47427vf((AbstractC7260t) null, m51741c());
            }
            AtomicBoolean atomicBoolean = this.f48409mj;
            if (atomicBoolean != null && atomicBoolean.get()) {
                this.f48409mj.set(false);
                if (this.f48404jq != null) {
                    this.f48404jq.apply(C9289dt.m43885vf().m43888vf(4).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
                }
            }
            m51813fo();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41821vf(JSONObject jSONObject, boolean z) {
        C11136po.m54585yz();
        HashMap map = new HashMap();
        map.put("material_meta", this.f48414t);
        map.put(AtomString.ATOM_EXT_context, C9390c.getContext());
        map.put("is_market_covert", Boolean.valueOf(mo41808dt()));
        C7083i c7083iMo28284lg = this.f48414t.mo28284lg();
        if (c7083iMo28284lg != null) {
            map.put("download_url", c7083iMo28284lg.m28034a());
        }
        if (mo41823w() != null) {
            map.putAll(mo41823w());
        }
        map.put("download_status_listener", this.f48411p);
        map.put("event_tag", this.f48397dt);
        map.put("landing_page_source", Integer.valueOf(C11136po.m54487dt(this.f48397dt)));
        map.put("dialog_to_landing_page_convert", new InterfaceC9607vf() { // from class: com.byazt.wz.w.2
            @Override // com.byazt.p608qk.InterfaceC9607vf
            /* JADX INFO: renamed from: vf */
            public boolean mo35721vf(Map<String, Object> map2) {
                C10634w c10634w = C10634w.this;
                Context context = c10634w.getContext();
                C10634w c10634w2 = C10634w.this;
                return c10634w.m51742vf(context, c10634w2.f48414t, c10634w2.f48397dt);
            }
        });
        map.put("download_popup_manager", m51827y());
        map.put("activity", getContext());
        map.put("open_market_in_app", Boolean.valueOf(C7063c.m27638tn(this.f48414t)));
        map.putAll(C9455vf.m45130vf().m45131vf(this.f48414t.hashCode() + this.f48414t.mo28151cp()));
        map.put("convert_from_downloader", Boolean.TRUE);
        map.put("download_manager_hash_code", Integer.valueOf(m51741c()));
        map.put("is_feed_register_direct_download", Boolean.valueOf(z));
        HashMap map2 = new HashMap();
        map.put("download_manager_hash_code", Integer.valueOf(m51741c()));
        HashMap map3 = new HashMap();
        if (this.f48449mg) {
            C10556t.m51585vf(Constants.Stage.DOWNLOAD, this.f48414t.m28288ll(), map, (InterfaceC8899i) null);
        } else {
            C10556t.m51581vf(this.f48414t, map2, "clickEvent", map, this.f48397dt, map3, -1L);
        }
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: i */
    public void mo41809i() {
        C7088k c7088k = this.f48414t;
        if (c7088k != null) {
            C6969vf.m26631dt(c7088k.m28347pw());
        }
        if (this.f48393a == null) {
            return;
        }
        this.f48409mj.set(false);
        Function<SparseArray<Object>, Object> function = this.f48404jq;
        if (function != null) {
            function.apply(C9289dt.m43885vf().m43888vf(8).m43890vf(Void.class).m43889vf(0, new C11139r().m54614vf("force", Boolean.TRUE).m54614vf("hashCode", Integer.valueOf(m51741c()))).m43887a());
        }
        mo51757jq();
    }

    @Override // com.byazt.p759wz.AbstractC10633vf, com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: t */
    public void mo41812t(boolean z) {
        this.f48394c = z;
        mo41823w().put("is_click_button", Boolean.valueOf(z));
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: dt */
    public void mo41807dt(boolean z) {
        this.f48410ot = z;
        mo41823w().put("has_show_dl_factors", Boolean.valueOf(z));
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: mj */
    public boolean mo41810mj() {
        return this.f48410ot;
    }

    /* JADX INFO: renamed from: y */
    public void m51834y(boolean z) {
        this.f48449mg = z;
    }
}
