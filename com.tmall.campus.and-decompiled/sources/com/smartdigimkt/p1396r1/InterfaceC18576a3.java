package com.smartdigimkt.p1396r1;

import android.view.View;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1439y1.InterfaceC19220c;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;

/* JADX INFO: renamed from: com.smartdigimkt.r1.a3 */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC18576a3 {
    void destroyPlayerView(int i);

    long getVideoCurrentPosition();

    void initPlayerView(AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC19220c interfaceC19220c, C18491c c18491c);

    void pauseVideo();

    void resumeVideo();

    void setATImproveClickViewController(AbstractC17949c abstractC17949c);

    void setAutoPlay(String str);

    void setIsMuted(boolean z);

    void setPlayerOnClickListener(View.OnClickListener onClickListener);

    void setVideoListener(SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener);
}
