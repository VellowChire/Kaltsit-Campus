package p007cj.mobile;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _kw extends _h1 implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: _l */
    public ImageView f1721_l;

    /* JADX INFO: renamed from: _m */
    public ImageView f1722_m;

    /* JADX INFO: renamed from: _n */
    public LinearLayout f1723_n;

    /* JADX INFO: renamed from: _o */
    public TextView f1724_o;

    /* JADX INFO: renamed from: _p */
    public ProgressBar f1725_p;

    /* JADX INFO: renamed from: _q */
    public LinearLayout f1726_q;

    /* JADX INFO: renamed from: _r */
    public TextView f1727_r;

    /* JADX INFO: renamed from: _s */
    public _eo f1728_s;

    /* JADX INFO: renamed from: _t */
    public long f1729_t;

    /* JADX INFO: renamed from: _u */
    public InterfaceC1633_b f1730_u;

    /* JADX INFO: renamed from: _v */
    public InterfaceC1632_a f1731_v;

    /* JADX INFO: renamed from: cj.mobile._kw$_a */
    public interface InterfaceC1632_a {
        /* JADX INFO: renamed from: _a */
        void mo868_a(int i);
    }

    /* JADX INFO: renamed from: cj.mobile._kw$_b */
    public interface InterfaceC1633_b {
        /* JADX INFO: renamed from: _a */
        void mo661_a(long j, long j2);
    }

    public _kw(Context context) {
        super(context);
        m867_f();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p007cj.mobile._h1
    /* JADX INFO: renamed from: _a */
    public final void mo733_a(int i) {
        if (i == -1) {
            m732_a();
            this.f1726_q.setVisibility(0);
        } else if (i != 1) {
            switch (i) {
                case 3:
                    this.f1723_n.setVisibility(8);
                    m736_d();
                    break;
                case 4:
                    this.f1723_n.setVisibility(8);
                    m732_a();
                    break;
                case 5:
                    this.f1723_n.setVisibility(0);
                    this.f1724_o.setText("正在缓冲中...");
                    break;
                case 6:
                    this.f1724_o.setText("正在缓冲中...");
                    break;
                case 7:
                    m732_a();
                    this.f1721_l.setVisibility(0);
                    _eo _eoVar = this.f1728_s;
                    if (_eoVar != null) {
                        long duration = _eoVar.getDuration();
                        InterfaceC1633_b interfaceC1633_b = this.f1730_u;
                        if (interfaceC1633_b != null) {
                            interfaceC1633_b.mo661_a(duration, duration);
                        }
                    }
                    break;
                case 8:
                    m736_d();
                    break;
            }
        } else {
            this.f1721_l.setVisibility(8);
            this.f1723_n.setVisibility(0);
            this.f1724_o.setText("正在准备...");
            this.f1726_q.setVisibility(8);
            this.f1722_m.setVisibility(8);
        }
        InterfaceC1632_a interfaceC1632_a = this.f1731_v;
        if (interfaceC1632_a != null) {
            interfaceC1632_a.mo868_a(i);
        }
    }

    @Override // p007cj.mobile._h1
    /* JADX INFO: renamed from: _b */
    public final void mo734_b() {
    }

    @Override // p007cj.mobile._h1
    /* JADX INFO: renamed from: _c */
    public final void mo735_c() {
        m732_a();
        ImageView imageView = this.f1722_m;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.f1721_l;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        LinearLayout linearLayout = this.f1723_n;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.f1726_q;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    @Override // p007cj.mobile._h1
    /* JADX INFO: renamed from: _e */
    public final void mo737_e() {
        InterfaceC1633_b interfaceC1633_b;
        long currentPosition = this.f1728_s.getCurrentPosition();
        long duration = this.f1728_s.getDuration();
        if (this.f1729_t != currentPosition && (interfaceC1633_b = this.f1730_u) != null) {
            interfaceC1633_b.mo661_a(duration, currentPosition);
        }
        this.f1729_t = currentPosition;
        ProgressBar progressBar = this.f1725_p;
        if (progressBar != null) {
            progressBar.setProgress((int) ((currentPosition * 100.0f) / duration));
        }
    }

    /* JADX INFO: renamed from: _f */
    public final void m867_f() {
        LayoutInflater.from(getContext()).inflate(C1244R.layout.fw_video_palyer_controller, (ViewGroup) this, true);
        this.f1722_m = (ImageView) findViewById(C1244R.id.ptgVideoCenterStart);
        this.f1721_l = (ImageView) findViewById(C1244R.id.ptgVideoImage);
        this.f1723_n = (LinearLayout) findViewById(C1244R.id.ptgVideoLoading);
        this.f1724_o = (TextView) findViewById(C1244R.id.ptgVideoLoadText);
        this.f1725_p = (ProgressBar) findViewById(C1244R.id.ptgVideoChangePositionProgress);
        this.f1726_q = (LinearLayout) findViewById(C1244R.id.ptgVideoError);
        this.f1727_r = (TextView) findViewById(C1244R.id.ptgVideoRetry);
        this.f1722_m.setOnClickListener(this);
        this.f1727_r.setOnClickListener(this);
    }

    @Override // p007cj.mobile._h1
    public ImageView getImageView() {
        return this.f1721_l;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f1722_m) {
            NiceVideoPlayer niceVideoPlayer = (NiceVideoPlayer) this.f1728_s;
            if (niceVideoPlayer.f2806_i == 0) {
                niceVideoPlayer.m1260_d();
                return;
            }
            return;
        }
        if (view == this.f1727_r) {
            NiceVideoPlayer niceVideoPlayer2 = (NiceVideoPlayer) this.f1728_s;
            niceVideoPlayer2.getClass();
            NiceVideoPlayer.m1256_a(new _he(niceVideoPlayer2));
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        NiceVideoPlayer niceVideoPlayer = (NiceVideoPlayer) this.f1728_s;
        int i = niceVideoPlayer.f2806_i;
        if (i == 6 || i == 4) {
            niceVideoPlayer.getClass();
            NiceVideoPlayer.m1256_a(new _he(niceVideoPlayer));
        }
        long duration = (long) ((this.f1728_s.getDuration() * ((long) seekBar.getProgress())) / 100.0f);
        NiceVideoPlayer niceVideoPlayer2 = (NiceVideoPlayer) this.f1728_s;
        niceVideoPlayer2.getClass();
        NiceVideoPlayer.m1256_a(new _h3(niceVideoPlayer2, duration));
    }

    @Override // p007cj.mobile._h1
    public void setImage(int i) {
        this.f1721_l.setImageResource(i);
    }

    @Override // p007cj.mobile._h1
    public void setNiceVideoPlayer(_eo _eoVar) {
        super.setNiceVideoPlayer(_eoVar);
        this.f1728_s = _eoVar;
    }

    public void setPlayStateChanged(InterfaceC1632_a interfaceC1632_a) {
        this.f1731_v = interfaceC1632_a;
    }

    public void setProgressListener(InterfaceC1633_b interfaceC1633_b) {
        this.f1730_u = interfaceC1633_b;
    }

    public void setUrl(String str) {
        _eo _eoVar;
        if (str == null || (_eoVar = this.f1728_s) == null) {
            return;
        }
        NiceVideoPlayer niceVideoPlayer = (NiceVideoPlayer) _eoVar;
        niceVideoPlayer.f2808_k = str;
        niceVideoPlayer.f2809_l = null;
    }
}
