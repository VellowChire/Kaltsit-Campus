package p007cj.mobile;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import p007cj.mobile._kw;
import p007cj.mobile.p012fw.component.video.PtgVideoView;
import p007cj.mobile.p012fw.component.videoplayer2.PtgCoreVideo;

/* JADX INFO: loaded from: classes.dex */
public final class _j5 extends _j8 implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public PtgCoreVideo f1452_a;

    /* JADX INFO: renamed from: _b */
    public _j6 f1453_b;

    /* JADX INFO: renamed from: _c */
    public _kb f1454_c;

    /* JADX INFO: renamed from: _d */
    public final Handler f1455_d;

    /* JADX INFO: renamed from: _e */
    public final RunnableC1599_a f1456_e;

    /* JADX INFO: renamed from: cj.mobile._j5$_a */
    public class RunnableC1599_a implements Runnable {
        public RunnableC1599_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int currentPosition = _j5.this.f1452_a.getCurrentPosition();
            int duration = _j5.this.f1452_a.getDuration();
            _kb _kbVar = _j5.this.f1454_c;
            if (_kbVar != null) {
                long j = duration;
                long j2 = currentPosition;
                _kw.InterfaceC1633_b interfaceC1633_b = ((_l5) _kbVar).f1746_b;
                if (interfaceC1633_b != null) {
                    interfaceC1633_b.mo661_a(j, j2);
                }
            }
            _j5.this.f1455_d.removeCallbacks(this);
            _j5 _j5Var = _j5.this;
            _j5Var.f1455_d.postDelayed(_j5Var.f1456_e, 1000L);
        }
    }

    public _j5(Context context) {
        super(context);
        this.f1455_d = new Handler();
        this.f1456_e = new RunnableC1599_a();
    }

    @Override // p007cj.mobile._j8
    /* JADX INFO: renamed from: _a */
    public final void mo799_a() {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    @Override // p007cj.mobile._j8
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo800_a(int i) {
        if (i == -1 || i == 0) {
            m803_d();
        } else if (i == 3) {
            m802_c();
        } else if (i != 4) {
            if (i == 7) {
                m803_d();
                int duration = this.f1452_a.getDuration();
                _kb _kbVar = this.f1454_c;
                if (_kbVar != null) {
                    long j = duration;
                    _kw.InterfaceC1633_b interfaceC1633_b = ((_l5) _kbVar).f1746_b;
                    if (interfaceC1633_b != null) {
                        interfaceC1633_b.mo661_a(j, j);
                    }
                }
            } else if (i == 10) {
            }
        }
        _kb _kbVar2 = this.f1454_c;
        if (_kbVar2 != null) {
            _l5 _l5Var = (_l5) _kbVar2;
            _l5Var.f1747_c.getClass();
            if (4 == i) {
                _l9 _l9Var = _l5Var.f1747_c.f2781_k;
                if (_l9Var != null) {
                    _l9Var.f1765_n.set(2);
                }
                _l5Var.f1747_c.m1251_a(true);
                _kz _kzVar = _l5Var.f1747_c.f2788_r;
                if (_kzVar != null) {
                    _kzVar.onVideoPause();
                    return;
                }
                return;
            }
            if (3 == i) {
                _l9 _l9Var2 = _l5Var.f1747_c.f2781_k;
                if (_l9Var2 != null) {
                    _l9Var2.f1765_n.set(1);
                }
                _l5Var.f1747_c.m1251_a(false);
                PtgVideoView ptgVideoView = _l5Var.f1747_c;
                ImageView imageView = ptgVideoView.f2777_g;
                if (imageView != null) {
                    imageView.postDelayed(new _l8(ptgVideoView), 500L);
                }
                _kz _kzVar2 = _l5Var.f1747_c.f2788_r;
                if (_kzVar2 != null) {
                    if (!_l5Var.f1745_a) {
                        _kzVar2.onVideoResume();
                        return;
                    } else {
                        _l5Var.f1745_a = false;
                        _kzVar2.onVideoStart();
                        return;
                    }
                }
                return;
            }
            if (2 == i) {
                if (!_l5Var.f1747_c.f2787_q.get()) {
                    PtgVideoView ptgVideoView2 = _l5Var.f1747_c;
                    if (ptgVideoView2.f1715_a != null) {
                        ptgVideoView2.f2787_q.set(true);
                        _l5Var.f1747_c.f1715_a.mo397_a();
                    }
                }
                PtgVideoView ptgVideoView3 = _l5Var.f1747_c;
                ptgVideoView3.setSoundMute(ptgVideoView3.f2773_c == 0);
                return;
            }
            if (7 != i) {
                if (-1 == i) {
                    _l5Var.f1747_c.m1251_a(false);
                    return;
                }
                return;
            }
            _l5Var.f1747_c.m1251_a(false);
            PtgVideoView ptgVideoView4 = _l5Var.f1747_c;
            C1522_f c1522_f = ptgVideoView4.f2782_l;
            _ky _kyVar = ptgVideoView4.f2783_m;
            if (_kyVar != null) {
                _kyVar.m869_a(c1522_f, -1L);
            }
            MediaPlayer.OnCompletionListener onCompletionListener = _l5Var.f1747_c.f2789_s;
            if (onCompletionListener != null) {
                onCompletionListener.onCompletion(null);
            }
        }
    }

    @Override // p007cj.mobile._j8
    /* JADX INFO: renamed from: _b */
    public final void mo801_b() {
        m803_d();
    }

    /* JADX INFO: renamed from: _c */
    public final void m802_c() {
        this.f1455_d.removeCallbacks(this.f1456_e);
        this.f1455_d.post(this.f1456_e);
    }

    /* JADX INFO: renamed from: _d */
    public final void m803_d() {
        this.f1455_d.removeCallbacks(this.f1456_e);
    }

    @Override // p007cj.mobile._j8
    public _j6 getInfo() {
        return this.f1453_b;
    }

    @Override // p007cj.mobile._j8
    public PtgCoreVideo getVideoPlayer() {
        return this.f1452_a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        PtgCoreVideo ptgCoreVideo = this.f1452_a;
        if (ptgCoreVideo == null) {
            return;
        }
        if (i != 0) {
            PtgCoreVideo.m1263_a(new _iu(ptgCoreVideo));
            m803_d();
        } else {
            if (ptgCoreVideo.getCurrentPosition() == this.f1452_a.getDuration() || this.f1452_a.getCurrStatus() != 3) {
                return;
            }
            m802_c();
        }
    }

    @Override // p007cj.mobile._j8
    public void setInfo(_j6 _j6Var) {
        this.f1453_b = _j6Var;
    }

    public void setPlayerListener(_kb _kbVar) {
        this.f1454_c = _kbVar;
    }

    @Override // p007cj.mobile._j8
    public void setVideoPlayer(PtgCoreVideo ptgCoreVideo) {
        this.f1452_a = ptgCoreVideo;
    }
}
