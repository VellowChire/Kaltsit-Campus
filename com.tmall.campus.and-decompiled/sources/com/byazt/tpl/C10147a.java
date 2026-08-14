package com.byazt.tpl;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.android.live.base.api.ILiveHostActionParam;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.tpl.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1988, 63})
public class C10147a implements ILiveHostActionParam {

    /* JADX INFO: renamed from: vf */
    public Function<SparseArray<Object>, Object> f45877vf;

    public C10147a(Function<SparseArray<Object>, Object> function) {
        this.f45877vf = function;
    }

    @Override // com.bytedance.android.live.base.api.ILiveHostActionParam
    public void logEvent(boolean z, String str, String str2, Map<String, String> map) {
        if (this.f45877vf != null) {
            this.f45877vf.apply(C7714t.m33658vf().m33668vf(0, z).m33667vf(1, str).m33667vf(2, str2).m33666vf(3, map).m33664vf(-99999987, 1).m33661a().sparseArray());
        }
    }
}
