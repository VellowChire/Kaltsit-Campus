package com.byazt.p715vc;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.p831ad.MediationExpressRenderListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vc.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1778, 80})
public class C10316w implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final MediationExpressRenderListener f46890vf;

    public C10316w(MediationExpressRenderListener mediationExpressRenderListener) {
        this.f46890vf = mediationExpressRenderListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f46890vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 142101:
                this.f46890vf.onRenderSuccess((View) valueSetM33661a.objectValue(0, View.class), valueSetM33661a.floatValue(1), valueSetM33661a.floatValue(2), valueSetM33661a.booleanValue(3));
                return null;
            case 142102:
                this.f46890vf.onRenderFail((View) valueSetM33661a.objectValue(0, View.class), valueSetM33661a.stringValue(1), valueSetM33661a.intValue(2));
                return null;
            case 142103:
                this.f46890vf.onAdClick();
                return null;
            case 142104:
                this.f46890vf.onAdShow();
                return null;
            default:
                return null;
        }
    }
}
