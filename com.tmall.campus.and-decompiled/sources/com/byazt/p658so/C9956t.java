package com.byazt.p658so;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8816jq;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p582pf.C9455vf;
import com.byazt.p658so.C9957vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10216t;
import com.byazt.p749wp.C10495mj;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p759wz.C10628a;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.wuu.C10556t;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.so.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1071, 15})
public class C9956t extends C9957vf {

    /* JADX INFO: renamed from: mj */
    public C10495mj f44831mj;

    /* JADX INFO: renamed from: w */
    public int f44832w;

    /* JADX INFO: renamed from: y */
    public boolean f44833y;

    @Override // com.byazt.p658so.C9957vf, com.byazt.p698uh.AbstractC10217vf
    /* JADX INFO: renamed from: vf */
    public int mo36836vf(Map<String, Object> map, C10216t c10216t) {
        boolean z;
        m48075a(this.f46204vf.mo28209g());
        m48079t();
        final C9957vf.vf vfVarM48049vf = this.f44836i.m48049vf();
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.so.t.1
            @Override // java.lang.Runnable
            public void run() {
                C9957vf.vf vfVar = vfVarM48049vf;
                if (vfVar != null) {
                    vfVar.mo29626vf(C9956t.this.f46202dt, C9956t.this.f44836i.m48047t());
                }
            }
        });
        Map<String, Object> mapM48063y = this.f44836i.m48063y();
        String strM27867e = this.f46203t.m27867e();
        if (TextUtils.isEmpty(strM27867e)) {
            strM27867e = "clickEvent";
        }
        String str = strM27867e;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        mapM48063y.put("click_from_uchain", 1);
        mapM48063y.put(C4576a.a.f11990b, str);
        C11136po.m54585yz();
        HashMap map2 = new HashMap();
        map2.put("material_meta", this.f46204vf);
        map2.put("click_chain", c10216t);
        map2.put("dpa_tag", this.f46203t.m27880p());
        map2.put(AtomString.ATOM_EXT_context, this.f46201a);
        map2.put("event_tag", this.f44836i.m48043g());
        map2.put("landing_page_source", Integer.valueOf(this.f44836i.m48046mj()));
        map2.put("view", this.f46202dt);
        View view = this.f46202dt;
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            z = text != null && (text.toString().contains("下载") || text.toString().contains("安装"));
            if (this.f46202dt instanceof Button) {
                z = true;
            }
        } else {
            z = false;
        }
        map2.put("handle_chain_data", map);
        InterfaceC8941t interfaceC8941tM48062w = this.f44836i.m48062w();
        if (interfaceC8941tM48062w == null) {
            map2.put("has_show_dl_factors", Boolean.FALSE);
        } else {
            map2.put("download_adapter", interfaceC8941tM48062w);
            map2.put("is_market_covert", Boolean.valueOf(interfaceC8941tM48062w.mo41808dt()));
            map2.put("has_show_dl_factors", Boolean.valueOf(interfaceC8941tM48062w.mo41810mj()));
            Map<String, Object> mapMo41823w = interfaceC8941tM48062w.mo41823w();
            if (mapMo41823w != null && !(mapMo41823w.get("activity") instanceof Activity) && C7063c.m27638tn(this.f46204vf)) {
                try {
                    Activity activityM51739vf = C10628a.m51739vf(this.f46202dt);
                    if (activityM51739vf != null) {
                        interfaceC8941tM48062w.mo41816vf(activityM51739vf, true);
                        mapMo41823w.put("activity", activityM51739vf);
                    }
                } catch (Exception e) {
                    C10944h.m53426vf().m53487vf("openMarketInApp", e);
                }
            }
            if (mapMo41823w != null) {
                map2.putAll(mapMo41823w);
            }
        }
        map2.put("is_click_button", Boolean.valueOf(z || this.f46203t.m27866dt()));
        Map<String, Object> mapM45131vf = C9455vf.m45130vf().m45131vf(this.f46204vf.hashCode() + this.f46204vf.mo28151cp());
        this.f44831mj = (C10495mj) C9407ot.m44697t(this.f46204vf.m28480vp(), C10495mj.class);
        Object objRemove = mapM45131vf.remove("is_express_ad");
        if (objRemove instanceof Boolean) {
            this.f44833y = ((Boolean) objRemove).booleanValue();
        }
        map2.put("is_video_lp", Boolean.valueOf(m48069y()));
        map2.putAll(mapM45131vf);
        Boolean bool = Boolean.FALSE;
        map2.put("convert_from_downloader", bool);
        map2.put("convert_from_landing_page", Boolean.valueOf(this.f44836i.m48039a()));
        map2.put("pip_controller", this.f44836i.m48045l());
        map2.put("open_video_detail_page_direct", Boolean.valueOf(!m48069y() && this.f44836i.m48041dt()));
        map2.put("is_from_video_layout", Boolean.valueOf(this.f44836i.m48042fo()));
        map2.put("is_open_web_page", bool);
        map2.put("is_feed_register_direct_download", Boolean.valueOf(this.f46203t.m27866dt()));
        C10556t.m51581vf(this.f46204vf, mapM48063y, str, map2, this.f44836i.m48043g(), new HashMap(), c10216t.m49871vf());
        m48077dt();
        return 0;
    }

    /* JADX INFO: renamed from: y */
    private boolean m48069y() {
        return m48067g() && m48065a(this.f46202dt) && !this.f44836i.m48039a();
    }

    /* JADX INFO: renamed from: a */
    private boolean m48065a(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof NativeVideoTsView) || view.getId() == 2114387961 || view.getId() == 2114387664 || view.getId() == 2114387957 || view.getId() == 2114387764 || view.getId() == 2114387686 || view.getId() == 2114387626) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (m48065a(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m48067g() {
        if (this.f46204vf == null || m48066fo() || !C7088k.m28108t(this.f46204vf)) {
            return false;
        }
        if (this.f44832w == 0) {
            this.f44832w = C11136po.m54586z(this.f46204vf);
        }
        m48071i();
        m48072mj();
        m48073w();
        if (this.f44832w == 5 && m48070z() && m48072mj() && !m48071i() && !m48073w()) {
            return false;
        }
        int i = this.f44832w;
        return i == 1 || i == 2 || i == 5;
    }

    /* JADX INFO: renamed from: fo */
    private boolean m48066fo() {
        return this.f44833y;
    }

    /* JADX INFO: renamed from: i */
    public boolean m48071i() {
        C10495mj c10495mj = this.f44831mj;
        if (c10495mj == null) {
            return false;
        }
        return c10495mj.m51347vf();
    }

    /* JADX INFO: renamed from: w */
    public boolean m48073w() {
        C10495mj c10495mj = this.f44831mj;
        if (c10495mj == null) {
            return false;
        }
        return c10495mj.m51346a();
    }

    /* JADX INFO: renamed from: mj */
    public boolean m48072mj() {
        C7088k c7088k = this.f46204vf;
        if (c7088k == null) {
            return true;
        }
        int iM52411w = C9390c.m44357a().m52411w(C11136po.m54514l(c7088k));
        if (iM52411w == 1) {
            return C8816jq.m41017dt(this.f46201a);
        }
        if (iM52411w == 2) {
            return C8816jq.m41018i(this.f46201a) || C8816jq.m41017dt(this.f46201a) || C8816jq.m41023w(this.f46201a);
        }
        if (iM52411w != 3) {
            return iM52411w != 5 || C8816jq.m41017dt(this.f46201a) || C8816jq.m41023w(this.f46201a);
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private boolean m48070z() {
        C7088k c7088k = this.f46204vf;
        return c7088k != null && c7088k.m28198fk() == 1 && C7088k.m28108t(this.f46204vf);
    }
}
