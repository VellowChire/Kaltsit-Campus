package com.byazt.p364fe;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.taobao.android.dinamicx.DXError;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fe.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 508, 63})
public class C7762a {

    /* JADX INFO: renamed from: a */
    public String f33149a;

    /* JADX INFO: renamed from: vf */
    public final PluginValueSet f33150vf;

    public C7762a(SparseArray<Object> sparseArray, String str) {
        this.f33150vf = C7715vf.m33671vf(sparseArray).m33673a();
        this.f33149a = str;
    }

    /* JADX INFO: renamed from: vf */
    public String mo28827vf() {
        return (String) this.f33150vf.objectValue(DXError.DX_LOW_MEMORY_MONITOR, String.class);
    }

    /* JADX INFO: renamed from: a */
    public String mo28806a() {
        return (String) this.f33150vf.objectValue(260002, String.class);
    }

    /* JADX INFO: renamed from: t */
    public String mo28825t() {
        return (String) this.f33150vf.objectValue(260003, String.class);
    }

    /* JADX INFO: renamed from: dt */
    public String mo28810dt() {
        return (String) this.f33150vf.objectValue(260004, String.class);
    }

    /* JADX INFO: renamed from: i */
    public boolean mo28815i() {
        return this.f33150vf.booleanValue(260005);
    }

    /* JADX INFO: renamed from: w */
    public int mo28828w() {
        return this.f33150vf.intValue(260006);
    }

    /* JADX INFO: renamed from: mj */
    public int mo28820mj() {
        return this.f33150vf.intValue(260007);
    }

    /* JADX INFO: renamed from: y */
    public float mo28830y() {
        return this.f33150vf.floatValue(260008);
    }

    /* JADX INFO: renamed from: r */
    public Map m34115r() {
        return (Map) this.f33150vf.objectValue(8260032, Map.class);
    }

    /* JADX INFO: renamed from: g */
    public float mo28813g() {
        return this.f33150vf.floatValue(260009);
    }

    /* JADX INFO: renamed from: fo */
    public boolean mo28812fo() {
        return this.f33150vf.booleanValue(260010);
    }

    /* JADX INFO: renamed from: z */
    public boolean mo28831z() {
        return this.f33150vf.booleanValue(260011);
    }

    /* JADX INFO: renamed from: l */
    public int mo28818l() {
        return this.f33150vf.intValue(2600012);
    }

    /* JADX INFO: renamed from: ju */
    public String mo28817ju() {
        return (String) this.f33150vf.objectValue(260013, String.class);
    }

    /* JADX INFO: renamed from: h */
    public String mo28814h() {
        return (String) this.f33150vf.objectValue(260014, String.class);
    }

    /* JADX INFO: renamed from: lg */
    public int mo28819lg() {
        return this.f33150vf.intValue(260015);
    }

    /* JADX INFO: renamed from: qa */
    public int mo28824qa() {
        return this.f33150vf.intValue(260016);
    }

    /* JADX INFO: renamed from: cz */
    public int[] mo28809cz() {
        return (int[]) this.f33150vf.objectValue(260017, int[].class);
    }

    /* JADX INFO: renamed from: jq */
    public int mo28816jq() {
        return this.f33150vf.intValue(260018);
    }

    /* JADX INFO: renamed from: tn */
    public String mo28826tn() {
        return (String) this.f33150vf.objectValue(260019, String.class);
    }

    /* JADX INFO: renamed from: c */
    public int mo28807c() {
        return this.f33150vf.intValue(260020);
    }

    /* JADX INFO: renamed from: ot */
    public String mo28821ot() {
        return (String) this.f33150vf.objectValue(260021, String.class);
    }

    /* JADX INFO: renamed from: cp */
    public String mo28808cp() {
        return (String) this.f33150vf.objectValue(260022, String.class);
    }

    /* JADX INFO: renamed from: p */
    public Object mo28822p() {
        return this.f33150vf.objectValue(260023, Object.class);
    }

    /* JADX INFO: renamed from: e */
    public String mo28811e() {
        return (String) this.f33150vf.objectValue(260024, String.class);
    }

    /* JADX INFO: renamed from: pw */
    public int mo28823pw() {
        return this.f33150vf.intValue(260025);
    }

    /* JADX INFO: renamed from: ww */
    public boolean mo28829ww() {
        return this.f33150vf.booleanValue(260026);
    }

    /* JADX INFO: renamed from: s */
    public String m34116s() {
        return this.f33149a;
    }

    /* JADX INFO: renamed from: vf */
    public void m34117vf(String str) {
        this.f33149a = str;
    }

    /* JADX INFO: renamed from: com.byazt.fe.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 508, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f33151a;

        /* JADX INFO: renamed from: vf */
        public final C7715vf f33152vf;

        public vf(String str) {
            this.f33152vf = C7715vf.m33669vf();
            this.f33151a = str;
        }

        public vf(C7762a c7762a) {
            this.f33152vf = C7715vf.m33672vf(c7762a.f33150vf);
            this.f33151a = c7762a.f33149a;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34137vf(String str) {
            this.f33152vf.m33678vf(DXError.DX_LOW_MEMORY_MONITOR, str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34120a(String str) {
            this.f33152vf.m33678vf(260002, str);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m34132t(String str) {
            this.f33152vf.m33678vf(260003, str);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m34123dt(String str) {
            this.f33152vf.m33678vf(260004, str);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34139vf(boolean z) {
            this.f33152vf.m33679vf(260005, z);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34135vf(int i) {
            this.f33152vf.m33676vf(260006, i);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34119a(int i) {
            this.f33152vf.m33676vf(260007, i);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34134vf(float f) {
            this.f33152vf.m33675vf(260008, f);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34138vf(Map<String, Object> map) {
            this.f33152vf.m33677vf(8260032, map);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34118a(float f) {
            this.f33152vf.m33675vf(260009, f);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34121a(boolean z) {
            this.f33152vf.m33679vf(260010, z);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m34133t(boolean z) {
            this.f33152vf.m33679vf(260011, z);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m34131t(int i) {
            this.f33152vf.m33676vf(2600012, i);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m34128i(String str) {
            this.f33152vf.m33678vf(260013, str);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public vf m34143w(String str) {
            this.f33152vf.m33678vf(260014, str);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m34122dt(int i) {
            this.f33152vf.m33676vf(260015, i);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m34127i(int i) {
            this.f33152vf.m33676vf(260016, i);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34140vf(int[] iArr) {
            this.f33152vf.m33677vf(260017, iArr);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public vf m34142w(int i) {
            this.f33152vf.m33676vf(260018, i);
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public vf m34130mj(String str) {
            this.f33152vf.m33678vf(260019, str);
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public vf m34129mj(int i) {
            this.f33152vf.m33676vf(260020, i);
            return this;
        }

        /* JADX INFO: renamed from: y */
        public vf m34145y(String str) {
            this.f33152vf.m33678vf(260021, str);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public vf m34126g(String str) {
            this.f33152vf.m33678vf(260022, str);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m34136vf(Object obj) {
            this.f33152vf.m33677vf(260023, obj);
            return this;
        }

        /* JADX INFO: renamed from: fo */
        public vf m34125fo(String str) {
            this.f33152vf.m33678vf(260024, str);
            return this;
        }

        /* JADX INFO: renamed from: y */
        public vf m34144y(int i) {
            this.f33152vf.m33676vf(260025, i);
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m34124dt(boolean z) {
            this.f33152vf.m33679vf(260026, z);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7762a m34141vf() {
            return new C7762a(this.f33152vf.m33673a().sparseArray(), this.f33151a);
        }
    }
}
