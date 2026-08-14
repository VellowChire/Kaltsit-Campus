package com.meishu.sdk.meishu_ad.reward;

import android.media.MediaPlayer;
import com.meishu.sdk.core.safe.C16029e;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e;
import java.util.Iterator;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.h */
/* JADX INFO: compiled from: FullScreenMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16257h extends C16029e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenMediaView f60778a;

    public C16257h(FullScreenMediaView fullScreenMediaView) {
        this.f60778a = fullScreenMediaView;
    }

    @Override // com.meishu.sdk.core.safe.C16029e
    /* JADX INFO: renamed from: a */
    public void mo71781a(MediaPlayer mediaPlayer) {
        InterfaceC16223n0.b bVar;
        FullScreenMediaView fullScreenMediaView = this.f60778a;
        fullScreenMediaView.f60769p = false;
        fullScreenMediaView.f60756c.setVisibility(8);
        fullScreenMediaView.m72118d();
        if (fullScreenMediaView.f60759f <= 0 && (bVar = fullScreenMediaView.f60758e) != null) {
            bVar.onKeepTimeFinished();
        }
        Iterator<InterfaceC16223n0.a> it = fullScreenMediaView.f60770q.iterator();
        while (it.hasNext()) {
            it.next().onCompleted();
        }
        InterfaceC16232e interfaceC16232e = fullScreenMediaView.f60760g;
        if (interfaceC16232e != null) {
            interfaceC16232e.onVideoComplete();
        }
    }
}
