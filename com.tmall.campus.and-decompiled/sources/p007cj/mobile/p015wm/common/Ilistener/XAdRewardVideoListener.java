package p007cj.mobile.p015wm.common.Ilistener;

import android.os.Bundle;
import p007cj.mobile.p015wm.common.Ibase.XAdBaseListener;

/* JADX INFO: loaded from: classes.dex */
public interface XAdRewardVideoListener extends XAdBaseListener {
    void onAdClose();

    void onAdLoad();

    void onExposureFailed(String str);

    void onRewarded(boolean z, Bundle bundle);

    void onVideoComplete();

    void onVideoError(String str);
}
