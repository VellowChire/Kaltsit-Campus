package com.byazt.p715vc;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.p831ad.IMediationViewBinder;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.vc.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1778, 73})
public class C10312i implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    private final IMediationViewBinder f46886vf;

    public C10312i(IMediationViewBinder iMediationViewBinder) {
        this.f46886vf = iMediationViewBinder;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f46886vf == null) {
            return null;
        }
        switch (C7714t.m33660vf(sparseArray).m33661a().intValue(-99999987)) {
            case 271021:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getLayoutId()));
            case 271022:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getTitleId()));
            case 271023:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getDecriptionTextId()));
            case 271024:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getCallToActionId()));
            case 271025:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getIconImageId()));
            case 271026:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getMainImageId()));
            case 271027:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getMediaViewId()));
            case 271028:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getSourceId()));
            case 271029:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getGroupImage1Id()));
            case 271030:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getGroupImage2Id()));
            case 271031:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getGroupImage3Id()));
            case 271032:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getLogoLayoutId()));
            case 271033:
                return Integer.class.cast(Integer.valueOf(this.f46886vf.getShakeViewContainerId()));
            case 271034:
                return this.f46886vf.getExtras();
            default:
                return C7714t.f32899t.apply(sparseArray);
        }
    }
}
