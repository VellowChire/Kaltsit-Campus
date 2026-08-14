package com.byazt.p419hr;

import android.content.Context;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.EmptyView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p698uh.C10216t;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.hr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1697, 15})
public class C8153t extends C8152a {

    /* JADX INFO: renamed from: g */
    public EmptyView f35489g;

    /* JADX INFO: renamed from: i */
    public vf f35490i;

    /* JADX INFO: renamed from: mj */
    public Map<String, Object> f35491mj;

    /* JADX INFO: renamed from: w */
    public String f35492w;

    /* JADX INFO: renamed from: y */
    public Double f35493y;

    /* JADX INFO: renamed from: com.byazt.hr.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        boolean mo34598vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m36837vf(vf vfVar) {
        this.f35490i = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m36840vf(String str) {
        this.f35492w = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m36838vf(EmptyView emptyView) {
        this.f35489g = emptyView;
    }

    /* JADX INFO: renamed from: vf */
    public void m36841vf(Map<String, Object> map) {
        Map<String, Object> map2 = this.f35491mj;
        if (map2 == null) {
            this.f35491mj = map;
        } else {
            map2.putAll(map);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36839vf(Double d) {
        this.f35493y = d;
    }

    public C8153t() {
    }

    public C8153t(C7088k c7088k, Context context) {
        this.f46204vf = c7088k;
        this.f46201a = context;
        this.f35491mj = new HashMap();
    }

    @Override // com.byazt.p419hr.C8152a, com.byazt.p698uh.AbstractC10217vf
    /* JADX INFO: renamed from: vf */
    public int mo36836vf(Map<String, Object> map, C10216t c10216t) {
        vf vfVar;
        if (!C9390c.m44357a().m52221ay() || (vfVar = this.f35490i) == null || vfVar.mo34598vf()) {
            return 0;
        }
        EmptyView emptyView = this.f35489g;
        if (emptyView == null) {
            this.f35491mj.put("show_send_type", 1);
            C8567dt.m39500vf(this.f46204vf, this.f35492w, this.f35491mj, this.f35493y);
        } else {
            emptyView.m44347vf("checkWhenClicked");
        }
        return 0;
    }
}
