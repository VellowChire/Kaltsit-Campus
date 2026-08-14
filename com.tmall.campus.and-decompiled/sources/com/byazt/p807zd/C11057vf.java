package com.byazt.p807zd;

import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.zd.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 177, 16})
public class C11057vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final TTNativeExpressAd.AdInteractionListener f50711vf;

    public C11057vf(TTNativeExpressAd.AdInteractionListener adInteractionListener) {
        this.f50711vf = adInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f50711vf == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        switch (valueSetM33661a.intValue(-99999987)) {
            case 151101:
                this.f50711vf.onAdClicked((View) valueSetM33661a.objectValue(0, View.class), valueSetM33661a.intValue(1));
                return null;
            case 151102:
                this.f50711vf.onAdShow((View) valueSetM33661a.objectValue(0, View.class), valueSetM33661a.intValue(1));
                return null;
            case 151103:
                this.f50711vf.onRenderFail((View) valueSetM33661a.objectValue(0, View.class), valueSetM33661a.stringValue(1), valueSetM33661a.intValue(2));
                return null;
            case 151104:
                this.f50711vf.onRenderSuccess((View) valueSetM33661a.objectValue(0, View.class), valueSetM33661a.floatValue(1), valueSetM33661a.floatValue(2));
                return null;
            case 151105:
                this.f50711vf.onAdDismiss();
                return null;
            default:
                return null;
        }
    }
}
