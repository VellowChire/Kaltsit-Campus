package com.meishu.sdk.meishu_ad;

import android.view.View;
import android.view.ViewParent;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.n0 */
/* JADX INFO: compiled from: MediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC16223n0 {

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.n0$a */
    /* JADX INFO: compiled from: MediaView.java */
    public interface a {
        void onCompleted();
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.n0$b */
    /* JADX INFO: compiled from: MediaView.java */
    public interface b {
        void onKeepTimeFinished();
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.n0$c */
    /* JADX INFO: compiled from: MediaView.java */
    public interface c {
        void onLoaded(InterfaceC16223n0 interfaceC16223n0);
    }

    /* JADX INFO: renamed from: a */
    void mo72076a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo72077a(b bVar, long j);

    /* JADX INFO: renamed from: a */
    boolean mo72078a();

    ViewParent getParent();

    View getVideoView();

    void mute();

    void pause();

    void replay();

    void resume();

    void setNativeAdMediaListener(InterfaceC16232e interfaceC16232e);

    void setVideoPath(String str);

    void start();

    void unmute();
}
