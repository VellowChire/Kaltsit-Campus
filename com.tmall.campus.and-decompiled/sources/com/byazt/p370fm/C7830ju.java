package com.byazt.p370fm;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.ivl.C8460w;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p334dt.C7555a;
import com.byazt.p419hr.C8154vf;
import com.byazt.p440im.RoundImageView;
import com.byazt.p440im.TTRatingBar;
import com.byazt.p505ln.C8819lg;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p749wp.NativeDrawVideoTsView;
import com.byazt.p749wp.NativeVideoTsView;
import com.byazt.p806zc.C11054vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.sto.C10008a;
import com.byazt.sto.C10012vf;
import com.byazt.wuj.C10554vf;
import com.byazt.wwl.C10582vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: renamed from: com.byazt.fm.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 3})
public class C7830ju extends BackupView {

    /* JADX INFO: renamed from: ju */
    public static C7829jq[] f33491ju = {new C7829jq(2, 3.0241935f, 375, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA), new C7829jq(3, 1.25f, 375, 300), new C7829jq(4, 1.4044944f, 375, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME), new C7829jq(16, 1.25f, 375, 300), new C7829jq(5, 1.25f, 375, 300), new C7829jq(15, 1.25f, 375, 300)};

    /* JADX INFO: renamed from: c */
    public ImageView f33492c;

    /* JADX INFO: renamed from: cz */
    public InterfaceC8941t f33493cz;

    /* JADX INFO: renamed from: h */
    public int f33494h;

    /* JADX INFO: renamed from: jq */
    public TextView f33495jq;

    /* JADX INFO: renamed from: lg */
    public View f33496lg;

    /* JADX INFO: renamed from: qa */
    public NativeExpressView f33497qa;

    /* JADX INFO: renamed from: tn */
    public TextView f33498tn;

    public C7830ju(Context context) {
        super(context);
        this.f33291vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m34550vf(C7088k c7088k, NativeExpressView nativeExpressView, InterfaceC8941t interfaceC8941t) {
        setBackgroundColor(-1);
        this.f33282a = c7088k;
        this.f33497qa = nativeExpressView;
        this.f33493cz = interfaceC8941t;
        int iM54514l = C11136po.m54514l(c7088k);
        this.f33494h = iM54514l;
        m34346a(iM54514l);
        int iM54586z = C11136po.m54586z(this.f33282a);
        m34541t(iM54586z);
        m34537i(C9420y.m44864qa().m44905if());
        int i = iM54586z != 9 ? -2 : -1;
        this.f33497qa.addView(this, new ViewGroup.LayoutParams(i, i));
    }

    /* JADX INFO: renamed from: t */
    private void m34541t(int i) {
        C7829jq c7829jqM34532dt = m34532dt(this.f33282a.m28539zc());
        this.f33292w = C11112ab.m54256t(this.f33291vf, this.f33497qa.getExpectExpressWidth());
        this.f33289mj = C11112ab.m54256t(this.f33291vf, this.f33497qa.getExpectExpressHeight());
        if (this.f33292w <= 0) {
            this.f33292w = C11112ab.m54234dt(this.f33291vf);
        }
        if (this.f33289mj <= 0) {
            this.f33289mj = Float.valueOf(this.f33292w / c7829jqM34532dt.f33489t).intValue();
        }
        int i2 = this.f33292w;
        if (i2 > 0 && i2 > C11112ab.m54234dt(this.f33291vf)) {
            this.f33292w = C11112ab.m54234dt(this.f33291vf);
            this.f33289mj = Float.valueOf(this.f33289mj * (C11112ab.m54234dt(this.f33291vf) / this.f33292w)).intValue();
        }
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
        if (i == 9) {
            this.f33286i = "draw_ad";
            if (C10554vf.m51549vf(this.f33282a)) {
                m34547z();
                return;
            } else {
                m34546y();
                return;
            }
        }
        this.f33286i = C7555a.AD_TAG_FEED;
        int iM28539zc = this.f33282a.m28539zc();
        if (iM28539zc == 2) {
            m34533dt();
            return;
        }
        if (iM28539zc == 3) {
            m34545w();
            return;
        }
        if (iM28539zc == 4) {
            m34536i();
            return;
        }
        if (iM28539zc == 5) {
            m34535g();
            return;
        }
        if (iM28539zc == 15) {
            m34540mj();
            return;
        }
        if (iM28539zc == 16) {
            m34534fo();
            return;
        }
        if (iM28539zc == 131) {
            m34534fo();
        } else if (iM28539zc == 166) {
            m34539l();
        } else {
            m34534fo();
        }
    }

    /* JADX INFO: renamed from: dt */
    private C7829jq m34532dt(int i) {
        C7829jq[] c7829jqArr = f33491ju;
        C7829jq c7829jq = c7829jqArr[0];
        try {
            for (C7829jq c7829jq2 : c7829jqArr) {
                if (c7829jq2.f33490vf == i) {
                    return c7829jq2;
                }
            }
            return c7829jq;
        } catch (Throwable unused) {
            return c7829jq;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34544vf(ImageView imageView) {
        C8661a.m40082vf(this.f33282a.m28346pv().get(0)).mo35633to(imageView);
        if (C10582vf.m51630dt(this.f33282a)) {
            UpieImageView upieImageView = new UpieImageView(imageView.getContext(), C10582vf.m51632g(this.f33282a), AbstractC7655vf.m33171vf(this.f33282a), C10582vf.m51631fo(this.f33282a));
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            C10582vf.m51639vf(imageView, upieImageView);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m34533dt() {
        View viewM38711m = C8460w.m38711m(this.f33291vf);
        this.f33496lg = viewM38711m;
        addView(viewM38711m);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387936);
        this.f33492c = (ImageView) this.f33496lg.findViewById(2114387854);
        this.f33498tn = (TextView) this.f33496lg.findViewById(2114387920);
        this.f33495jq = (TextView) this.f33496lg.findViewById(2114387940);
        m34542vf((LinearLayout) this.f33496lg.findViewById(2114387660), (TextView) this.f33496lg.findViewById(2114387658), this.f33282a);
        m34544vf(imageView);
        this.f33498tn.setText(getDescription());
        this.f33495jq.setText(getTitle());
        this.f33492c.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fm.ju.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7830ju.this.m34350vf();
            }
        });
        mo34353vf(this, true);
    }

    /* JADX INFO: renamed from: vf */
    private void m34542vf(View view, TextView textView, C7088k c7088k) {
        if (view == null || textView == null) {
            return;
        }
        if (c7088k == null) {
            view.setVisibility(0);
            return;
        }
        if (TextUtils.isEmpty(c7088k.m28404te())) {
            view.setVisibility(0);
            textView.setVisibility(8);
            C11112ab.m54276vf(view, c7088k);
        } else {
            view.setVisibility(8);
            textView.setVisibility(0);
            C11112ab.m54280vf(textView, c7088k);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m34536i() {
        View viewM38706jr = C8460w.m38706jr(this.f33291vf);
        this.f33496lg = viewM38706jr;
        addView(viewM38706jr);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387695);
        ImageView imageView2 = (ImageView) this.f33496lg.findViewById(2114387692);
        ImageView imageView3 = (ImageView) this.f33496lg.findViewById(2114387690);
        ImageView imageView4 = (ImageView) this.f33496lg.findViewById(2114387931);
        this.f33492c = (ImageView) this.f33496lg.findViewById(2114387854);
        this.f33498tn = (TextView) this.f33496lg.findViewById(2114387920);
        this.f33495jq = (TextView) this.f33496lg.findViewById(2114387940);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387633);
        C11112ab.m54280vf((TextView) this.f33496lg.findViewById(2114387658), this.f33282a);
        C8661a.m40082vf(this.f33282a.m28346pv().get(0)).mo35633to(imageView);
        C8661a.m40082vf(this.f33282a.m28346pv().get(1)).mo35633to(imageView2);
        C8661a.m40082vf(this.f33282a.m28346pv().get(2)).mo35633to(imageView3);
        C8661a.m40082vf(this.f33282a.m28385su()).mo35633to(imageView4);
        this.f33492c.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fm.ju.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7830ju.this.m34350vf();
            }
        });
        this.f33498tn.setText(getDescription());
        this.f33495jq.setText(getTitle());
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView.setText(this.f33282a.m28526yr());
        }
        mo34353vf(this, false);
        mo34353vf(textView, true);
    }

    /* JADX INFO: renamed from: w */
    private void m34545w() {
        View viewM38696em = C8460w.m38696em(this.f33291vf);
        this.f33496lg = viewM38696em;
        addView(viewM38696em);
        this.f33496lg.findViewById(2114387734).setVisibility(8);
        this.f33496lg.findViewById(2114387955).setVisibility(0);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387936);
        this.f33492c = (ImageView) this.f33496lg.findViewById(2114387854);
        this.f33498tn = (TextView) this.f33496lg.findViewById(2114387920);
        this.f33495jq = (TextView) this.f33496lg.findViewById(2114387940);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387633);
        C11112ab.m54280vf((TextView) this.f33496lg.findViewById(2114387658), this.f33282a);
        imageView.setAdjustViewBounds(true);
        imageView.setMaxHeight(this.f33289mj);
        m34544vf(imageView);
        this.f33492c.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fm.ju.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7830ju.this.m34350vf();
            }
        });
        this.f33498tn.setText(getDescription());
        this.f33495jq.setText(getTitle());
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView.setText(this.f33282a.m28526yr());
        }
        mo34353vf(this, false);
        mo34353vf(textView, true);
    }

    /* JADX INFO: renamed from: mj */
    private void m34540mj() {
        View viewM38716o = C8460w.m38716o(this.f33291vf);
        this.f33496lg = viewM38716o;
        addView(viewM38716o);
        this.f33496lg.findViewById(2114387734).setVisibility(0);
        this.f33496lg.findViewById(2114387955).setVisibility(8);
        FrameLayout frameLayout = (FrameLayout) this.f33496lg.findViewById(2114387965);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387913);
        this.f33492c = (ImageView) this.f33496lg.findViewById(2114387854);
        this.f33498tn = (TextView) this.f33496lg.findViewById(2114387920);
        this.f33495jq = (TextView) this.f33496lg.findViewById(2114387940);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387855);
        TextView textView2 = (TextView) this.f33496lg.findViewById(2114387856);
        TextView textView3 = (TextView) this.f33496lg.findViewById(2114387633);
        TextView textView4 = (TextView) this.f33496lg.findViewById(2114387908);
        TTRatingBar tTRatingBar = (TTRatingBar) this.f33496lg.findViewById(2114387874);
        C11112ab.m54280vf((TextView) this.f33496lg.findViewById(2114387617), this.f33282a);
        C8661a.m40082vf(this.f33282a.m28385su()).mo35633to(imageView);
        this.f33492c.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fm.ju.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7830ju.this.m34350vf();
            }
        });
        int iM28039i = this.f33282a.mo28284lg() != null ? this.f33282a.mo28284lg().m28039i() : 4;
        textView4.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iM28039i)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(iM28039i);
        tTRatingBar.setStarImageWidth(C11112ab.m54256t(this.f33291vf, 15.0f));
        tTRatingBar.setStarImageHeight(C11112ab.m54256t(this.f33291vf, 14.0f));
        tTRatingBar.setStarImagePadding(C11112ab.m54256t(this.f33291vf, 4.0f));
        tTRatingBar.m38338vf();
        textView.setText(getNameOrSource());
        textView2.setText(getTitle());
        this.f33498tn.setText(getDescription());
        this.f33495jq.setText(getTitle());
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView3.setText(this.f33282a.m28526yr());
        }
        View viewM34348vf = m34348vf(this.f33497qa);
        if (viewM34348vf != null) {
            int i = (this.f33292w * SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE) / 375;
            frameLayout.removeAllViews();
            frameLayout.addView(viewM34348vf, new ViewGroup.LayoutParams(i, (i * 16) / 9));
        }
        mo34353vf(this, false);
        mo34353vf(textView3, true);
    }

    /* JADX INFO: renamed from: y */
    private void m34546y() {
        View viewM38725sh = C8460w.m38725sh(this.f33291vf);
        this.f33496lg = viewM38725sh;
        addView(viewM38725sh);
        FrameLayout frameLayout = (FrameLayout) this.f33496lg.findViewById(2114387734);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387936);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387920);
        TextView textView2 = (TextView) this.f33496lg.findViewById(2114387940);
        TextView textView3 = (TextView) this.f33496lg.findViewById(2114387633);
        TextView textView4 = (TextView) this.f33496lg.findViewById(2114387658);
        textView.setText(getDescription());
        textView2.setText(getTitle());
        C11112ab.m54280vf(textView4, this.f33282a);
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView3.setText(this.f33282a.m28526yr());
        }
        if (!C7088k.m28108t(this.f33282a)) {
            m34544vf(imageView);
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        } else {
            imageView.setVisibility(8);
        }
        View viewM34348vf = m34348vf(this.f33497qa);
        NativeExpressView nativeExpressView = this.f33497qa;
        if ((nativeExpressView instanceof NativeExpressVideoView) && (viewM34348vf instanceof NativeVideoTsView)) {
            NativeExpressVideoView nativeExpressVideoView = (NativeExpressVideoView) nativeExpressView;
            NativeVideoTsView nativeVideoTsView = (NativeVideoTsView) viewM34348vf;
            nativeVideoTsView.setVideoAdLoadListener(nativeExpressVideoView);
            nativeVideoTsView.setVideoAdInteractionListener(nativeExpressVideoView);
        }
        if (viewM34348vf != null) {
            frameLayout.removeAllViews();
            frameLayout.addView(viewM34348vf, new ViewGroup.LayoutParams(-1, -1));
        } else {
            this.f33496lg.setBackgroundColor(-16777216);
        }
        mo34353vf(textView2, false);
        mo34353vf(textView, false);
        mo34353vf(textView3, true);
    }

    /* JADX INFO: renamed from: g */
    private void m34535g() {
        View viewM38696em = C8460w.m38696em(this.f33291vf);
        this.f33496lg = viewM38696em;
        addView(viewM38696em);
        FrameLayout frameLayout = (FrameLayout) this.f33496lg.findViewById(2114387734);
        frameLayout.setVisibility(0);
        this.f33496lg.findViewById(2114387955).setVisibility(8);
        this.f33492c = (ImageView) this.f33496lg.findViewById(2114387854);
        this.f33498tn = (TextView) this.f33496lg.findViewById(2114387920);
        this.f33495jq = (TextView) this.f33496lg.findViewById(2114387940);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387633);
        C11112ab.m54280vf((TextView) this.f33496lg.findViewById(2114387658), this.f33282a);
        this.f33492c.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fm.ju.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7830ju.this.m34350vf();
            }
        });
        this.f33498tn.setText(getDescription());
        this.f33495jq.setText(getTitle());
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView.setText(this.f33282a.m28526yr());
        }
        View viewM34348vf = m34348vf(this.f33497qa);
        if (viewM34348vf != null) {
            frameLayout.removeAllViews();
            int i = this.f33292w;
            frameLayout.addView(viewM34348vf, new ViewGroup.LayoutParams(i, (i * 9) / 16));
        }
        mo34353vf(this, false);
        mo34353vf(textView, true);
    }

    /* JADX INFO: renamed from: fo */
    private void m34534fo() {
        View viewM38716o = C8460w.m38716o(this.f33291vf);
        this.f33496lg = viewM38716o;
        addView(viewM38716o);
        this.f33496lg.findViewById(2114387734).setVisibility(8);
        this.f33496lg.findViewById(2114387955).setVisibility(0);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387936);
        this.f33492c = (ImageView) this.f33496lg.findViewById(2114387854);
        this.f33498tn = (TextView) this.f33496lg.findViewById(2114387920);
        this.f33495jq = (TextView) this.f33496lg.findViewById(2114387940);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387633);
        C11112ab.m54280vf((TextView) this.f33496lg.findViewById(2114387658), this.f33282a);
        m34544vf(imageView);
        this.f33492c.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fm.ju.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C7830ju.this.m34350vf();
            }
        });
        this.f33498tn.setText(getDescription());
        this.f33495jq.setText(getTitle());
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView.setText(this.f33282a.m28526yr());
        }
        mo34353vf(this, false);
        mo34353vf(textView, true);
    }

    /* JADX INFO: renamed from: z */
    private void m34547z() {
        String strValueOf;
        String strValueOf2;
        if (this.f33282a == null) {
            return;
        }
        View viewM38739yq = C8460w.m38739yq(this.f33291vf);
        this.f33496lg = viewM38739yq;
        addView(viewM38739yq);
        FrameLayout frameLayout = (FrameLayout) this.f33496lg.findViewById(2114387765);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387899);
        View view = (RelativeLayout) this.f33496lg.findViewById(2114387650);
        RoundImageView roundImageView = (RoundImageView) this.f33496lg.findViewById(2114387818);
        RelativeLayout relativeLayout = (RelativeLayout) this.f33496lg.findViewById(2114387777);
        TextView textView2 = (TextView) this.f33496lg.findViewById(2114387768);
        TextView textView3 = (TextView) this.f33496lg.findViewById(2114387619);
        TextView textView4 = (TextView) this.f33496lg.findViewById(2114387895);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387881);
        if (C10554vf.m51549vf(this.f33282a)) {
            String strM28590g = C7096mp.m28590g(this.f33282a);
            if (!TextUtils.isEmpty(strM28590g) && roundImageView != null) {
                C11112ab.m54270vf((View) relativeLayout, 0);
                C8661a.m40084vf(strM28590g).mo35633to(roundImageView);
            } else {
                C11112ab.m54270vf((View) relativeLayout, 8);
            }
            if (textView != null) {
                textView.setText(C7096mp.m28596t(this.f33282a));
            }
            if (textView2 != null) {
                int iM28588dt = C7096mp.m28588dt(this.f33282a);
                if (iM28588dt < 0) {
                    textView2.setVisibility(4);
                    C11112ab.m54270vf((View) imageView, 4);
                } else {
                    if (iM28588dt > 10000) {
                        strValueOf2 = (iM28588dt / 10000.0f) + "w";
                    } else {
                        strValueOf2 = String.valueOf(iM28588dt);
                    }
                    textView2.setText(String.format("粉丝 %1$s", strValueOf2));
                }
            }
            if (textView3 != null) {
                int iM28592i = C7096mp.m28592i(this.f33282a);
                if (iM28592i < 0) {
                    C11112ab.m54270vf((View) imageView, 4);
                    textView3.setVisibility(4);
                } else {
                    if (iM28592i > 10000) {
                        strValueOf = (iM28592i / 10000.0f) + "w";
                    } else {
                        strValueOf = String.valueOf(iM28592i);
                    }
                    textView3.setText(String.format("观看 %1$s", strValueOf));
                }
            }
            if (textView4 != null) {
                textView4.setText(C7096mp.m28598w(this.f33282a));
            }
            View viewM34348vf = m34348vf(this.f33497qa);
            if (viewM34348vf != null) {
                frameLayout.removeAllViews();
                frameLayout.addView(viewM34348vf, new ViewGroup.LayoutParams(-1, -1));
            }
            C10012vf c10012vfM34538ju = m34538ju();
            m34543vf(roundImageView, c10012vfM34538ju, "click_live_avata");
            m34543vf(textView, c10012vfM34538ju, "click_live_author_nickname");
            m34543vf(textView2, c10012vfM34538ju, "click_live_author_follower_count");
            m34543vf(textView3, c10012vfM34538ju, "click_live_author_following_count");
            m34543vf(textView4, c10012vfM34538ju, "click_live_author_description");
            m34543vf(frameLayout, c10012vfM34538ju, "click_live_feed");
            m34543vf(view, c10012vfM34538ju, "click_live_button");
        }
    }

    /* JADX INFO: renamed from: l */
    private void m34539l() {
        String strValueOf;
        String strValueOf2;
        if (this.f33282a == null) {
            return;
        }
        View viewM38704if = C8460w.m38704if(this.f33291vf);
        this.f33496lg = viewM38704if;
        addView(viewM38704if);
        FrameLayout frameLayout = (FrameLayout) this.f33496lg.findViewById(2114387621);
        TextView textView = (TextView) this.f33496lg.findViewById(2114387827);
        TextView textView2 = (TextView) this.f33496lg.findViewById(2114387937);
        View view = (TextView) this.f33496lg.findViewById(2114387861);
        RoundImageView roundImageView = (RoundImageView) this.f33496lg.findViewById(2114387902);
        RelativeLayout relativeLayout = (RelativeLayout) this.f33496lg.findViewById(2114387851);
        TextView textView3 = (TextView) this.f33496lg.findViewById(2114387622);
        TextView textView4 = (TextView) this.f33496lg.findViewById(2114387672);
        TextView textView5 = (TextView) this.f33496lg.findViewById(2114387703);
        ImageView imageView = (ImageView) this.f33496lg.findViewById(2114387881);
        if (C10554vf.m51549vf(this.f33282a)) {
            String strM28590g = C7096mp.m28590g(this.f33282a);
            if (!TextUtils.isEmpty(strM28590g) && roundImageView != null) {
                C11112ab.m54270vf((View) relativeLayout, 0);
                C8661a.m40084vf(strM28590g).mo35633to(roundImageView);
            } else {
                C11112ab.m54270vf((View) relativeLayout, 8);
            }
            if (textView2 != null) {
                textView2.setText(C7096mp.m28596t(this.f33282a));
            }
            if (textView3 != null) {
                int iM28588dt = C7096mp.m28588dt(this.f33282a);
                if (iM28588dt < 0) {
                    textView3.setVisibility(4);
                    C11112ab.m54270vf((View) imageView, 4);
                } else {
                    if (iM28588dt > 10000) {
                        strValueOf2 = (iM28588dt / 10000.0f) + "w";
                    } else {
                        strValueOf2 = String.valueOf(iM28588dt);
                    }
                    textView3.setText(String.format("粉丝 %1$s", strValueOf2));
                }
            }
            if (textView4 != null) {
                int iM28592i = C7096mp.m28592i(this.f33282a);
                if (iM28592i < 0) {
                    textView4.setVisibility(4);
                    C11112ab.m54270vf((View) imageView, 4);
                } else {
                    if (iM28592i > 10000) {
                        strValueOf = (iM28592i / 10000.0f) + "w";
                    } else {
                        strValueOf = String.valueOf(iM28592i);
                    }
                    textView4.setText(String.format("观看 %1$s", strValueOf));
                }
            }
            if (textView != null) {
                textView.setText(C7096mp.m28598w(this.f33282a));
            }
            View viewM34348vf = m34348vf(this.f33497qa);
            if (viewM34348vf != null) {
                frameLayout.removeAllViews();
                frameLayout.addView(viewM34348vf, new ViewGroup.LayoutParams(-1, -1));
            }
            C10012vf c10012vfM34538ju = m34538ju();
            m34543vf(roundImageView, c10012vfM34538ju, "click_live_avata");
            m34543vf(textView2, c10012vfM34538ju, "click_live_author_nickname");
            m34543vf(textView3, c10012vfM34538ju, "click_live_author_follower_count");
            m34543vf(textView4, c10012vfM34538ju, "click_live_author_following_count");
            m34543vf(textView, c10012vfM34538ju, "click_live_author_description");
            m34543vf(frameLayout, c10012vfM34538ju, "click_live_feed");
            m34543vf(view, c10012vfM34538ju, "click_live_button");
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.fm.ju.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C7830ju.this.m34350vf();
                }
            });
        }
    }

    /* JADX INFO: renamed from: ju */
    private C10012vf m34538ju() {
        Context context = this.f33291vf;
        C7088k c7088k = this.f33282a;
        String str = this.f33286i;
        final C10012vf c10012vf = new C10012vf(context, c7088k, str, C11136po.m54487dt(str)) { // from class: com.byazt.fm.ju.8
            @Override // com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
            /* JADX INFO: renamed from: vf */
            public void mo30494vf(View view, C7076fo c7076fo) {
                if (view == null) {
                    super.mo30494vf(view, c7076fo);
                    return;
                }
                HashMap map = new HashMap();
                map.put("click_live_element", view.getTag());
                ((C8154vf) m48344vf(C8154vf.class)).m36853vf(map);
                super.mo30494vf(view, c7076fo);
            }
        };
        InterfaceC7838t interfaceC7838t = new InterfaceC7838t() { // from class: com.byazt.fm.ju.9
            @Override // com.byazt.p370fm.InterfaceC7838t
            /* JADX INFO: renamed from: vf */
            public void mo34354vf(View view, int i, C7072e c7072e) {
                try {
                    c7072e.m27781vf().put("click_extra_map", (Object) ((C8154vf) c10012vf.m48344vf(C8154vf.class)).m36847i());
                } catch (JSONException unused) {
                }
                C7830ju.this.mo34352vf(view, i, c7072e);
            }
        };
        C11054vf c11054vf = (C11054vf) c10012vf.m48344vf(C11054vf.class);
        if (c11054vf != null) {
            c11054vf.m53970vf(interfaceC7838t);
            c11054vf.m53969vf(2);
        }
        return c10012vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m34543vf(View view, C10008a c10008a, String str) {
        if (view == null || c10008a == null || TextUtils.isEmpty(str)) {
            return;
        }
        view.setTag(str);
        view.setOnClickListener(c10008a);
    }

    @Override // com.byazt.p370fm.BackupView
    /* JADX INFO: renamed from: vf */
    public void mo34352vf(View view, int i, C7072e c7072e) {
        NativeExpressView nativeExpressView = this.f33497qa;
        if (nativeExpressView != null) {
            if (i == 1 && nativeExpressView.getClickListener() != null) {
                this.f33497qa.getClickListener().m48337a(this.f33492c);
            }
            if (i == 2 && this.f33497qa.getClickCreativeListener() != null) {
                this.f33497qa.getClickCreativeListener().m48337a(this.f33492c);
            }
            this.f33497qa.mo30416vf(view, i, c7072e, -1);
        }
    }

    @Override // com.byazt.p370fm.BackupView
    /* JADX INFO: renamed from: vf */
    public NativeVideoTsView mo34349vf(Context context, C7088k c7088k, String str, boolean z, boolean z2) {
        if ("draw_ad".equals(str)) {
            return new NativeDrawVideoTsView(context, c7088k, str, z, z2);
        }
        return new NativeVideoTsView(context, c7088k, str, z, z2);
    }

    /* JADX INFO: renamed from: i */
    private void m34537i(int i) {
        if (i == 1) {
            m34549t();
            this.f33496lg.setBackgroundColor(0);
            if (this.f33492c != null) {
                C8819lg.m41042vf(getContext(), "tt_dislike_icon_night", this.f33492c, 320);
                return;
            }
            return;
        }
        m34548a();
        this.f33496lg.setBackgroundColor(-1);
        if (this.f33492c != null) {
            C8819lg.m41042vf(getContext(), "tt_dislike_icon2", this.f33492c, 320);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34548a() {
        if (this.f33495jq == null || this.f33498tn == null) {
            return;
        }
        int iM28539zc = this.f33282a.m28539zc();
        if (iM28539zc == 2) {
            this.f33495jq.setTextColor(Color.parseColor("#FFBCBCBC"));
            this.f33498tn.setTextColor(Color.parseColor("#FF999999"));
            return;
        }
        if (iM28539zc != 3) {
            if (iM28539zc == 4) {
                this.f33495jq.setTextColor(Color.parseColor("#FF3E3E3E"));
                this.f33498tn.setTextColor(Color.parseColor("#FF3E3E3E"));
                return;
            } else if (iM28539zc != 5 && iM28539zc != 15 && iM28539zc != 16) {
                return;
            }
        }
        this.f33495jq.setTextColor(Color.parseColor("#FF222222"));
        this.f33498tn.setTextColor(Color.parseColor("#FF505050"));
    }

    /* JADX INFO: renamed from: t */
    public void m34549t() {
        TextView textView = this.f33495jq;
        if (textView == null || this.f33498tn == null) {
            return;
        }
        textView.setTextColor(-1);
        this.f33498tn.setTextColor(-1);
    }

    @Override // com.byazt.p370fm.BackupView, com.byazt.p702um.InterfaceC10234vf
    /* JADX INFO: renamed from: b_ */
    public void mo34347b_(int i) {
        super.mo34347b_(i);
        m34537i(i);
    }
}
