package com.byazt.p487kp;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.enb.AbstractC7655vf;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p440im.RatioImageView;
import com.byazt.p440im.TTRatingBar;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10008a;
import com.byazt.wwl.C10582vf;

/* JADX INFO: renamed from: com.byazt.kp.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 375, 80})
public class C8681w extends C8673a {

    /* JADX INFO: renamed from: c */
    public TextView f38442c;

    /* JADX INFO: renamed from: cz */
    public TextView f38443cz;

    /* JADX INFO: renamed from: h */
    public RatioImageView f38444h;

    /* JADX INFO: renamed from: jq */
    public TextView f38445jq;

    /* JADX INFO: renamed from: lg */
    public TTRoundRectImageView f38446lg;

    /* JADX INFO: renamed from: ot */
    public UpieImageView f38447ot;

    /* JADX INFO: renamed from: qa */
    public TextView f38448qa;

    /* JADX INFO: renamed from: tn */
    public TTRatingBar f38449tn;

    public C8681w(TTBaseVideoActivity tTBaseVideoActivity, C7088k c7088k, boolean z) {
        super(tTBaseVideoActivity, c7088k, z);
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40138vf() {
        super.mo40138vf();
        this.f38354g = (FrameLayout) this.f38358mj.findViewById(2114387642);
        this.f38444h = (RatioImageView) this.f38358mj.findViewById(2114387766);
        this.f38446lg = (TTRoundRectImageView) this.f38358mj.findViewById(2114387722);
        this.f38448qa = (TextView) this.f38358mj.findViewById(2114387702);
        this.f38443cz = (TextView) this.f38358mj.findViewById(2114387934);
        this.f38445jq = (TextView) this.f38358mj.findViewById(2114387789);
        this.f38442c = (TextView) this.f38358mj.findViewById(2114387962);
        this.f38449tn = (TTRatingBar) this.f38358mj.findViewById(2114387787);
        if (C10582vf.m51630dt(this.f38359t)) {
            UpieImageView upieImageView = new UpieImageView(this.f38444h.getContext(), C10582vf.m51632g(this.f38359t), AbstractC7655vf.m33171vf(this.f38359t), C10582vf.m51631fo(this.f38359t));
            this.f38447ot = upieImageView;
            upieImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        m40243a();
    }

    @Override // com.byazt.p487kp.C8673a
    /* JADX INFO: renamed from: vf */
    public void mo40141vf(C10008a c10008a, C10008a c10008a2) {
        m40246vf(this.f38442c, c10008a, c10008a);
        m40246vf(this.f38444h, c10008a2, c10008a2);
        m40246vf(this.f38446lg, c10008a2, c10008a2);
        m40246vf(this.f38448qa, c10008a2, c10008a2);
        m40246vf(this.f38443cz, c10008a2, c10008a2);
        m40246vf(this.f38445jq, c10008a2, c10008a2);
        m40246vf(this.f38449tn, c10008a2, c10008a2);
        m40246vf(this.f38447ot, c10008a2, c10008a2);
    }

    /* JADX INFO: renamed from: vf */
    public void m40246vf(View view, C10008a c10008a, View.OnTouchListener onTouchListener) {
        if (view == null || this.f38351a == null) {
            return;
        }
        view.setOnTouchListener(onTouchListener);
        view.setOnClickListener(c10008a);
    }

    /* JADX INFO: renamed from: a */
    private void m40243a() {
        C7109r c7109rM28385su;
        C11112ab.m54280vf((TextView) this.f38351a.findViewById(2114387658), this.f38359t);
        if (this.f38444h != null) {
            int iM28539zc = this.f38359t.m28539zc();
            if (iM28539zc == 3) {
                this.f38444h.setRatio(1.91f);
            } else if (iM28539zc == 33) {
                this.f38444h.setRatio(1.0f);
            } else {
                this.f38444h.setRatio(0.56f);
            }
            m40140vf(this.f38444h, this.f38447ot);
        }
        if (this.f38446lg != null && (c7109rM28385su = this.f38359t.m28385su()) != null) {
            C8661a.m40082vf(c7109rM28385su).mo35633to(this.f38446lg);
        }
        TextView textView = this.f38448qa;
        if (textView != null) {
            textView.setText(m40130h());
        }
        TextView textView2 = this.f38443cz;
        if (textView2 != null) {
            textView2.setText(m40134lg());
        }
        m40245t();
        m40244dt();
    }

    /* JADX INFO: renamed from: t */
    private void m40245t() {
        TTRatingBar tTRatingBar = this.f38449tn;
        if (tTRatingBar == null) {
            return;
        }
        tTRatingBar.setStarEmptyNum(1);
        this.f38449tn.setStarFillNum(4);
        this.f38449tn.setStarImageWidth(C11112ab.m54256t(this.f38351a, 16.0f));
        this.f38449tn.setStarImageHeight(C11112ab.m54256t(this.f38351a, 16.0f));
        this.f38449tn.setStarImagePadding(C11112ab.m54256t(this.f38351a, 4.0f));
        this.f38449tn.m38338vf();
    }

    /* JADX INFO: renamed from: dt */
    private void m40244dt() {
        String strValueOf;
        if (this.f38445jq == null) {
            return;
        }
        int iM28047w = this.f38359t.mo28284lg() != null ? this.f38359t.mo28284lg().m28047w() : 6870;
        if (iM28047w > 10000) {
            strValueOf = (iM28047w / 10000) + "万";
        } else {
            strValueOf = String.valueOf(iM28047w);
        }
        this.f38445jq.setText(String.format("(%1$s个评论)", strValueOf));
    }
}
