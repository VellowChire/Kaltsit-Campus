package com.byazt.p391gm;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ivl.C8456i;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.gm.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, 15})
public class C7995t extends AbstractC7996vf {
    @Override // com.byazt.xtd.InterfaceC10846vf
    public View inflate(final Context context) {
        RelativeLayout relativeLayoutM35714vf = m35714vf(context, 2114387616);
        relativeLayoutM35714vf.addView(m35712a(context, 159));
        relativeLayoutM35714vf.setVisibility(8);
        TextView textView = new TextView(context);
        textView.setId(2114387742);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(3, 2114387911);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, C11112ab.m54256t(context, 13.0f), 0, 0);
        textView.setLayoutParams(layoutParams);
        textView.setTextColor(context.getResources().getColor(R.color.white));
        textView.setTextSize(2, 16.0f);
        relativeLayoutM35714vf.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setId(2114387807);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(3, 2114387742);
        layoutParams2.addRule(14);
        layoutParams2.setMargins(0, C11112ab.m54256t(context, 8.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setTextColor(context.getResources().getColor(R.color.white));
        textView2.setTextSize(2, 12.0f);
        textView2.setText("数据加载中...");
        relativeLayoutM35714vf.addView(textView2);
        final TTProgressBar tTProgressBar = new TTProgressBar(context);
        tTProgressBar.setId(2114387683);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C11112ab.m54256t(context, 32.0f), C11112ab.m54256t(context, 32.0f));
        layoutParams3.addRule(3, 2114387807);
        layoutParams3.addRule(14);
        layoutParams3.setMargins(0, C11112ab.m54256t(context, 32.0f), 0, 0);
        tTProgressBar.setLayoutParams(layoutParams3);
        C8819lg.m41043vf(context, "tt_live_loading", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.gm.t.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                tTProgressBar.setIndeterminateDrawable(C8456i.m38669vf(context, new BitmapDrawable(context.getResources(), bitmap), 0, 360, 0.5f, 0.5f));
            }
        }, 320);
        relativeLayoutM35714vf.addView(tTProgressBar);
        relativeLayoutM35714vf.addView(m35713vf(context, 158, 6));
        return relativeLayoutM35714vf;
    }
}
