package com.smartdigimkt.p1426w0;

import android.media.MediaCodec;
import android.os.Handler;
import android.view.Surface;

/* JADX INFO: renamed from: com.smartdigimkt.w0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C19152f implements MediaCodec.OnFrameRenderedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19153g f70517a;

    public C19152f(C19153g c19153g, MediaCodec mediaCodec) {
        this.f70517a = c19153g;
        mediaCodec.setOnFrameRenderedListener(this, new Handler());
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        C19153g c19153g = this.f70517a;
        if (this == c19153g.f70556y0 && !c19153g.f70536e0) {
            c19153g.f70536e0 = true;
            C19165s c19165s = c19153g.f70525T;
            Surface surface = c19153g.f70533b0;
            if (c19165s.f70598b != null) {
                c19165s.f70597a.post(new RunnableC19163q(c19165s, surface));
            }
        }
    }
}
