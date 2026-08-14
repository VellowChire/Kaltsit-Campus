package p007cj.mobile;

import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _he implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ NiceVideoPlayer f1317_a;

    public _he(NiceVideoPlayer niceVideoPlayer) {
        this.f1317_a = niceVideoPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NiceVideoPlayer niceVideoPlayer = this.f1317_a;
        if (niceVideoPlayer.f2801_d == null) {
            return;
        }
        if (niceVideoPlayer.f2806_i == 4 || !((Boolean) NiceVideoPlayer.m1254_a(new _hb(niceVideoPlayer), Boolean.FALSE)).booleanValue()) {
            this.f1317_a.f2801_d.start();
            NiceVideoPlayer niceVideoPlayer2 = this.f1317_a;
            niceVideoPlayer2.f2806_i = 3;
            niceVideoPlayer2.m1257_a(8);
            return;
        }
        NiceVideoPlayer niceVideoPlayer3 = this.f1317_a;
        int i = niceVideoPlayer3.f2806_i;
        if (i == 6) {
            niceVideoPlayer3.f2801_d.start();
            NiceVideoPlayer niceVideoPlayer4 = this.f1317_a;
            niceVideoPlayer4.f2806_i = 5;
            niceVideoPlayer4.m1257_a(5);
            return;
        }
        if (i == 7 || i == -1) {
            niceVideoPlayer3.f2801_d.reset();
            NiceVideoPlayer niceVideoPlayer5 = this.f1317_a;
            niceVideoPlayer5.getClass();
            NiceVideoPlayer.m1256_a(new _hc(niceVideoPlayer5));
        }
    }
}
