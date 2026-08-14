package com.byazt.p672td;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p786yd.C10885vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.td.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 84, 63})
public class C10105a implements InterfaceC10106dt, InterfaceC10108t {

    /* JADX INFO: renamed from: a */
    public C9709a f45560a;

    /* JADX INFO: renamed from: dt */
    public boolean f45561dt;

    /* JADX INFO: renamed from: i */
    public String f45562i;

    /* JADX INFO: renamed from: t */
    public InterfaceC10108t f45563t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10106dt f45564vf;

    /* JADX INFO: renamed from: z */
    public InterfaceC10108t m49237z() {
        return this.f45563t;
    }

    public C10105a(int i, PluginValueSet pluginValueSet, String str) {
        m49171vf(i, pluginValueSet, null);
        this.f45562i = str;
    }

    public C10105a(C10105a c10105a) {
        if (c10105a != null) {
            m49171vf(c10105a.mo49221tn(), C7715vf.m33671vf(c10105a.mo49187fj()).m33673a(), c10105a.m49237z());
            this.f45562i = c10105a.m49199l();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49171vf(int i, PluginValueSet pluginValueSet, InterfaceC10108t interfaceC10108t) {
        this.f45564vf = new C10107i(i, pluginValueSet);
        this.f45563t = new C10109vf();
    }

    /* JADX INFO: renamed from: l */
    public String m49199l() {
        return this.f45562i;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: i */
    public void mo49193i(int i) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49193i(i);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: y */
    public int mo49234y() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49234y();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: vf */
    public void mo49228vf(JSONObject jSONObject) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49228vf(jSONObject);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: g */
    public JSONObject mo49189g() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49189g();
        }
        return null;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: t */
    public void mo49219t(String str) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49219t(str);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: fo */
    public String mo49188fo() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49188fo();
        }
        return null;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: ju */
    public float mo49197ju() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49197ju();
        }
        return 0.0f;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: h */
    public float mo49191h() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49191h();
        }
        return 0.0f;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: lg */
    public boolean mo49200lg() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49200lg();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: w */
    public void mo49231w(int i) {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            interfaceC10106dt.mo49231w(i);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: qa */
    public int mo49213qa() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49213qa();
        }
        return -1;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: cz */
    public boolean mo49180cz() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49180cz();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: mj */
    public void mo49203mj(int i) {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            interfaceC10106dt.mo49203mj(i);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: jq */
    public C10885vf mo49195jq() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49195jq();
        }
        return null;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: tn */
    public int mo49221tn() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49221tn();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: c */
    public String mo49178c() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49178c();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: dt */
    public void mo49183dt(String str) {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            interfaceC10106dt.mo49183dt(str);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: ot */
    public String mo49209ot() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49209ot();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: cp */
    public int mo49179cp() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49179cp();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: p */
    public int mo49210p() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49210p();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: e */
    public int mo49184e() {
        InterfaceC10106dt interfaceC10106dt;
        if (5 != mo49221tn() && 9 != mo49221tn()) {
            return 1;
        }
        C9709a c9709a = this.f45560a;
        int iM46580c = c9709a != null ? c9709a.m46580c() : 0;
        if (iM46580c == 0 && (interfaceC10106dt = this.f45564vf) != null) {
            iM46580c = interfaceC10106dt.mo49184e();
        }
        if (iM46580c <= 0) {
            return 1;
        }
        if (iM46580c >= 3) {
            return 3;
        }
        return iM46580c;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: pw */
    public boolean mo49212pw() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49212pw();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: ww */
    public String mo49232ww() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49232ww();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: td */
    public int mo49220td() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49220td();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: yz */
    public String mo49236yz() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49236yz();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: mg */
    public String mo49202mg() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49202mg();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: gn */
    public int mo49190gn() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49190gn();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: n */
    public boolean mo49206n() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49206n();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: r */
    public String mo49214r() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49214r();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: s */
    public boolean mo49215s() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49215s();
        }
        return false;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: xj */
    public Map<String, Object> mo49233xj() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49233xj();
        }
        return new ConcurrentHashMap();
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: fj */
    public SparseArray<Object> mo49187fj() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49187fj();
        }
        return C7715vf.f32907vf.sparseArray();
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: po */
    public Map<String, Object> mo49211po() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49211po();
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m49225vf(C9709a c9709a) {
        this.f45560a = c9709a;
    }

    /* JADX INFO: renamed from: ab */
    public C9709a m49175ab() {
        return this.f45560a;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: mp */
    public String mo49205mp() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49205mp();
        }
        return null;
    }

    @Override // com.byazt.p672td.InterfaceC10106dt
    /* JADX INFO: renamed from: f */
    public boolean mo49186f() {
        InterfaceC10106dt interfaceC10106dt = this.f45564vf;
        if (interfaceC10106dt != null) {
            return interfaceC10106dt.mo49186f();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public long m49201m() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46619mg();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public String m49198k() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46659xj();
        }
        return "";
    }

    /* JADX INFO: renamed from: bp */
    public double m49177bp() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46626ot();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: oi */
    public int m49208oi() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46607if();
        }
        return 0;
    }

    /* JADX INFO: renamed from: sh */
    public int m49216sh() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46610jr();
        }
        return 0;
    }

    /* JADX INFO: renamed from: yq */
    public String m49235yq() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46592em();
        }
        return "";
    }

    /* JADX INFO: renamed from: em */
    public int m49185em() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46599gn();
        }
        return 0;
    }

    /* JADX INFO: renamed from: if */
    public String m49194if() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46624n();
        }
        return "";
    }

    /* JADX INFO: renamed from: jr */
    public String m49196jr() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46582cp();
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public int m49176b() {
        C9709a c9709a = this.f45560a;
        if (c9709a != null) {
            return c9709a.m46644vf();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: vf */
    public String mo49223vf() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49223vf();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: vf */
    public void mo49227vf(String str) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49227vf(str);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: vf */
    public void mo49224vf(int i) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49224vf(i);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: a */
    public int mo49172a() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49172a();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: t */
    public int mo49217t() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49217t();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: a */
    public void mo49173a(int i) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49173a(i);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: t */
    public void mo49218t(int i) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49218t(i);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: dt */
    public int mo49181dt() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49181dt();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: i */
    public int mo49192i() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49192i();
        }
        return 0;
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: dt */
    public void mo49182dt(int i) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49182dt(i);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: w */
    public String mo49230w() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49230w();
        }
        return "";
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: a */
    public void mo49174a(String str) {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            interfaceC10108t.mo49174a(str);
        }
    }

    @Override // com.byazt.p672td.InterfaceC10108t
    /* JADX INFO: renamed from: mj */
    public boolean mo49204mj() {
        InterfaceC10108t interfaceC10108t = this.f45563t;
        if (interfaceC10108t != null) {
            return interfaceC10108t.mo49204mj();
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public boolean m49207o() {
        int iMo49221tn = mo49221tn();
        Map<String, Object> mapMo49233xj = mo49233xj();
        if (mapMo49233xj == null) {
            return false;
        }
        Object obj = mapMo49233xj.get("use_share_cache");
        return (obj instanceof Boolean) && (iMo49221tn == 1 || iMo49221tn == 5 || iMo49221tn == 10 || iMo49221tn == 7) && ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: renamed from: vf */
    public void m49226vf(PluginValueSet pluginValueSet) {
        if (this.f45564vf == null || pluginValueSet == null) {
            return;
        }
        this.f45564vf = new C10107i(mo49221tn(), pluginValueSet);
    }

    /* JADX INFO: renamed from: u */
    public boolean m49222u() {
        return this.f45561dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m49229vf(boolean z) {
        this.f45561dt = z;
    }
}
