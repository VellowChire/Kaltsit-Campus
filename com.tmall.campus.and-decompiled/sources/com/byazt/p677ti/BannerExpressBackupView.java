package com.byazt.p677ti;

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
import com.byazt.enb.AbstractC7655vf;
import com.byazt.ivl.C8460w;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p334dt.C7555a;
import com.byazt.p370fm.BackupView;
import com.byazt.p370fm.C7829jq;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p440im.TTRatingBar;
import com.byazt.p505ln.C8819lg;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import com.byazt.wwl.C10582vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 468, 469})
public class BannerExpressBackupView extends BackupView {

    /* JADX INFO: renamed from: ju */
    public static C7829jq[] f45606ju = {new C7829jq(1, 6.4f, 640, 100), new C7829jq(3, 1.2f, 600, 500)};

    /* JADX INFO: renamed from: c */
    public TextView f45607c;

    /* JADX INFO: renamed from: cz */
    public int f45608cz;

    /* JADX INFO: renamed from: h */
    public View f45609h;

    /* JADX INFO: renamed from: jq */
    public C7829jq f45610jq;

    /* JADX INFO: renamed from: lg */
    public NativeExpressView f45611lg;

    /* JADX INFO: renamed from: ot */
    public ImageView f45612ot;

    /* JADX INFO: renamed from: qa */
    public InterfaceC8941t f45613qa;

    /* JADX INFO: renamed from: tn */
    public TextView f45614tn;

    public BannerExpressBackupView(Context context) {
        super(context);
        this.f45608cz = 1;
        this.f33291vf = context;
    }

    @Override // com.byazt.p370fm.BackupView
    /* JADX INFO: renamed from: vf */
    public void mo34352vf(View view, int i, C7072e c7072e) {
        if (this.f45611lg != null) {
            if (i == 1 || i == 2) {
                View viewFindViewById = this.f45609h.findViewById(2114387854);
                if (i == 1) {
                    this.f45611lg.getClickListener().m48337a(viewFindViewById);
                } else {
                    this.f45611lg.getClickCreativeListener().m48337a(viewFindViewById);
                }
            }
            this.f45611lg.mo30416vf(view, i, c7072e, -1);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49256vf(C7088k c7088k, NativeExpressView nativeExpressView, InterfaceC8941t interfaceC8941t) {
        setBackgroundColor(-1);
        this.f33282a = c7088k;
        this.f45611lg = nativeExpressView;
        this.f45613qa = interfaceC8941t;
        this.f33286i = C7555a.AD_TAG_BANNER;
        nativeExpressView.addView(this, new ViewGroup.LayoutParams(-2, -2));
        int iM54514l = C11136po.m54514l(this.f33282a);
        this.f33293y = iM54514l;
        m34346a(iM54514l);
        m49248a();
        m49252t(C9420y.m44864qa().m44905if());
    }

    /* JADX INFO: renamed from: a */
    private void m49248a() {
        this.f45610jq = m49253vf(this.f45611lg.getExpectExpressWidth(), this.f45611lg.getExpectExpressHeight());
        if (this.f45611lg.getExpectExpressWidth() > 0 && this.f45611lg.getExpectExpressHeight() > 0) {
            this.f33292w = C11112ab.m54256t(this.f33291vf, this.f45611lg.getExpectExpressWidth());
            this.f33289mj = C11112ab.m54256t(this.f33291vf, this.f45611lg.getExpectExpressHeight());
        } else {
            int iM54234dt = C11112ab.m54234dt(this.f33291vf);
            this.f33292w = iM54234dt;
            this.f33289mj = Float.valueOf(iM54234dt / this.f45610jq.f33489t).intValue();
        }
        int i = this.f33292w;
        if (i > 0 && i > C11112ab.m54234dt(this.f33291vf)) {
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
        C7829jq c7829jq = this.f45610jq;
        int i2 = c7829jq.f33490vf;
        if (i2 != 1 && i2 == 3) {
            m49255vf(c7829jq);
        } else {
            m49251t();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49254vf(ImageView imageView) {
        C8661a.m40082vf(this.f33282a.m28346pv().get(0)).mo35633to(imageView);
        if (C10582vf.m51630dt(this.f33282a)) {
            UpieImageView upieImageView = new UpieImageView(imageView.getContext(), C10582vf.m51632g(this.f33282a), AbstractC7655vf.m33171vf(this.f33282a), C10582vf.m51631fo(this.f33282a));
            upieImageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            C10582vf.m51639vf(imageView, upieImageView);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49255vf(C7829jq c7829jq) {
        View viewM34348vf;
        float fM54256t = (this.f33289mj * 1.0f) / C11112ab.m54256t(this.f33291vf, 250.0f);
        View viewM38688bp = C8460w.m38688bp(this.f33291vf);
        this.f45609h = viewM38688bp;
        addView(viewM38688bp);
        FrameLayout frameLayout = (FrameLayout) this.f45609h.findViewById(2114387772);
        this.f45612ot = (ImageView) this.f45609h.findViewById(2114387854);
        ImageView imageView = (ImageView) this.f45609h.findViewById(2114387936);
        ImageView imageView2 = (ImageView) this.f45609h.findViewById(2114387931);
        this.f45614tn = (TextView) this.f45609h.findViewById(2114387940);
        this.f45607c = (TextView) this.f45609h.findViewById(2114387920);
        TextView textView = (TextView) this.f45609h.findViewById(2114387927);
        TextView textView2 = (TextView) this.f45609h.findViewById(2114387633);
        C11112ab.m54280vf((TextView) this.f45609h.findViewById(2114387658), this.f33282a);
        LinearLayout linearLayout = (LinearLayout) this.f45609h.findViewById(2114387871);
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (C11112ab.m54256t(this.f33291vf, 45.0f) * fM54256t);
            layoutParams.height = (int) (C11112ab.m54256t(this.f33291vf, 45.0f) * fM54256t);
        }
        this.f45614tn.setTextSize(2, C11112ab.m54226a(this.f33291vf, r8.getTextSize()) * fM54256t);
        this.f45607c.setTextSize(2, C11112ab.m54226a(this.f33291vf, r8.getTextSize()) * fM54256t);
        textView.setTextSize(2, C11112ab.m54226a(this.f33291vf, textView.getTextSize()) * fM54256t);
        textView2.setTextSize(2, C11112ab.m54226a(this.f33291vf, textView2.getTextSize()) * fM54256t);
        try {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            float f = fM54256t - 1.0f;
            if (f > 0.0f) {
                layoutParams2.topMargin = C11112ab.m54256t(this.f33291vf, f * 8.0f);
            }
            ((RelativeLayout.LayoutParams) textView2.getLayoutParams()).setMargins(0, (int) (C11112ab.m54256t(this.f33291vf, 16.0f) * fM54256t), 0, 0);
        } catch (Throwable unused) {
        }
        this.f45612ot.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ti.BannerExpressBackupView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerExpressBackupView.this.m34350vf();
            }
        });
        int iM54256t = C11112ab.m54256t(this.f33291vf, 15.0f);
        C11112ab.m54271vf(this.f45612ot, iM54256t, iM54256t, iM54256t, iM54256t);
        if (C7104ox.m28719lg(this.f33282a) != null && (viewM34348vf = m34348vf(this.f45611lg)) != null) {
            int i = (this.f33292w * 406) / 600;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i, (i * 9) / 16);
            int i2 = c7829jq.f33486a;
            if (i2 == 1) {
                int i3 = (this.f33292w * 406) / 600;
                layoutParams3 = new FrameLayout.LayoutParams(i3, (i3 * 9) / 16);
            } else if (i2 == 2) {
                layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            } else if (i2 == 3) {
                int i4 = (this.f33289mj * 188) / MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME;
                layoutParams3 = new FrameLayout.LayoutParams((i4 * 16) / 9, i4);
            } else if (i2 == 4) {
                int i5 = (this.f33292w * 480) / 690;
                layoutParams3 = new FrameLayout.LayoutParams(i5, (i5 * 9) / 16);
            }
            layoutParams3.gravity = 17;
            frameLayout.addView(viewM34348vf, 0, layoutParams3);
            C11112ab.m54270vf((View) imageView, 8);
        } else {
            m49254vf(imageView);
            C11112ab.m54270vf((View) imageView, 0);
        }
        C8661a.m40082vf(this.f33282a.m28385su()).mo35633to(imageView2);
        textView.setText(getNameOrSource());
        this.f45614tn.setText(String.format(Locale.getDefault(), "%s提供的广告", getNameOrSource()));
        this.f45607c.setText(getDescription());
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView2.setText(this.f33282a.m28526yr());
        }
        mo34353vf((View) this, true);
        mo34353vf((View) textView2, true);
        m34351vf(frameLayout);
    }

    /* JADX INFO: renamed from: t */
    private void m49251t() {
        float fM54256t = (this.f33289mj * 1.0f) / C11112ab.m54256t(this.f33291vf, 50.0f);
        float f = this.f33289mj * 1.0f;
        int i = this.f33292w;
        if (f / i > 0.21875f) {
            fM54256t = (i * 1.0f) / C11112ab.m54256t(this.f33291vf, 320.0f);
        }
        View viewM38708k = C8460w.m38708k(this.f33291vf);
        this.f45609h = viewM38708k;
        addView(viewM38708k);
        this.f45612ot = (ImageView) this.f45609h.findViewById(2114387854);
        ImageView imageView = (ImageView) this.f45609h.findViewById(2114387931);
        this.f45614tn = (TextView) this.f45609h.findViewById(2114387940);
        TextView textView = (TextView) this.f45609h.findViewById(2114387794);
        TTRatingBar tTRatingBar = (TTRatingBar) this.f45609h.findViewById(2114387891);
        TextView textView2 = (TextView) this.f45609h.findViewById(2114387633);
        this.f45614tn.setTextSize(2, C11112ab.m54226a(this.f33291vf, r5.getTextSize()) * fM54256t);
        textView.setTextSize(2, C11112ab.m54226a(this.f33291vf, textView.getTextSize()) * fM54256t);
        textView2.setTextSize(2, C11112ab.m54226a(this.f33291vf, textView2.getTextSize()) * fM54256t);
        TextView textView3 = (TextView) this.f45609h.findViewById(2114387658);
        this.f45612ot.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ti.BannerExpressBackupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BannerExpressBackupView.this.m34350vf();
            }
        });
        C11112ab.m54281vf(textView3, this.f33282a, 27, 11);
        C8661a.m40082vf(this.f33282a.m28385su()).mo35633to(imageView);
        this.f45614tn.setText(getTitle());
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) (C11112ab.m54256t(this.f33291vf, 45.0f) * fM54256t);
            layoutParams.height = (int) (C11112ab.m54256t(this.f33291vf, 45.0f) * fM54256t);
        }
        if (!TextUtils.isEmpty(this.f33282a.m28526yr())) {
            textView2.setText(this.f33282a.m28526yr());
        }
        int iM28039i = this.f33282a.mo28284lg() != null ? this.f33282a.mo28284lg().m28039i() : 4;
        textView.setText(String.format(Locale.getDefault(), "%.1f", Float.valueOf(iM28039i)));
        tTRatingBar.setStarEmptyNum(1);
        tTRatingBar.setStarFillNum(iM28039i);
        tTRatingBar.setStarImageWidth(C11112ab.m54256t(this.f33291vf, 15.0f) * fM54256t);
        tTRatingBar.setStarImageHeight(C11112ab.m54256t(this.f33291vf, 14.0f) * fM54256t);
        tTRatingBar.setStarImagePadding(C11112ab.m54256t(this.f33291vf, 4.0f));
        tTRatingBar.m38338vf();
        mo34353vf((View) this, true);
        mo34353vf((View) textView2, true);
    }

    /* JADX INFO: renamed from: vf */
    private C7829jq m49253vf(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 300.0d) / 600.0d) ? f45606ju[1] : f45606ju[0];
        } catch (Throwable unused) {
            return f45606ju[0];
        }
    }

    /* JADX INFO: renamed from: t */
    private void m49252t(int i) {
        if (i == 1) {
            m49250i();
            this.f45609h.setBackgroundColor(0);
        } else {
            m49249dt();
            this.f45609h.setBackgroundColor(-1);
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m49249dt() {
        int i = this.f45610jq.f33490vf;
        if (i == 2 || i == 3) {
            TextView textView = this.f45614tn;
            if (textView != null) {
                textView.setTextColor(Color.parseColor("#FFAEAEAE"));
            }
            TextView textView2 = this.f45607c;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#3E3E3E"));
            }
            if (this.f45612ot != null) {
                this.f45612ot.setImageDrawable(C8460w.m38717oi(this.f33291vf));
                return;
            }
            return;
        }
        TextView textView3 = this.f45614tn;
        if (textView3 != null) {
            textView3.setTextColor(Color.parseColor("#FF333333"));
        }
        if (this.f45612ot != null) {
            C8819lg.m41042vf(getContext(), "tt_dislike_icon", this.f45612ot, 320);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m49250i() {
        int i = this.f45610jq.f33490vf;
        if (i == 2 || i == 3) {
            TextView textView = this.f45614tn;
            if (textView != null) {
                textView.setTextColor(-1);
            }
            TextView textView2 = this.f45607c;
            if (textView2 != null) {
                textView2.setTextColor(-1);
            }
        } else {
            TextView textView3 = this.f45614tn;
            if (textView3 != null) {
                textView3.setTextColor(-1);
            }
        }
        if (this.f45612ot != null) {
            C8819lg.m41042vf(getContext(), "tt_dislike_icon_night", this.f45612ot, 320);
        }
    }

    @Override // com.byazt.p370fm.BackupView, com.byazt.p702um.InterfaceC10234vf
    /* JADX INFO: renamed from: b_ */
    public void mo34347b_(int i) {
        super.mo34347b_(i);
        m49252t(i);
    }
}
