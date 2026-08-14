package p007cj.mobile.p013jt.core.p014ui;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAssets;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2554e extends FrameLayout {
    public C2554e(Context context) {
        super(context);
        m1747a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1747a() {
        Context context = getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        ProgressBar progressBar = new ProgressBar(context, null, R.attr.progressBarStyleHorizontal);
        ImageView imageView = new ImageView(context);
        ImageView imageView2 = new ImageView(context);
        TextView textView = new TextView(context);
        frameLayout.setId(10001);
        progressBar.setId(10002);
        imageView.setId(10003);
        imageView2.setId(10004);
        textView.setId(10005);
        textView.setTextColor(Color.parseColor("#515151"));
        imageView.setImageDrawable(JuTuiAssets.getImageDrawable(JuTuiAssets.IC_WEB_BACK));
        imageView2.setImageDrawable(JuTuiAssets.getImageDrawable(JuTuiAssets.IC_WEB_CLOSE));
        int iM1518a = C2325j1.m1518a(context, 15.0f);
        imageView.setPadding(iM1518a, iM1518a, iM1518a, iM1518a);
        imageView2.setPadding(iM1518a, iM1518a, iM1518a, iM1518a);
        int i = (int) ((context.getResources().getDisplayMetrics().density * 50.0f) + 0.5f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i);
        layoutParams2.leftMargin = i;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) ((context.getResources().getDisplayMetrics().density * 3.0f) + 0.5f));
        layoutParams3.gravity = 80;
        progressBar.setMax(100);
        progressBar.setProgress(10);
        progressBar.setIndeterminate(false);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams4.gravity = 17;
        textView.setTextSize(16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        textView.setMaxWidth((int) ((context.getResources().getDisplayMetrics().density * 160.0f) + 0.5f));
        textView.setSingleLine(true);
        frameLayout.addView(progressBar, layoutParams3);
        frameLayout.addView(imageView, layoutParams);
        frameLayout.addView(imageView2, layoutParams2);
        frameLayout.addView(textView, layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, i);
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.topMargin = i;
        ImageView imageView3 = new ImageView(context);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(i, i);
        layoutParams7.gravity = 5;
        layoutParams7.topMargin = (int) ((context.getResources().getDisplayMetrics().density * 35.0f) + 0.5f);
        int i2 = (int) ((context.getResources().getDisplayMetrics().density * 10.0f) + 0.5f);
        imageView3.setPadding(i2, i2, i2, i2);
        imageView3.setVisibility(8);
        imageView3.setImageDrawable(JuTuiAssets.getImageDrawable(JuTuiAssets.IC_CLOSE_LIGHT));
        frameLayout2.setId(10006);
        imageView3.setId(10007);
        frameLayout2.addView(imageView3, layoutParams7);
        addView(frameLayout, layoutParams5);
        addView(frameLayout2, layoutParams6);
    }
}
