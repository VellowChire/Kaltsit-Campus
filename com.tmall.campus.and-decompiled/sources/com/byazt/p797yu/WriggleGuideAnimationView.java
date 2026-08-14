package com.byazt.p797yu;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7040fo;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p505ln.C8825pw;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1757})
public class WriggleGuideAnimationView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public TextView f50372a;

    /* JADX INFO: renamed from: dt */
    public TextView f50373dt;

    /* JADX INFO: renamed from: g */
    public boolean f50374g;

    /* JADX INFO: renamed from: i */
    public InterfaceC10998vf f50375i;

    /* JADX INFO: renamed from: mj */
    public LottieAnimationView f50376mj;

    /* JADX INFO: renamed from: t */
    public C8825pw f50377t;

    /* JADX INFO: renamed from: vf */
    public int f50378vf;

    /* JADX INFO: renamed from: w */
    public LinearLayout f50379w;

    /* JADX INFO: renamed from: y */
    public C7040fo f50380y;

    /* JADX INFO: renamed from: com.byazt.yu.WriggleGuideAnimationView$vf */
    public interface InterfaceC10998vf {
        /* JADX INFO: renamed from: vf */
        void mo38514vf();
    }

    public WriggleGuideAnimationView(Context context, View view, C7040fo c7040fo, boolean z, int i) {
        super(context);
        this.f50380y = c7040fo;
        this.f50374g = z;
        this.f50378vf = i;
        m53711vf(context, view);
    }

    /* JADX INFO: renamed from: vf */
    private void m53711vf(Context context, View view) {
        setClipChildren(false);
        addView(view);
        this.f50379w = (LinearLayout) findViewById(2097610722);
        this.f50372a = (TextView) findViewById(2097610719);
        this.f50373dt = (TextView) findViewById(2097610718);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(2097610706);
        this.f50376mj = lottieAnimationView;
        lottieAnimationView.setAnimation("lottie_json/twist_multi_angle.json");
        this.f50376mj.setImageAssetsFolder("images/");
        this.f50376mj.m37938vf(true);
    }

    public void setShakeText(String str) {
        this.f50373dt.setText(str);
    }

    public LinearLayout getWriggleLayout() {
        return this.f50379w;
    }

    public View getWriggleProgressIv() {
        return this.f50376mj;
    }

    public TextView getTopTextView() {
        return this.f50372a;
    }

    public void setOnShakeViewListener(InterfaceC10998vf interfaceC10998vf) {
        this.f50375i = interfaceC10998vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m53712vf() {
        postDelayed(new Runnable() { // from class: com.byazt.yu.WriggleGuideAnimationView.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    WriggleGuideAnimationView.this.f50376mj.m37932vf();
                } catch (Throwable unused) {
                }
            }
        }, 500L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.f50377t == null) {
                this.f50377t = new C8825pw(getContext().getApplicationContext(), 2, this.f50374g);
            }
            this.f50377t.m41111vf(new C8825pw.vf() { // from class: com.byazt.yu.WriggleGuideAnimationView.2
                @Override // com.byazt.p505ln.C8825pw.vf
                /* JADX INFO: renamed from: vf */
                public void mo29568vf(int i) {
                    if (i == 2 && WriggleGuideAnimationView.this.isShown() && WriggleGuideAnimationView.this.f50375i != null) {
                        WriggleGuideAnimationView.this.f50375i.mo38514vf();
                    }
                }
            });
            if (this.f50380y != null) {
                this.f50377t.m41100a(r0.m27099t());
                this.f50377t.m41116w(this.f50380y.m27096i());
                this.f50377t.m41112vf(this.f50380y.m27105w());
                this.f50377t.m41102a(this.f50380y.m27106y());
            }
            this.f50377t.m41115vf(this.f50378vf);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8825pw c8825pw = this.f50377t;
        if (c8825pw != null) {
            c8825pw.m41101a(this.f50378vf);
        }
        try {
            LottieAnimationView lottieAnimationView = this.f50376mj;
            if (lottieAnimationView != null) {
                lottieAnimationView.m37940w();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        C8825pw c8825pw = this.f50377t;
        if (c8825pw != null) {
            if (z) {
                c8825pw.m41115vf(this.f50378vf);
            } else {
                c8825pw.m41101a(this.f50378vf);
            }
        }
    }
}
