package com.smartdigimkt.sdk.api.business.express;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IExpressComponent {
    public abstract void destroy();

    public abstract int getAdType();

    public abstract View getBannerView();

    public abstract View getMBOutNativeAdvancedViewGroup();

    public abstract boolean isReady();

    public abstract void registerBannerListener();

    public abstract void registerNativeTemplateListener();

    public abstract void setCloseBtnSateFromOut(int i);

    public abstract void setListener(InterfaceC18164a interfaceC18164a);

    public abstract void setLogoSizeHAndW(int i, int i2);

    public abstract void setMuteStateFromOut(int i);

    public abstract void setPauseState(int i);

    public abstract void setPlayModeFromOut(int i);

    public abstract void setResumeState(int i);

    public abstract boolean showInterstitial(Activity activity, Map<String, Object> map, String str, String str2);

    public abstract boolean showRewardedVideo(Activity activity, Map<String, Object> map, String str, String str2);

    public abstract boolean showSplash(ViewGroup viewGroup, Map<String, Object> map);
}
