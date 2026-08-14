package com.byazt.p672td;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p786yd.C10881a;
import com.byazt.p786yd.C10885vf;
import com.byazt.xjb.C10735vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.td.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 84, 73})
public class C10107i implements InterfaceC10106dt {

    /* JADX INFO: renamed from: a */
    public C10881a f45565a;

    /* JADX INFO: renamed from: dt */
    public int f45566dt;

    /* JADX INFO: renamed from: i */
    public PluginValueSet f45567i;

    /* JADX INFO: renamed from: t */
    public Map<String, Object> f45569t;

    /* JADX INFO: renamed from: vf */
    public C10885vf f45570vf;

    /* JADX INFO: renamed from: w */
    public int f45571w = -1;

    /* JADX INFO: renamed from: mj */
    public String f45568mj = "";

    public C10107i(int i, PluginValueSet pluginValueSet) {
        if (pluginValueSet != null) {
            this.f45567i = pluginValueSet;
            this.f45566dt = i;
            C10885vf c10885vf = new C10885vf(pluginValueSet.sparseArray(), C10735vf.m52725a());
            this.f45570vf = c10885vf;
            this.f45565a = c10885vf.m53109yz();
            return;
        }
        C8651a.m40000a("AdLinkInfo", "valueset is null");
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: jq */
    public C10885vf mo49195jq() {
        return this.f45570vf;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: ju */
    public float mo49197ju() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28830y();
        }
        return 0.0f;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: h */
    public float mo49191h() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28813g();
        }
        return 0.0f;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: lg */
    public boolean mo49200lg() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28831z();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: w */
    public void mo49231w(int i) {
        this.f45571w = i;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: qa */
    public int mo49213qa() {
        return this.f45571w;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: tn */
    public int mo49221tn() {
        return this.f45566dt;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: c */
    public String mo49178c() {
        if (!TextUtils.isEmpty(this.f45568mj)) {
            return this.f45568mj;
        }
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28810dt();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: dt */
    public void mo49183dt(String str) {
        this.f45568mj = str;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: cp */
    public int mo49179cp() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28828w();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: p */
    public int mo49210p() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28820mj();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: e */
    public int mo49184e() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28818l();
        }
        return 1;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: pw */
    public boolean mo49212pw() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28812fo();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: yz */
    public String mo49236yz() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28817ju();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: mg */
    public String mo49202mg() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28814h();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: gn */
    public int mo49190gn() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.mo28819lg();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: ww */
    public String mo49232ww() {
        String strMo28811e;
        C10881a c10881a;
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf == null) {
            strMo28811e = "";
        } else {
            strMo28811e = c10885vf.mo28811e();
        }
        return (!TextUtils.isEmpty(strMo28811e) || (c10881a = this.f45565a) == null) ? strMo28811e : c10881a.m53085h();
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: td */
    public int mo49220td() {
        C10881a c10881a;
        C10885vf c10885vf = this.f45570vf;
        int iMo28823pw = c10885vf != null ? c10885vf.mo28823pw() : 0;
        return (iMo28823pw != 0 || (c10881a = this.f45565a) == null) ? iMo28823pw : c10881a.m53089lg();
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: ot */
    public String mo49209ot() {
        C10881a c10881a = this.f45565a;
        if (c10881a != null) {
            return c10881a.m53094y();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: n */
    public boolean mo49206n() {
        C10881a c10881a = this.f45565a;
        if (c10881a != null) {
            return c10881a.m53091t();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: r */
    public String mo49214r() {
        Map<String, Object> mapM53093w;
        C10881a c10881a = this.f45565a;
        if (c10881a != null && (mapM53093w = c10881a.m53093w()) != null) {
            Object obj = mapM53093w.get("testToolSlotId");
            if (obj instanceof String) {
                return (String) obj;
            }
            return "";
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: s */
    public boolean mo49215s() {
        C10881a c10881a = this.f45565a;
        if (c10881a != null) {
            return c10881a.m53090mj();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: xj */
    public Map<String, Object> mo49233xj() {
        Map<String, Object> map = this.f45569t;
        if (map != null) {
            return map;
        }
        if (this.f45565a != null) {
            this.f45569t = new ConcurrentHashMap();
            Map<String, Object> mapM53093w = this.f45565a.m53093w();
            if (mapM53093w != null && mapM53093w.size() > 0) {
                for (Map.Entry<String, Object> entry : mapM53093w.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        this.f45569t.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        if (this.f45569t == null) {
            this.f45569t = new ConcurrentHashMap();
        }
        return this.f45569t;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: cz */
    public boolean mo49180cz() {
        C10881a c10881a = this.f45565a;
        if (c10881a != null) {
            return c10881a.m53084g();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: mj */
    public void mo49203mj(int i) {
        this.f45566dt = i;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: mp */
    public String mo49205mp() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.m53106mg();
        }
        return null;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: f */
    public boolean mo49186f() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.m53108td();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: fj */
    public SparseArray<Object> mo49187fj() {
        PluginValueSet pluginValueSet = this.f45567i;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        return null;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: po */
    public Map<String, Object> mo49211po() {
        C10885vf c10885vf = this.f45570vf;
        if (c10885vf != null) {
            return c10885vf.m53105gn();
        }
        return null;
    }
}
