package com.smartdigimkt.p1415u1;

import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.u1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19004d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseAnimPlayerView f70149a;

    public RunnableC19004d(BaseAnimPlayerView baseAnimPlayerView) {
        this.f70149a = baseAnimPlayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HandlerC19003c handlerC19003c;
        while (true) {
            BaseAnimPlayerView baseAnimPlayerView = this.f70149a;
            if (!baseAnimPlayerView.f69517j) {
                return;
            }
            if (baseAnimPlayerView.f69519l || (handlerC19003c = baseAnimPlayerView.f69521n) == null) {
                try {
                    Thread.sleep(10L);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } else {
                try {
                    handlerC19003c.sendEmptyMessage(1);
                } catch (Throwable unused) {
                }
                try {
                    Thread.sleep(200L);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }
}
