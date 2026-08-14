package com.kwad.components.p890ad.splashscreen.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15558am;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class CloseCountDownView extends LinearLayout {

    /* JADX INFO: renamed from: JS */
    private InterfaceC13549a f58294JS;

    /* JADX INFO: renamed from: Ll */
    private String f58295Ll;

    /* JADX INFO: renamed from: Lm */
    private int f58296Lm;

    /* JADX INFO: renamed from: Ln */
    private TextView f58297Ln;

    /* JADX INFO: renamed from: Lo */
    private TextView f58298Lo;

    /* JADX INFO: renamed from: Lp */
    private ImageView f58299Lp;

    /* JADX INFO: renamed from: Lq */
    private C13558a f58300Lq;

    /* JADX INFO: renamed from: Lr */
    private Runnable f58301Lr;

    /* JADX INFO: renamed from: rp */
    private boolean f58302rp;

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.widget.CloseCountDownView$a */
    public interface InterfaceC13549a {
        /* JADX INFO: renamed from: eo */
        void mo62480eo();

        /* JADX INFO: renamed from: mB */
        void mo62481mB();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m62857d(CloseCountDownView closeCountDownView) {
        int i = closeCountDownView.f58296Lm;
        closeCountDownView.f58296Lm = i - 1;
        return i;
    }

    public CloseCountDownView(Context context) {
        super(context);
        this.f58295Ll = "%ss";
        this.f58296Lm = 5;
        this.f58302rp = false;
        this.f58301Lr = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!CloseCountDownView.this.f58302rp) {
                    if (CloseCountDownView.this.f58296Lm <= 0) {
                        if (CloseCountDownView.this.f58294JS != null) {
                            CloseCountDownView.this.f58294JS.mo62481mB();
                            return;
                        }
                        return;
                    } else {
                        CloseCountDownView.this.postDelayed(this, 1000L);
                        CloseCountDownView closeCountDownView = CloseCountDownView.this;
                        closeCountDownView.m62852aB(closeCountDownView.f58296Lm);
                        CloseCountDownView.m62857d(CloseCountDownView.this);
                        return;
                    }
                }
                CloseCountDownView.this.postDelayed(this, 300L);
            }
        };
        m62853ah(context);
    }

    public CloseCountDownView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58295Ll = "%ss";
        this.f58296Lm = 5;
        this.f58302rp = false;
        this.f58301Lr = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!CloseCountDownView.this.f58302rp) {
                    if (CloseCountDownView.this.f58296Lm <= 0) {
                        if (CloseCountDownView.this.f58294JS != null) {
                            CloseCountDownView.this.f58294JS.mo62481mB();
                            return;
                        }
                        return;
                    } else {
                        CloseCountDownView.this.postDelayed(this, 1000L);
                        CloseCountDownView closeCountDownView = CloseCountDownView.this;
                        closeCountDownView.m62852aB(closeCountDownView.f58296Lm);
                        CloseCountDownView.m62857d(CloseCountDownView.this);
                        return;
                    }
                }
                CloseCountDownView.this.postDelayed(this, 300L);
            }
        };
        m62853ah(context);
    }

    public CloseCountDownView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f58295Ll = "%ss";
        this.f58296Lm = 5;
        this.f58302rp = false;
        this.f58301Lr = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!CloseCountDownView.this.f58302rp) {
                    if (CloseCountDownView.this.f58296Lm <= 0) {
                        if (CloseCountDownView.this.f58294JS != null) {
                            CloseCountDownView.this.f58294JS.mo62481mB();
                            return;
                        }
                        return;
                    } else {
                        CloseCountDownView.this.postDelayed(this, 1000L);
                        CloseCountDownView closeCountDownView = CloseCountDownView.this;
                        closeCountDownView.m62852aB(closeCountDownView.f58296Lm);
                        CloseCountDownView.m62857d(CloseCountDownView.this);
                        return;
                    }
                }
                CloseCountDownView.this.postDelayed(this, 300L);
            }
        };
        m62853ah(context);
    }

    @RequiresApi(api = 21)
    public CloseCountDownView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f58295Ll = "%ss";
        this.f58296Lm = 5;
        this.f58302rp = false;
        this.f58301Lr = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!CloseCountDownView.this.f58302rp) {
                    if (CloseCountDownView.this.f58296Lm <= 0) {
                        if (CloseCountDownView.this.f58294JS != null) {
                            CloseCountDownView.this.f58294JS.mo62481mB();
                            return;
                        }
                        return;
                    } else {
                        CloseCountDownView.this.postDelayed(this, 1000L);
                        CloseCountDownView closeCountDownView = CloseCountDownView.this;
                        closeCountDownView.m62852aB(closeCountDownView.f58296Lm);
                        CloseCountDownView.m62857d(CloseCountDownView.this);
                        return;
                    }
                }
                CloseCountDownView.this.postDelayed(this, 300L);
            }
        };
        m62853ah(context);
    }

    /* JADX INFO: renamed from: ah */
    private void m62853ah(Context context) {
        setOrientation(0);
        C15668m.inflate(context, C14385R.layout.ksad_endcard_close_view, this);
        this.f58297Ln = (TextView) findViewById(C14385R.id.ksad_ad_endcard_second);
        this.f58298Lo = (TextView) findViewById(C14385R.id.ksad_ad_endcard_line);
        ImageView imageView = (ImageView) findViewById(C14385R.id.ksad_splash_endcard_close_img);
        this.f58299Lp = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.widget.CloseCountDownView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (CloseCountDownView.this.f58294JS != null) {
                    CloseCountDownView.this.f58294JS.mo62480eo();
                }
            }
        });
    }

    /* JADX INFO: renamed from: bA */
    public final void m62862bA() {
        m62858gb();
    }

    /* JADX INFO: renamed from: bz */
    public final void m62863bz() {
        m62859gc();
    }

    public void setOnViewClickListener(InterfaceC13549a interfaceC13549a) {
        this.f58294JS = interfaceC13549a;
    }

    /* JADX INFO: renamed from: a */
    public final void m62861a(AdInfo adInfo, float f) {
        C13558a c13558aM62913ai;
        boolean zM68982dv = C15132a.m68982dv(adInfo);
        if (zM68982dv) {
            c13558aM62913ai = C13558a.m62914aj(getContext());
        } else {
            c13558aM62913ai = C13558a.m62913ai(getContext());
        }
        this.f58300Lq = c13558aM62913ai;
        c13558aM62913ai.m62915d(f);
        boolean zM68899cC = C15132a.m68899cC(adInfo);
        this.f58296Lm = C15132a.m68898cB(adInfo);
        if (zM68982dv) {
            m62860nT();
        }
        if (zM68899cC) {
            this.f58297Ln.setVisibility(0);
            this.f58298Lo.setVisibility(0);
            m62852aB(this.f58296Lm);
            float fM62917nV = this.f58300Lq.m62917nV();
            setPadding(C14445a.m66635a(getContext(), fM62917nV), 0, C14445a.m66635a(getContext(), fM62917nV), 0);
        } else {
            float fM62916nU = this.f58300Lq.m62916nU();
            setPadding(C14445a.m66635a(getContext(), fM62916nU), 0, C14445a.m66635a(getContext(), fM62916nU), 0);
        }
        m62854az();
    }

    /* JADX INFO: renamed from: nT */
    private void m62860nT() {
        C15558am.m70977a(this, this.f58300Lq.m62922nx());
        C15558am.m70977a(this.f58298Lo, this.f58300Lq.m62918nW());
        C15558am.m70977a(this.f58299Lp, this.f58300Lq.m62921nZ());
        this.f58297Ln.setTextSize(0, this.f58300Lq.m62919nX());
        this.f58298Lo.setTextSize(0, this.f58300Lq.m62919nX());
        Drawable background = getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(this.f58300Lq.m62920nY());
        }
    }

    /* JADX INFO: renamed from: cw */
    public final void m62864cw() {
        if (getHandler() != null) {
            getHandler().removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aB */
    public void m62852aB(int i) {
        this.f58297Ln.setText(String.format(this.f58295Ll, Integer.valueOf(i)));
    }

    /* JADX INFO: renamed from: az */
    private void m62854az() {
        post(this.f58301Lr);
    }

    /* JADX INFO: renamed from: gb */
    private void m62858gb() {
        this.f58302rp = true;
    }

    /* JADX INFO: renamed from: gc */
    private void m62859gc() {
        this.f58302rp = false;
    }
}
