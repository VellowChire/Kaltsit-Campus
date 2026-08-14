package com.byazt.p419hr;

import android.content.Context;
import android.view.View;
import com.byazt.fal.InterfaceC7747a;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p468js.C8567dt;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10216t;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.pny.C9503dt;
import com.byazt.xlh.InterfaceC10751t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.hr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1697, 16})
public class C8154vf extends C8152a {

    /* JADX INFO: renamed from: i */
    public C7077g f35496i;

    /* JADX INFO: renamed from: l */
    public InterfaceC7747a f35498l;

    /* JADX INFO: renamed from: mj */
    public String f35499mj;

    /* JADX INFO: renamed from: w */
    public Map<String, Object> f35500w;

    /* JADX INFO: renamed from: y */
    public boolean f35501y;

    /* JADX INFO: renamed from: z */
    public String f35502z;

    /* JADX INFO: renamed from: g */
    public int f35495g = -1;

    /* JADX INFO: renamed from: fo */
    public int f35494fo = -1;

    /* JADX INFO: renamed from: ju */
    public boolean f35497ju = false;

    /* JADX INFO: renamed from: vf */
    public void m36854vf(boolean z) {
        this.f35497ju = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m36852vf(String str) {
        this.f35499mj = str;
    }

    /* JADX INFO: renamed from: a */
    public void m36845a(boolean z) {
        this.f35501y = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m36849vf() {
        this.f35495g = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m36843a() {
        this.f35494fo = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m36844a(String str) {
        this.f35502z = str;
    }

    /* JADX INFO: renamed from: t */
    public String m36848t() {
        return this.f35502z;
    }

    /* JADX INFO: renamed from: vf */
    public void m36850vf(C7077g c7077g) {
        this.f35496i = c7077g;
    }

    public C8154vf() {
    }

    public C8154vf(C7088k c7088k, Context context) {
        this.f46204vf = c7088k;
        this.f46201a = context;
        this.f35500w = new HashMap();
    }

    @Override // com.byazt.p419hr.C8152a, com.byazt.p698uh.AbstractC10217vf
    /* JADX INFO: renamed from: vf */
    public int mo36836vf(Map<String, Object> map, C10216t c10216t) {
        if (this.f35497ju) {
            return 0;
        }
        InterfaceC7747a interfaceC7747a = this.f35498l;
        if (interfaceC7747a != null && interfaceC7747a.mo30541z() == 1) {
            return 0;
        }
        if (this.f46203t == null) {
            this.f46203t = new C7076fo();
        }
        if ("splash_ad".equals(this.f35499mj) || "cache_splash_ad".equals(this.f35499mj) || "splash_ad_landingpage".equals(this.f35499mj)) {
            this.f35495g = this.f35495g == 1 ? 1 : 0;
        }
        Object obj = map.get("convert_res");
        boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false;
        if (this.f35496i == null) {
            this.f35496i = m36846dt();
        }
        Object obj2 = map.get("is_reward_live");
        if ((obj2 instanceof Boolean) && ((Boolean) obj2).booleanValue()) {
            m36842w();
        }
        if (map.containsKey("reward_browse_banner_from")) {
            this.f35500w.put("refer", "banner");
        }
        if (C7094mg.m28579vf(this.f46204vf) && !C9503dt.m45455vf(String.valueOf(C11136po.m54514l(this.f46204vf))) && this.f46204vf.m28276kw() != null) {
            this.f35500w.put("refresh_num", Integer.valueOf(this.f46204vf.m28276kw().m28583t()));
        }
        Object obj3 = map.get("click_saas_action");
        if (obj3 != null && (obj3 instanceof Integer)) {
            this.f35500w.put("click_saas_action", obj3);
        }
        Object obj4 = map.get("click_saas_area");
        if (obj3 != null && (obj3 instanceof Integer)) {
            this.f35500w.put("click_saas_area", obj4);
        }
        m36854vf(true);
        C8567dt.m39506vf("click", this.f46204vf, this.f35496i, this.f35499mj, zBooleanValue, this.f35500w, this.f46203t.m27899y() ? 1 : 2, this.f35501y, this.f46203t.m27896vf());
        return 0;
    }

    /* JADX INFO: renamed from: dt */
    public C7077g m36846dt() {
        int i = this.f35495g;
        if (i != -1) {
            this.f35495g = -1;
        } else {
            i = -1;
        }
        InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
        float fM54288w = C11112ab.m54288w(this.f46201a);
        int displayDpi = interfaceC9811ju.getDisplayDpi();
        float fM54251mj = C11112ab.m54251mj(this.f46201a);
        View viewM27868fo = this.f46203t.m27868fo();
        View viewM27869g = this.f46203t.m27869g();
        return new C7077g.vf().m27957w(this.f46203t.m27862cz()).m27940i(this.f46203t.m27873jq()).m27935dt(this.f46203t.m27887tn()).m27944t(this.f46203t.m27860c()).m27932a(this.f46203t.m27876lg()).m27951vf(this.f46203t.m27881qa()).m27934a(C11112ab.m54287vf(viewM27868fo)).m27955vf(C11112ab.m54287vf(viewM27869g)).m27947t(C11112ab.m54260t(viewM27868fo)).m27938dt(C11112ab.m54260t(viewM27869g)).m27936dt(this.f46203t.m27871i()).m27941i(this.f46203t.m27897w()).m27958w(this.f46203t.m27877mj()).m27952vf(this.f46203t.m27874ju()).m27945t(C9420y.m44864qa().m44872a() ? 1 : 2).m27953vf(this.f35502z).m27949vf(fM54288w).m27931a(displayDpi).m27930a(fM54251mj).m27943mj(i).m27959y(this.f35494fo).m27939g(this.f46203t.m27861cp()).m27942i(this.f46203t.m27879ot()).m27954vf(this.f46203t.m27866dt()).m27929a(this.f46203t.m27852a()).m27948vf(this.f46203t.m27882t()).m27950vf(C10635y.m51835a(this.f46204vf)).m27956vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m36853vf(Map<String, Object> map) {
        Map<String, Object> map2 = this.f35500w;
        if (map2 == null) {
            this.f35500w = map;
        } else {
            map2.putAll(map);
        }
    }

    /* JADX INFO: renamed from: i */
    public Map<String, Object> m36847i() {
        return this.f35500w;
    }

    /* JADX INFO: renamed from: w */
    private void m36842w() {
        InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
        long j = interfaceC10751tM44356vf.get("click_to_live_duration", 0L);
        if (j == 0) {
            Map<String, Object> map = this.f35500w;
            if (map != null) {
                map.remove("click_livead_duration");
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        HashMap map2 = new HashMap();
        map2.put("click_livead_duration", Long.valueOf(jCurrentTimeMillis));
        m36853vf(map2);
        interfaceC10751tM44356vf.get("click_to_live_duration", 0L);
    }

    /* JADX INFO: renamed from: vf */
    public void m36851vf(InterfaceC7747a interfaceC7747a) {
        this.f35498l = interfaceC7747a;
    }
}
