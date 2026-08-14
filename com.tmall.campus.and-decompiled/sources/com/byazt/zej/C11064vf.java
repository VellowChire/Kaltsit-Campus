package com.byazt.zej;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p652sh.C9925lg;
import com.byazt.p673te.C10112vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.IMediationDrawAdTokenCallback;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zej.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1557, 16})
public class C11064vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final IMediationDrawAdTokenCallback f50733vf;

    public C11064vf(IMediationDrawAdTokenCallback iMediationDrawAdTokenCallback) {
        this.f50733vf = iMediationDrawAdTokenCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f50733vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        int iIntValue = valueSetM33661a.intValue(-99999987);
        valueSetM33661a.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case 270029:
                this.f50733vf.onAdTokenLoaded(valueSetM33661a.stringValue(0), new C10112vf(C9925lg.m47917vf(valueSetM33661a.objectValue(1, Object.class))));
                return null;
            case 270030:
                this.f50733vf.onAdTokenLoadedFail(valueSetM33661a.intValue(0), valueSetM33661a.stringValue(1));
                return null;
            default:
                return null;
        }
    }
}
