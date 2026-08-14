package com.anythink.core.api;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.basead.p105b.C4471b;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4564n;
import com.anythink.core.common.p121h.C4672n;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAd implements IATThirdPartyMaterial {
    public abstract void clear(View view);

    public abstract void destroy();

    public abstract ViewGroup getCustomAdContainer();

    public abstract C4672n getDetail();

    @Override // com.anythink.core.api.IATThirdPartyMaterial
    public abstract Map<String, Object> getNetworkInfoMap();

    public abstract boolean isNativeExpress();

    public boolean isValid() {
        return true;
    }

    public abstract void pauseVideo();

    public abstract void registerListener(View view, ATNativeAdInfo.AdPrepareInfo adPrepareInfo);

    public abstract void registerListener(View view, List<View> list, FrameLayout.LayoutParams layoutParams);

    public abstract void registerListener(View view, List<View> list, FrameLayout.LayoutParams layoutParams, C4471b c4471b);

    public abstract void resumeVideo();

    public abstract void setDevParams(Map<String, Object> map);

    public abstract void setNativeEventListener(InterfaceC4564n interfaceC4564n);

    public abstract void setNetworkInfoMap(Map<String, Object> map);

    public abstract void setTrackingInfo(C4672n c4672n);

    public abstract void setVideoMute(boolean z);

    public final void runOnMainThread(Runnable runnable) {
        C4569s.m8182b().m8293b(runnable);
    }
}
