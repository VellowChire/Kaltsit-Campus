package com.byazt.p753wt;

import android.text.TextUtils;
import com.byazt.p516mc.InterfaceC8898dt;
import com.byazt.p516mc.InterfaceC8899i;
import com.byazt.p516mc.InterfaceC8900t;
import com.byazt.p516mc.InterfaceC8902w;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.C10124t;
import com.byazt.p678tk.C10125vf;
import com.byazt.p678tk.EnumC10123a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wt.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 835, 63})
public class C10551a implements InterfaceC8898dt {

    /* JADX INFO: renamed from: a */
    public JSONObject f48075a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC8900t f48076dt;

    /* JADX INFO: renamed from: i */
    public C10552vf f48077i;

    /* JADX INFO: renamed from: t */
    public Map<String, Object> f48078t;

    /* JADX INFO: renamed from: vf */
    public String f48079vf;

    /* JADX INFO: renamed from: w */
    public int f48080w;

    @Override // com.byazt.p516mc.InterfaceC8898dt
    /* JADX INFO: renamed from: a */
    public InterfaceC8902w mo41547a() {
        return null;
    }

    /* JADX INFO: renamed from: com.byazt.wt.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 835, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f48082a;

        /* JADX INFO: renamed from: dt */
        public String f48083dt;

        /* JADX INFO: renamed from: i */
        public JSONObject f48084i;

        /* JADX INFO: renamed from: mj */
        public InterfaceC8900t f48085mj;

        /* JADX INFO: renamed from: t */
        public String f48086t;

        /* JADX INFO: renamed from: vf */
        public int f48087vf;

        /* JADX INFO: renamed from: w */
        public Map<String, Object> f48088w;

        /* JADX INFO: renamed from: y */
        public JSONObject f48089y;

        public vf(String str) {
            this.f48082a = str;
            this.f48087vf = 1;
        }

        public vf(String str, int i) {
            this.f48087vf = i;
            if (i == 3) {
                this.f48083dt = str;
            } else if (i == 2) {
                this.f48086t = str;
            }
        }

        /* JADX INFO: renamed from: vf */
        public vf m51517vf(JSONObject jSONObject) {
            this.f48084i = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m51516vf(Map<String, Object> map) {
            this.f48088w = map;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m51515vf(InterfaceC8900t interfaceC8900t) {
            this.f48085mj = interfaceC8900t;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m51514a(JSONObject jSONObject) {
            this.f48089y = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C10551a m51518vf() {
            return new C10551a(this);
        }
    }

    private C10551a(vf vfVar) {
        this.f48080w = 1;
        this.f48080w = vfVar.f48087vf;
        if (vfVar.f48087vf != 2) {
            if (vfVar.f48087vf != 3) {
                this.f48079vf = vfVar.f48082a;
                if (vfVar.f48089y != null) {
                    EnumC10123a.INSTANCE.m49304vf(vfVar.f48089y);
                }
            } else {
                this.f48077i = new C10552vf(vfVar.f48083dt, 3, vfVar.f48084i, vfVar.f48088w);
            }
        } else {
            this.f48077i = new C10552vf(vfVar.f48086t, 2, vfVar.f48084i, vfVar.f48088w);
        }
        this.f48075a = vfVar.f48084i;
        this.f48078t = vfVar.f48088w;
        this.f48076dt = vfVar.f48085mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m51505vf() {
        C10124t c10124tM49303vf;
        int i = this.f48080w;
        if (i == 2 || i == 3) {
            InterfaceC8900t interfaceC8900t = this.f48076dt;
            if (interfaceC8900t != null) {
                interfaceC8900t.mo41552vf(this.f48077i);
            }
            this.f48077i.m51530mj();
            return;
        }
        if (TextUtils.isEmpty(this.f48079vf) || (c10124tM49303vf = EnumC10123a.INSTANCE.m49303vf(this.f48079vf)) == null) {
            return;
        }
        m51503vf(c10124tM49303vf.m49308a(), this.f48078t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51503vf(C10125vf c10125vf, Map<String, Object> map) {
        if (c10125vf == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        C10552vf c10552vf = new C10552vf(c10125vf, this.f48075a, map);
        c10552vf.m51535vf(this.f48079vf);
        c10552vf.m51534vf(this);
        InterfaceC8900t interfaceC8900t = this.f48076dt;
        if (interfaceC8900t != null) {
            interfaceC8900t.mo41552vf(c10552vf);
        }
        List<C10125vf> listM49311t = EnumC10123a.INSTANCE.m49303vf(this.f48079vf).m49311t(c10125vf, c10552vf.m51531t(), map);
        if (!listM49311t.isEmpty()) {
            c10552vf.m51538vf(true);
        }
        c10552vf.m51530mj();
        for (C10125vf c10125vf2 : listM49311t) {
            if (c10125vf2 != null) {
                m51503vf(c10125vf2, map);
            }
        }
    }

    @Override // com.byazt.p516mc.InterfaceC8898dt
    /* JADX INFO: renamed from: t */
    public InterfaceC8899i mo41548t() {
        return new InterfaceC8899i() { // from class: com.byazt.wt.a.1
            @Override // com.byazt.p516mc.InterfaceC8899i
            /* JADX INFO: renamed from: vf */
            public void mo41549vf(C10552vf c10552vf, Map<String, Object> map) {
                List<C10125vf> listM49313vf = EnumC10123a.INSTANCE.m49303vf(C10551a.this.f48079vf).m49313vf(c10552vf.m51540y(), c10552vf.m51531t(), map);
                if (!c10552vf.m51539w() && listM49313vf.isEmpty()) {
                    C10551a.this.m51501dt();
                }
                Iterator<C10125vf> it = listM49313vf.iterator();
                while (it.hasNext()) {
                    C10551a.this.m51503vf(it.next(), map);
                }
            }

            @Override // com.byazt.p516mc.InterfaceC8899i
            /* JADX INFO: renamed from: vf */
            public void mo41550vf(C10552vf c10552vf, Map<String, Object> map, C9785vf c9785vf) {
                List<C10125vf> listM49309a = EnumC10123a.INSTANCE.m49303vf(C10551a.this.f48079vf).m49309a(c10552vf.m51540y(), c10552vf.m51531t(), map);
                if (!c10552vf.m51539w() && listM49309a.isEmpty()) {
                    C10551a.this.m51501dt();
                }
                Iterator<C10125vf> it = listM49309a.iterator();
                while (it.hasNext()) {
                    C10551a.this.m51503vf(it.next(), map);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m51501dt() {
        InterfaceC8900t interfaceC8900t = this.f48076dt;
        if (interfaceC8900t != null) {
            interfaceC8900t.mo41551vf(this);
        }
    }
}
