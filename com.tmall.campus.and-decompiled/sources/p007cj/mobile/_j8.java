package p007cj.mobile;

import android.content.Context;
import android.widget.FrameLayout;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public abstract class _j8 extends FrameLayout {
    public _j8(Context context) {
        super(context, null, 0);
    }

    /* JADX INFO: renamed from: _a */
    public abstract void mo799_a();

    /* JADX INFO: renamed from: _a */
    public abstract void mo800_a(int i);

    /* JADX INFO: renamed from: _b */
    public abstract void mo801_b();

    public abstract _j6 getInfo();

    public abstract PtgCoreVideo getVideoPlayer();

    public abstract void setInfo(_j6 _j6Var);

    public abstract void setVideoPlayer(PtgCoreVideo ptgCoreVideo);
}
