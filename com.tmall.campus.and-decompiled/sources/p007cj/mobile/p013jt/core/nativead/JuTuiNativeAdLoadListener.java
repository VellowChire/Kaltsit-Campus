package p007cj.mobile.p013jt.core.nativead;

import java.util.List;
import p007cj.mobile.p013jt.core.modle.AdError;

/* JADX INFO: loaded from: classes.dex */
public interface JuTuiNativeAdLoadListener {
    void onAdLoadFail(AdError adError);

    void onAdLoadSuccess(List<JuTuiNativeAdData> list);
}
