package p007cj.mobile;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Timer;
import java.util.TimerTask;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public abstract class _h1 extends FrameLayout implements View.OnTouchListener {

    /* JADX INFO: renamed from: _a */
    public Timer f1282_a;

    /* JADX INFO: renamed from: _b */
    public C1578_a f1283_b;

    /* JADX INFO: renamed from: _c */
    public _eo f1284_c;

    /* JADX INFO: renamed from: _d */
    public float f1285_d;

    /* JADX INFO: renamed from: _e */
    public float f1286_e;

    /* JADX INFO: renamed from: _f */
    public boolean f1287_f;

    /* JADX INFO: renamed from: _g */
    public boolean f1288_g;

    /* JADX INFO: renamed from: _h */
    public boolean f1289_h;

    /* JADX INFO: renamed from: _i */
    public long f1290_i;

    /* JADX INFO: renamed from: _j */
    public float f1291_j;

    /* JADX INFO: renamed from: _k */
    public long f1292_k;

    /* JADX INFO: renamed from: cj.mobile._h1$_a */
    public class C1578_a extends TimerTask {

        /* JADX INFO: renamed from: cj.mobile._h1$_a$_a */
        public class _a implements Runnable {
            public _a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                _h1.this.mo737_e();
            }
        }

        public C1578_a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            _fv.f1043_a.post(new _a());
        }
    }

    public _h1(Context context) {
        super(context);
        this.f1287_f = false;
        this.f1288_g = false;
        this.f1289_h = false;
        setOnTouchListener(this);
    }

    /* JADX INFO: renamed from: _a */
    public final void m732_a() {
        Timer timer = this.f1282_a;
        if (timer != null) {
            timer.cancel();
            this.f1282_a = null;
        }
        C1578_a c1578_a = this.f1283_b;
        if (c1578_a != null) {
            c1578_a.cancel();
            this.f1283_b = null;
        }
    }

    /* JADX INFO: renamed from: _a */
    public abstract void mo733_a(int i);

    /* JADX INFO: renamed from: _b */
    public abstract void mo734_b();

    /* JADX INFO: renamed from: _c */
    public abstract void mo735_c();

    /* JADX INFO: renamed from: _d */
    public final void m736_d() {
        m732_a();
        if (this.f1282_a == null) {
            this.f1282_a = new Timer();
        }
        if (this.f1283_b == null) {
            this.f1283_b = new C1578_a();
        }
        this.f1282_a.schedule(this.f1283_b, 0L, 1000L);
    }

    /* JADX INFO: renamed from: _e */
    public abstract void mo737_e();

    public abstract ImageView getImageView();

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        NiceVideoPlayer niceVideoPlayer = (NiceVideoPlayer) this.f1284_c;
        if (niceVideoPlayer.f2807_j != 11 || (i = niceVideoPlayer.f2806_i) == 0 || i == -1 || i == 1 || i == 2 || i == 7) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f1285_d = x;
            this.f1286_e = y;
            this.f1287_f = false;
            this.f1289_h = false;
            this.f1288_g = false;
        } else if (action == 1) {
            if (this.f1287_f) {
                _eo _eoVar = this.f1284_c;
                long j = this.f1292_k;
                NiceVideoPlayer niceVideoPlayer2 = (NiceVideoPlayer) _eoVar;
                niceVideoPlayer2.getClass();
                NiceVideoPlayer.m1256_a(new _h3(niceVideoPlayer2, j));
                m736_d();
                return true;
            }
            if (this.f1288_g || this.f1289_h) {
                return true;
            }
        } else if (action == 2) {
            float f = x - this.f1285_d;
            float f2 = y - this.f1286_e;
            float fAbs = Math.abs(f);
            float fAbs2 = Math.abs(f2);
            if (!this.f1287_f && !this.f1288_g && !this.f1289_h) {
                if (fAbs >= 80.0f) {
                    m732_a();
                    this.f1287_f = true;
                    this.f1290_i = this.f1284_c.getCurrentPosition();
                } else if (fAbs2 >= 80.0f) {
                    if (this.f1285_d < getWidth() * 0.5f) {
                        this.f1289_h = true;
                        if (_h0.m730_b(getContext()) != null) {
                            this.f1291_j = _h0.m730_b(getContext()).getWindow().getAttributes().screenBrightness;
                        }
                    } else {
                        this.f1288_g = true;
                        this.f1284_c.getVolume();
                    }
                }
            }
            if (this.f1287_f) {
                long duration = this.f1284_c.getDuration();
                this.f1292_k = Math.max(0L, Math.min(duration, (long) (((duration * f) / getWidth()) + this.f1290_i)));
            }
            if (this.f1289_h) {
                float fMax = Math.max(0.0f, Math.min(this.f1291_j + (((-f2) * 3.0f) / getHeight()), 1.0f));
                Activity activityM730_b = _h0.m730_b(getContext());
                if (activityM730_b != null) {
                    WindowManager.LayoutParams attributes = activityM730_b.getWindow().getAttributes();
                    attributes.screenBrightness = fMax;
                    activityM730_b.getWindow().setAttributes(attributes);
                }
            }
        } else if (action == 3) {
        }
        return false;
    }

    public abstract void setImage(int i);

    public void setNiceVideoPlayer(_eo _eoVar) {
        this.f1284_c = _eoVar;
    }
}
