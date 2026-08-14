package com.byazt.p370fm;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.ezd.C7726a;
import com.byazt.ivl.C8456i;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p465jp.InterfaceC8551t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p797yu.GifView;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11138qa;
import com.byazt.wwl.C10582vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 2173})
public class SplashExpressBackupView extends BackupView implements InterfaceC8551t.t {

    /* JADX INFO: renamed from: c */
    public NativeVideoTsView f33424c;

    /* JADX INFO: renamed from: cz */
    public Button f33425cz;

    /* JADX INFO: renamed from: h */
    public View f33426h;

    /* JADX INFO: renamed from: jq */
    public FrameLayout f33427jq;

    /* JADX INFO: renamed from: ju */
    public NativeExpressView f33428ju;

    /* JADX INFO: renamed from: lg */
    public GifView f33429lg;

    /* JADX INFO: renamed from: ot */
    public InterfaceC8551t.t f33430ot;

    /* JADX INFO: renamed from: qa */
    public TextView f33431qa;

    /* JADX INFO: renamed from: tn */
    public C7726a f33432tn;

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onProgressUpdate(long j, long j2) {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdContinuePlay() {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdPaused() {
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoAdStartPlay() {
    }

    public SplashExpressBackupView(Context context) {
        super(context);
        this.f33291vf = context;
        this.f33286i = "splash_ad";
    }

    @Override // com.byazt.p370fm.BackupView
    /* JADX INFO: renamed from: vf */
    public void mo34352vf(View view, int i, C7072e c7072e) {
        NativeExpressView nativeExpressView = this.f33428ju;
        if (nativeExpressView != null) {
            nativeExpressView.mo30416vf(view, i, c7072e, -1);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34469vf(C7726a c7726a, C7088k c7088k, NativeExpressView nativeExpressView) {
        this.f33282a = c7088k;
        this.f33428ju = nativeExpressView;
        this.f33292w = C11112ab.m54256t(this.f33291vf, nativeExpressView.getExpectExpressWidth());
        this.f33289mj = C11112ab.m54256t(this.f33291vf, this.f33428ju.getExpectExpressWidth());
        this.f33432tn = c7726a;
        m34456a();
        this.f33428ju.addView(this, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: a */
    private void m34456a() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.f33292w, this.f33289mj);
        }
        layoutParams.width = this.f33292w;
        layoutParams.height = this.f33289mj;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        m34464vf(this.f33282a.m28539zc(), this.f33282a);
    }

    /* JADX INFO: renamed from: vf */
    private void m34464vf(int i, C7088k c7088k) {
        if (!m34462t()) {
            if (i == 5) {
                m34461mj();
                return;
            } else {
                m34467y();
                return;
            }
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        m34459g();
                        return;
                    }
                }
            }
            if (m34457dt()) {
                m34459g();
                return;
            } else {
                m34466w();
                return;
            }
        }
        m34460i();
    }

    /* JADX INFO: renamed from: t */
    private boolean m34462t() {
        NativeExpressView nativeExpressView = this.f33428ju;
        if (nativeExpressView instanceof NativeExpressVideoView) {
            return false;
        }
        boolean z = nativeExpressView instanceof NativeExpressView;
        return true;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m34457dt() {
        C7088k c7088k = this.f33282a;
        return c7088k != null && c7088k.m28362qw() == 2;
    }

    /* JADX INFO: renamed from: i */
    private void m34460i() {
        m34458fo();
        this.f33429lg.setVisibility(0);
        this.f33427jq.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.f33429lg.getLayoutParams();
        layoutParams.height = C11112ab.m54256t(this.f33291vf, 291.0f);
        this.f33429lg.setLayoutParams(layoutParams);
        m34470vf(this.f33429lg, this.f33282a, this.f33432tn);
        this.f33431qa.setText(this.f33282a.m28345pr());
        if (this.f33282a.m28373rp() != null) {
            C11112ab.m54270vf((View) this.f33425cz, 8);
        } else {
            C11112ab.m54270vf((View) this.f33425cz, 0);
            this.f33425cz.setText(this.f33282a.m28526yr());
            mo34353vf((View) this.f33425cz, true);
        }
        setExpressBackupListener(this.f33426h);
    }

    /* JADX INFO: renamed from: w */
    private void m34466w() {
        m34458fo();
        this.f33429lg.setVisibility(0);
        this.f33427jq.setVisibility(8);
        m34470vf(this.f33429lg, this.f33282a, this.f33432tn);
        this.f33431qa.setText(this.f33282a.m28345pr());
        if (this.f33282a.m28373rp() != null) {
            C11112ab.m54270vf((View) this.f33425cz, 8);
        } else {
            C11112ab.m54270vf((View) this.f33425cz, 0);
            this.f33425cz.setText(this.f33282a.m28526yr());
            mo34353vf((View) this.f33425cz, true);
        }
        setExpressBackupListener(this.f33426h);
    }

    /* JADX INFO: renamed from: mj */
    private void m34461mj() {
        m34458fo();
        this.f33429lg.setVisibility(8);
        this.f33427jq.setVisibility(0);
        if (C7104ox.m28719lg(this.f33282a) != null) {
            NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) m34348vf(this.f33428ju);
            this.f33424c = nativeVideoTsView;
            nativeVideoTsView.setVideoAdInteractionListener(this);
            if (this.f33424c == null) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            this.f33427jq.addView(this.f33424c, layoutParams);
        }
        this.f33431qa.setText(this.f33282a.m28345pr());
        if (this.f33282a.m28373rp() != null) {
            C11112ab.m54270vf((View) this.f33425cz, 8);
        } else {
            C11112ab.m54270vf((View) this.f33425cz, 0);
            this.f33425cz.setText(this.f33282a.m28526yr());
            mo34353vf((View) this.f33425cz, true);
        }
        setExpressBackupListener(this.f33426h);
    }

    /* JADX INFO: renamed from: y */
    private void m34467y() {
        NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) m34348vf(this.f33428ju);
        this.f33424c = nativeVideoTsView;
        nativeVideoTsView.setVideoAdInteractionListener(this);
        NativeVideoTsView nativeVideoTsView2 = this.f33424c;
        if (nativeVideoTsView2 == null) {
            return;
        }
        addView(nativeVideoTsView2);
        setExpressBackupListener(this);
    }

    public void setVideoAdListener(InterfaceC8551t.t tVar) {
        this.f33430ot = tVar;
    }

    /* JADX INFO: renamed from: g */
    private void m34459g() {
        GifView gifView = new GifView(this.f33291vf);
        gifView.setScaleType(ImageView.ScaleType.FIT_XY);
        m34470vf(gifView, this.f33282a, this.f33432tn);
        addView(gifView, new ViewGroup.LayoutParams(-1, -1));
        setExpressBackupListener(this);
    }

    private void setExpressBackupListener(View view) {
        C7088k c7088k = this.f33282a;
        if (c7088k == null || c7088k.m28417uj() != 1) {
            return;
        }
        mo34353vf(view, true);
    }

    /* JADX INFO: renamed from: vf */
    private View m34463vf(Context context) {
        if (context == null) {
            return null;
        }
        Resources resources = context.getResources();
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setBackground(C8456i.m38665a());
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = C11112ab.m54256t(context, 79.0f);
        textView.setLayoutParams(layoutParams2);
        textView.setText("今日推荐");
        textView.setGravity(17);
        textView.setTextSize(2, 30.0f);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setTextColor(Color.parseColor("#895434"));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(context);
        this.f33431qa = textView2;
        textView2.setId(2114387471);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 218.0f, resources.getDisplayMetrics()), -2);
        layoutParams3.topMargin = C11112ab.m54256t(context, 31.0f);
        layoutParams3.gravity = 1;
        this.f33431qa.setLayoutParams(layoutParams3);
        this.f33431qa.setGravity(1);
        this.f33431qa.setTextSize(2, 15.0f);
        this.f33431qa.setTextColor(Color.parseColor("#895434"));
        this.f33431qa.setSingleLine(false);
        linearLayout.addView(this.f33431qa);
        GifView gifView = new GifView(context);
        this.f33429lg = gifView;
        gifView.setId(2114387470);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 219.0f, resources.getDisplayMetrics()));
        layoutParams4.topMargin = C11112ab.m54256t(context, 29.0f);
        layoutParams4.setMarginStart(C11112ab.m54256t(context, 15.0f));
        layoutParams4.setMarginEnd(C11112ab.m54256t(context, 15.0f));
        layoutParams4.gravity = 1;
        this.f33429lg.setLayoutParams(layoutParams4);
        this.f33429lg.setScaleType(ImageView.ScaleType.FIT_XY);
        linearLayout.addView(this.f33429lg);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f33427jq = frameLayout;
        frameLayout.setId(2114387469);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 185.0f, resources.getDisplayMetrics()));
        layoutParams5.setMarginStart(C11112ab.m54256t(context, 15.0f));
        layoutParams5.setMarginEnd(C11112ab.m54256t(context, 15.0f));
        this.f33427jq.setLayoutParams(layoutParams5);
        this.f33427jq.setVisibility(8);
        linearLayout.addView(this.f33427jq);
        Button button = new Button(context);
        this.f33425cz = button;
        button.setId(2114387468);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 145.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 43.0f, resources.getDisplayMetrics()));
        layoutParams6.topMargin = C11112ab.m54256t(context, 37.0f);
        layoutParams6.gravity = 1;
        this.f33425cz.setLayoutParams(layoutParams6);
        this.f33425cz.setText("立即下载");
        this.f33425cz.setTextColor(Color.parseColor("#ffffff"));
        this.f33425cz.setTypeface(Typeface.defaultFromStyle(1));
        this.f33425cz.setBackground(C8456i.m38666a(context));
        linearLayout.addView(this.f33425cz);
        return linearLayout;
    }

    /* JADX INFO: renamed from: fo */
    private void m34458fo() {
        View viewM34463vf = m34463vf(this.f33291vf);
        if (viewM34463vf == null) {
            return;
        }
        addView(viewM34463vf);
    }

    /* JADX INFO: renamed from: vf */
    private void m34465vf(GifView gifView) {
        C7109r c7109r = this.f33282a.m28346pv().get(0);
        if (c7109r != null) {
            C8661a.m40082vf(c7109r).mo35633to(gifView);
        }
        if (C10582vf.m51630dt(this.f33282a)) {
            UpieImageView upieImageView = new UpieImageView(gifView.getContext(), C10582vf.m51632g(this.f33282a), AbstractC7655vf.m33171vf(this.f33282a), C10582vf.m51631fo(this.f33282a));
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            C10582vf.m51639vf(gifView, upieImageView);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m34471vf(byte[] bArr, GifView gifView) {
        if (bArr == null || gifView == null) {
            return;
        }
        gifView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        gifView.m53632vf(bArr, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m34468vf(Drawable drawable, GifView gifView) {
        if (drawable == null || gifView == null) {
            return;
        }
        gifView.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: vf */
    public void m34470vf(GifView gifView, C7088k c7088k, C7726a c7726a) {
        Drawable drawableM54612vf;
        if (c7726a == null) {
            m34465vf(gifView);
            return;
        }
        if (c7726a.m33745i()) {
            m34471vf(c7726a.m33746t(), gifView);
            return;
        }
        if (c7088k.m28346pv() == null || c7088k.m28346pv().get(0) == null) {
            return;
        }
        if (c7726a.m33747vf() != null) {
            drawableM54612vf = new BitmapDrawable(c7726a.m33747vf());
        } else {
            drawableM54612vf = C11138qa.m54612vf(c7726a.m33746t(), c7088k.m28346pv().get(0).m28752a());
        }
        m34468vf(drawableM54612vf, gifView);
        if (C10582vf.m51630dt(this.f33282a)) {
            UpieImageView upieImageView = new UpieImageView(gifView.getContext(), C10582vf.m51632g(this.f33282a), AbstractC7655vf.m33171vf(this.f33282a), C10582vf.m51631fo(this.f33282a));
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            C10582vf.m51639vf(gifView, upieImageView);
        }
    }

    @Override // com.byazt.p370fm.BackupView
    /* JADX INFO: renamed from: vf */
    public void mo34353vf(View view, boolean z) {
        C7088k c7088k = this.f33282a;
        if (c7088k == null || c7088k.m28373rp() == null || this.f33282a.m28373rp().m27719vf() != 1) {
            return;
        }
        super.mo34353vf(view, z);
    }

    public InterfaceC8551t getVideoController() {
        NativeVideoTsView nativeVideoTsView = this.f33424c;
        if (nativeVideoTsView == null) {
            return null;
        }
        return nativeVideoTsView.getNativeVideoController();
    }

    @Override // com.byazt.p465jp.InterfaceC8551t.t
    public void onVideoComplete() {
        InterfaceC8551t.t tVar = this.f33430ot;
        if (tVar != null) {
            tVar.onVideoComplete();
        }
    }
}
