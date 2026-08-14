package com.byazt.p562oh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.odb.C9276vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.oh.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1166, 15})
public class C9291t {
    /* JADX INFO: renamed from: vf */
    public static boolean m43899vf(int i) {
        return i >= 6803 && i < 7000;
    }

    /* JADX INFO: renamed from: vf */
    public static SparseArray<Object> m43898vf(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return new SparseArray<>();
        }
        Object objApply = function.apply(C9289dt.m43885vf().m43888vf(-99999986).m43890vf(SparseArray.class).m43887a());
        if (objApply instanceof SparseArray) {
            return (SparseArray) objApply;
        }
        return new SparseArray<>();
    }

    /* JADX INFO: renamed from: a */
    public static PluginValueSet m43897a(Function<SparseArray<Object>, Object> function) {
        Object objApply;
        if (function == null) {
            return C7715vf.m33669vf().m33673a();
        }
        if ((function instanceof Supplier) && m43899vf(C9276vf.m43836vf().m43837a())) {
            objApply = ((Supplier) function).get();
        } else {
            objApply = function.apply(C9289dt.m43885vf().m43888vf(-99999986).m43890vf(SparseArray.class).m43887a());
        }
        if (objApply instanceof SparseArray) {
            return C7715vf.m33671vf((SparseArray<Object>) objApply).m33673a();
        }
        return C7715vf.m33669vf().m33673a();
    }
}
