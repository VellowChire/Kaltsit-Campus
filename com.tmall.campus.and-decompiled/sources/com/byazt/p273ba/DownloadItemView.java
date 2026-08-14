package com.byazt.p273ba;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.ivl.C8460w;
import com.byazt.kmn.C8661a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p440im.TTRatingBar;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 687, 1352})
public class DownloadItemView extends FrameLayout {
    public DownloadItemView(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m29228vf(C7088k c7088k) {
        String strM28526yr;
        String strValueOf;
        if (c7088k == null) {
            return;
        }
        Context context = getContext();
        addView(C8460w.m38736xj(context));
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) findViewById(2114387793);
        TextView textView = (TextView) findViewById(2114387875);
        TextView textView2 = (TextView) findViewById(2114387637);
        TextView textView3 = (TextView) findViewById(2114387830);
        TextView textView4 = (TextView) findViewById(2114387630);
        TTRatingBar tTRatingBar = (TTRatingBar) findViewById(2114387609);
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            tTRatingBar.setStarFillNum(4);
            tTRatingBar.setStarImageWidth(C11112ab.m54256t(context, 12.0f));
            tTRatingBar.setStarImageHeight(C11112ab.m54256t(context, 12.0f));
            tTRatingBar.setStarImagePadding(C11112ab.m54256t(context, 4.0f));
            tTRatingBar.m38338vf();
        }
        if (textView4 != null) {
            int iM28047w = c7088k.mo28284lg() != null ? c7088k.mo28284lg().m28047w() : 6870;
            if (iM28047w > 10000) {
                strValueOf = (iM28047w / 10000) + "万";
            } else {
                strValueOf = String.valueOf(iM28047w);
            }
            textView4.setText(String.format("%1$s个评分", strValueOf));
        }
        if (tTRoundRectImageView != null) {
            C7109r c7109rM28385su = c7088k.m28385su();
            if (c7109rM28385su != null && !TextUtils.isEmpty(c7109rM28385su.m28759vf())) {
                C8661a.m40082vf(c7109rM28385su).mo35633to(tTRoundRectImageView);
            } else {
                C8819lg.m41042vf(context, "tt_ad_logo_small", (ImageView) tTRoundRectImageView, 320);
            }
        }
        if (textView != null) {
            textView.setText(C11136po.m54480c(c7088k));
        }
        if (textView2 != null) {
            textView2.setText(C11136po.m54526ot(c7088k));
        }
        if (textView3 != null) {
            if (TextUtils.isEmpty(c7088k.m28526yr())) {
                if (c7088k.mo28209g() == 4) {
                    strM28526yr = "立即下载";
                } else {
                    strM28526yr = "查看详情";
                }
            } else {
                strM28526yr = c7088k.m28526yr();
            }
            textView3.setText(strM28526yr);
        }
    }
}
