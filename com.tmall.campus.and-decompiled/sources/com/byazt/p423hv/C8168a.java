package com.byazt.p423hv;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.hv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1473, 63})
public class C8168a {

    /* JADX INFO: renamed from: vf */
    public final PluginValueSet f35621vf;

    public C8168a(SparseArray<Object> sparseArray) {
        this.f35621vf = C7715vf.m33671vf(sparseArray).m33673a();
    }

    /* JADX INFO: renamed from: vf */
    public List<String> m36992vf() {
        return (List) this.f35621vf.objectValue(262114, List.class);
    }

    /* JADX INFO: renamed from: a */
    public List<String> m36988a() {
        return (List) this.f35621vf.objectValue(262115, List.class);
    }

    /* JADX INFO: renamed from: t */
    public boolean m36991t() {
        return this.f35621vf.booleanValue(262116);
    }

    /* JADX INFO: renamed from: dt */
    public boolean m36989dt() {
        return this.f35621vf.booleanValue(262117);
    }

    /* JADX INFO: renamed from: i */
    public boolean m36990i() {
        return this.f35621vf.booleanValue(262118);
    }
}
