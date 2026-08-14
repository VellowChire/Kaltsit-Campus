package com.byazt.oqi;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p440im.TTRatingBar;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10008a;

/* JADX INFO: renamed from: com.byazt.oqi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 445, 16})
public class C9355vf {

    /* JADX INFO: renamed from: a */
    public TTRoundRectImageView f41494a;

    /* JADX INFO: renamed from: dt */
    public TTRatingBar f41495dt;

    /* JADX INFO: renamed from: fo */
    public int f41496fo;

    /* JADX INFO: renamed from: g */
    public C7088k f41497g;

    /* JADX INFO: renamed from: i */
    public TextView f41498i;

    /* JADX INFO: renamed from: mj */
    public TextView f41499mj;

    /* JADX INFO: renamed from: t */
    public TextView f41500t;

    /* JADX INFO: renamed from: vf */
    public LinearLayout f41501vf;

    /* JADX INFO: renamed from: w */
    public TextView f41502w;

    /* JADX INFO: renamed from: y */
    public final TTBaseVideoActivity f41503y;

    /* JADX INFO: renamed from: z */
    public boolean f41504z;

    public C9355vf(TTBaseVideoActivity tTBaseVideoActivity) {
        this.f41503y = tTBaseVideoActivity;
    }

    /* JADX INFO: renamed from: vf */
    public void m44228vf(C7088k c7088k) {
        if (this.f41504z) {
            return;
        }
        this.f41504z = true;
        this.f41497g = c7088k;
        this.f41496fo = c7088k.m28362qw();
        m44222i();
        m44224a();
        m44230vf(m44225dt());
        m44223w();
    }

    /* JADX INFO: renamed from: i */
    private void m44222i() {
        this.f41501vf = (LinearLayout) this.f41503y.findViewById(2114387739);
        this.f41494a = (TTRoundRectImageView) this.f41503y.findViewById(2114387773);
        this.f41500t = (TextView) this.f41503y.findViewById(2114387645);
        this.f41495dt = (TTRatingBar) this.f41503y.findViewById(2114387779);
        this.f41498i = (TextView) this.f41503y.findViewById(2114387782);
        this.f41502w = (TextView) this.f41503y.findViewById(2114387864);
        this.f41499mj = (TextView) this.f41503y.findViewById(2114387709);
        TTRatingBar tTRatingBar = this.f41495dt;
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            this.f41495dt.setStarFillNum(4);
            this.f41495dt.setStarImageWidth(C11112ab.m54256t(this.f41503y, 16.0f));
            this.f41495dt.setStarImageHeight(C11112ab.m54256t(this.f41503y, 16.0f));
            this.f41495dt.setStarImagePadding(C11112ab.m54256t(this.f41503y, 4.0f));
            this.f41495dt.m38338vf();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44229vf(C10008a c10008a) {
        C11112ab.m54272vf(this.f41501vf, new View.OnClickListener() { // from class: com.byazt.oqi.vf.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        }, "TTBaseVideoActivity#mLLEndCardBackup");
        TextView textView = this.f41502w;
        if (textView != null) {
            textView.setOnClickListener(c10008a);
            this.f41502w.setOnTouchListener(c10008a);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44227vf() {
        C11112ab.m54270vf((View) this.f41501vf, 0);
        C7088k c7088k = this.f41497g;
        if (c7088k == null || c7088k.m28183ej() == 100.0f) {
            return;
        }
        C11112ab.m54270vf((View) this.f41495dt, 8);
        C11112ab.m54270vf((View) this.f41498i, 8);
    }

    /* JADX INFO: renamed from: w */
    private void m44223w() {
        TTRoundRectImageView tTRoundRectImageView;
        if (this.f41496fo == 1 && (tTRoundRectImageView = this.f41494a) != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tTRoundRectImageView.getLayoutParams();
            layoutParams.setMargins(0, C11112ab.m54256t(this.f41503y, 50.0f), 0, 0);
            this.f41494a.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44224a() {
        String strValueOf;
        if (this.f41494a != null) {
            C7109r c7109rM28385su = this.f41497g.m28385su();
            if (c7109rM28385su != null && !TextUtils.isEmpty(c7109rM28385su.m28759vf())) {
                C8661a.m40082vf(c7109rM28385su).mo35633to(this.f41494a);
            } else {
                C8819lg.m41042vf((Context) this.f41503y, "tt_ad_logo_small", (ImageView) this.f41494a, 320);
            }
        }
        if (this.f41500t != null) {
            if (this.f41497g.mo28284lg() != null && !TextUtils.isEmpty(this.f41497g.mo28284lg().m28041t())) {
                this.f41500t.setText(this.f41497g.mo28284lg().m28041t());
            } else {
                this.f41500t.setText(this.f41497g.mo28422v_());
            }
        }
        if (this.f41498i != null) {
            int iM28047w = this.f41497g.mo28284lg() != null ? this.f41497g.mo28284lg().m28047w() : 6870;
            if (iM28047w > 10000) {
                strValueOf = (iM28047w / 10000) + "万";
            } else {
                strValueOf = String.valueOf(iM28047w);
            }
            this.f41498i.setText(String.format("(%1$s个评论)", strValueOf));
        }
        TextView textView = this.f41499mj;
        if (textView != null) {
            C11112ab.m54280vf(textView, this.f41497g);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m44230vf(String str) {
        TextView textView;
        if (TextUtils.isEmpty(str) || (textView = this.f41502w) == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: t */
    public void m44226t() {
        C11112ab.m54270vf((View) this.f41501vf, 8);
    }

    /* JADX INFO: renamed from: dt */
    public String m44225dt() {
        C7088k c7088k = this.f41497g;
        if (c7088k == null) {
            return "立即下载";
        }
        if (TextUtils.isEmpty(c7088k.m28526yr())) {
            return this.f41497g.mo28209g() != 4 ? "查看详情" : "立即下载";
        }
        return this.f41497g.m28526yr();
    }
}
