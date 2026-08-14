package com.byazt.p364fe;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;

/* JADX INFO: renamed from: com.byazt.fe.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 508, 15})
public class C7764t {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f33154vf;

    public C7764t(SparseArray<Object> sparseArray) {
        this.f33154vf = C7715vf.m33671vf(sparseArray).m33673a();
    }

    /* JADX INFO: renamed from: vf */
    public double m34160vf() {
        return this.f33154vf.doubleValue(262001);
    }

    /* JADX INFO: renamed from: a */
    public double m34159a() {
        return this.f33154vf.doubleValue(262002);
    }

    /* JADX INFO: renamed from: com.byazt.fe.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 508, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public final C9289dt f33155vf = C9289dt.m43885vf();

        /* JADX INFO: renamed from: vf */
        public vf m34162vf(double d) {
            this.f33155vf.m43889vf(262001, Double.valueOf(d));
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m34161a(double d) {
            this.f33155vf.m43889vf(262002, Double.valueOf(d));
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C7764t m34163vf() {
            return new C7764t(this.f33155vf.m43887a());
        }
    }
}
