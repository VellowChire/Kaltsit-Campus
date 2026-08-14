package com.byazt.mrm;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.android.live.base.api.callback.Callback;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.mrm.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1079, 16})
public class C8986vf implements Callback<Object> {

    /* JADX INFO: renamed from: vf */
    public final Function<SparseArray<Object>, Object> f39966vf;

    public C8986vf(Function<SparseArray<Object>, Object> function) {
        this.f39966vf = function;
    }

    @Override // com.bytedance.android.live.base.api.callback.Callback
    public void invoke(Object obj) {
        if (this.f39966vf != null) {
            this.f39966vf.apply(C7714t.m33658vf().m33666vf(0, obj).m33664vf(-99999987, 1).m33661a().sparseArray());
        }
    }
}
