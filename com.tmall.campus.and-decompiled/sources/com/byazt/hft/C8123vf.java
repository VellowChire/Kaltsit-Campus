package com.byazt.hft;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7776t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p786yd.C10881a;
import com.byazt.p786yd.C10885vf;
import com.byazt.p801yy.C11025t;
import com.byazt.xjb.C10735vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.hft.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2031, 16})
public class C8123vf {

    /* JADX INFO: renamed from: a */
    public C10885vf f35098a;

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f35099vf;

    public C8123vf(SparseArray<Object> sparseArray) {
        this.f35099vf = C7715vf.m33671vf(sparseArray).m33673a();
        this.f35098a = new C10885vf(sparseArray, C10735vf.m52725a());
    }

    /* JADX INFO: renamed from: vf */
    public int m36526vf() {
        return this.f35098a.mo28828w();
    }

    /* JADX INFO: renamed from: a */
    public int m36520a() {
        return this.f35098a.mo28820mj();
    }

    /* JADX INFO: renamed from: t */
    public float m36525t() {
        return this.f35098a.mo28830y();
    }

    /* JADX INFO: renamed from: dt */
    public float m36521dt() {
        return this.f35098a.mo28813g();
    }

    /* JADX INFO: renamed from: i */
    public String m36523i() {
        return this.f35098a.mo28810dt();
    }

    /* JADX INFO: renamed from: w */
    public C10881a m36527w() {
        C10885vf c10885vf = this.f35098a;
        if (c10885vf != null) {
            return c10885vf.m53109yz();
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    public C7776t m36524mj() {
        if (m36527w() != null) {
            return m36527w().m53087ju();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public Function<SparseArray<Object>, Object> m36528y() {
        PluginValueSet pluginValueSet = this.f35099vf;
        if (pluginValueSet != null) {
            return C11025t.m53818vf(pluginValueSet.objectValue(8302, Object.class));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public int m36522g() {
        PluginValueSet pluginValueSet = this.f35099vf;
        if (pluginValueSet != null) {
            return pluginValueSet.intValue(3);
        }
        return 0;
    }
}
