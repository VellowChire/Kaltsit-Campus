package com.byazt.p487kp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p399gv.C8075y;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11112ab;
import com.byazt.p823zt.C11192a;
import com.byazt.sto.C10008a;
import com.byazt.wuj.C10554vf;
import com.byazt.wwl.C10582vf;

/* JADX INFO: renamed from: com.byazt.kp.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 120})
public class C8678mj extends C8673a {

    /* JADX INFO: renamed from: cz */
    public TextView f38395cz;

    /* JADX INFO: renamed from: h */
    public ImageView f38396h;

    /* JADX INFO: renamed from: jq */
    public TextView f38397jq;

    /* JADX INFO: renamed from: lg */
    public TTRoundRectImageView f38398lg;

    /* JADX INFO: renamed from: qa */
    public TextView f38399qa;

    /* JADX INFO: renamed from: tn */
    public UpieImageView f38400tn;

    public C8678mj(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        super(tTBaseVideoActivity, c7088k, z);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        super.mo40138vf();
        this.f38354g = (FrameLayout) this.f38351a.findViewById(2114387915);
        m40202vf((View) this.f38358mj);
        if (C10554vf.m51549vf(this.f38359t)) {
            m40198dt();
        } else {
            m40200t();
            m40197a();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40197a() {
        int i = (int) (this.f38355i * 1000.0f);
        if (i == 666 || i == 1500 || i == 1777 || i == 562 || i == 1000) {
            return;
        }
        m40201vf(this.f38352dt == 1 ? 0.562f : 1.777f);
    }

    /* JADX INFO: renamed from: vf */
    private void m40202vf(View view) {
        C7088k c7088k = this.f38359t;
        if (c7088k == null || view == null) {
            return;
        }
        final float fM28187eo = c7088k.m28187eo();
        if (fM28187eo <= 0.0f) {
            return;
        }
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.kp.mj.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), C11112ab.m54256t(C9390c.getContext(), fM28187eo));
            }
        });
        view.setClipToOutline(true);
    }

    /* JADX INFO: renamed from: t */
    private void m40200t() {
        TextView textView;
        this.f38396h = (ImageView) this.f38351a.findViewById(2114387712);
        this.f38398lg = (TTRoundRectImageView) this.f38351a.findViewById(2114387722);
        this.f38399qa = (TextView) this.f38351a.findViewById(2114387702);
        this.f38395cz = (TextView) this.f38351a.findViewById(2114387962);
        this.f38397jq = (TextView) this.f38351a.findViewById(2114387719);
        if (C10582vf.m51630dt(this.f38359t)) {
            UpieImageView upieImageView = new UpieImageView(this.f38396h.getContext(), C10582vf.m51632g(this.f38359t), AbstractC7655vf.m33171vf(this.f38359t), C10582vf.m51631fo(this.f38359t));
            this.f38400tn = upieImageView;
            upieImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (!TextUtils.isEmpty(this.f38359t.m28526yr()) && (textView = this.f38395cz) != null) {
            textView.setText(this.f38359t.m28526yr());
        }
        if (C7104ox.m28719lg(this.f38359t) != null && C7088k.m28108t(this.f38359t)) {
            C11112ab.m54270vf((View) this.f38396h, 8);
            C11112ab.m54270vf((View) this.f38354g, 0);
        } else {
            m40140vf(this.f38396h, this.f38400tn);
            C11112ab.m54270vf((View) this.f38396h, 0);
            C11112ab.m54270vf((View) this.f38354g, 8);
        }
        C7109r c7109rM28385su = this.f38359t.m28385su();
        if (c7109rM28385su != null) {
            C8661a.m40082vf(c7109rM28385su).mo35633to(this.f38398lg);
        }
        TextView textView2 = this.f38399qa;
        if (textView2 != null) {
            textView2.setText(m40130h());
        }
        TextView textView3 = this.f38397jq;
        if (textView3 != null) {
            textView3.setText(m40134lg());
        }
        C11112ab.m54280vf((TextView) this.f38351a.findViewById(2114387658), this.f38359t);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: dt */
    public void mo40128dt(int i) {
        C11112ab.m54270vf((View) this.f38363z, i);
    }

    /* JADX INFO: renamed from: dt */
    private void m40198dt() {
        this.f38363z = (RelativeLayout) this.f38351a.findViewById(2114387844);
        this.f38357l = (TextView) this.f38351a.findViewById(2114387716);
        if (C7096mp.m28597vf(this.f38359t)) {
            String strM28599y = C7096mp.m28599y(this.f38359t);
            if (TextUtils.isEmpty(strM28599y)) {
                return;
            }
            C8661a.m40084vf(strM28599y).config(Bitmap.Config.ARGB_4444).type(2).mo35635to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.kp.mj.2
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                    Bitmap bitmapM54927vf = C11192a.m54927vf(C8678mj.this.f38351a, interfaceC10800qa.getResult(), 25);
                    if (bitmapM54927vf == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(C8678mj.this.f38351a.getResources(), bitmapM54927vf);
                    C8075y.m36205vf(new Runnable() { // from class: com.byazt.kp.mj.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup viewGroup = C8678mj.this.f38358mj;
                            if (viewGroup != null) {
                                viewGroup.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40201vf(float f) {
        float fMin;
        float fMax;
        int iMax;
        float fM40199i = m40199i();
        float fM40204w = m40204w();
        if (this.f38352dt == 2) {
            fMin = Math.max(fM40199i, fM40204w);
            fMax = Math.min(fM40199i, fM40204w);
        } else {
            fMin = Math.min(fM40199i, fM40204w);
            fMax = Math.max(fM40199i, fM40204w);
        }
        int iMin = (int) (Math.min(fMin, fMax) * this.f38359t.m28334oy());
        if (this.f38352dt != 2) {
            TTBaseVideoActivity tTBaseVideoActivity = this.f38351a;
            fMax -= C11112ab.m54235dt(tTBaseVideoActivity, C11112ab.m54239fo((Context) tTBaseVideoActivity));
        }
        if (this.f38352dt != 2) {
            float f2 = iMin;
            iMin = (int) Math.max((fMax - (((fMin - f2) - f2) / f)) / 2.0f, 0.0f);
            iMax = iMin;
        } else {
            float f3 = iMin;
            iMax = (int) Math.max((fMin - (((fMax - f3) - f3) * f)) / 2.0f, 0.0f);
        }
        float f4 = iMin;
        float f5 = iMax;
        try {
            this.f38351a.getWindow().getDecorView().setPadding(C11112ab.m54256t(this.f38351a, f5), C11112ab.m54256t(this.f38351a, f4), C11112ab.m54256t(this.f38351a, f5), C11112ab.m54256t(this.f38351a, f4));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private float m40199i() {
        return C11112ab.m54235dt(this.f38351a, C11112ab.m54292y((Context) this.f38351a));
    }

    /* JADX INFO: renamed from: w */
    private float m40204w() {
        return C11112ab.m54235dt(this.f38351a, C11112ab.m54241g((Context) this.f38351a));
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40141vf(C10008a c10008a, C10008a c10008a2) {
        m40203vf(this.f38395cz, c10008a, c10008a);
        m40203vf(this.f38357l, c10008a, c10008a);
        m40203vf(this.f38354g, c10008a2, c10008a2);
        m40203vf(this.f38396h, c10008a2, c10008a2);
        m40203vf(this.f38398lg, c10008a2, c10008a2);
        m40203vf(this.f38399qa, c10008a2, c10008a2);
        m40203vf(this.f38397jq, c10008a2, c10008a2);
        m40203vf(this.f38358mj, c10008a2, c10008a2);
        m40203vf(this.f38400tn, c10008a2, c10008a2);
    }

    /* JADX INFO: renamed from: vf */
    private void m40203vf(View view, C10008a c10008a, View.OnTouchListener onTouchListener) {
        if (view == null) {
            return;
        }
        view.setOnTouchListener(onTouchListener);
        view.setOnClickListener(c10008a);
    }
}
