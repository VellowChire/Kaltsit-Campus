package com.ubix.ssp.p1504ad.p1509e.p1563x;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.x.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23398a extends FrameLayout {
    public C23398a(Context context) {
        super(context);
        m80517a();
    }

    /* JADX INFO: renamed from: a */
    private void m80517a() {
        double dM80168a = C23326q.m80161a().m80168a(getContext());
        FrameLayout frameLayout = new FrameLayout(getContext());
        ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
        ImageView imageView = new ImageView(getContext());
        ImageView imageView2 = new ImageView(getContext());
        TextView textView = new TextView(getContext());
        frameLayout.setBackgroundColor(-1);
        frameLayout.setId(10001);
        progressBar.setId(10002);
        imageView.setId(10003);
        imageView2.setId(10004);
        textView.setId(10005);
        textView.setTextColor(Color.parseColor("#515151"));
        imageView.setImageDrawable(C23180l.m79245a("ubix/ic_web_back.png"));
        imageView2.setImageDrawable(C23180l.m79245a("ubix/ic_web_close.png"));
        int i = (int) (15.0d * dM80168a);
        imageView.setPadding(i, i, i, i);
        imageView2.setPadding(i, i, i, i);
        int i2 = (int) (50.0d * dM80168a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
        layoutParams2.leftMargin = i2;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) (3.0d * dM80168a));
        layoutParams3.gravity = 80;
        progressBar.setMax(100);
        progressBar.setProgress(10);
        progressBar.setIndeterminate(false);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams4.gravity = 17;
        textView.setTextSize(16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        textView.setMaxWidth((int) (140.0d * dM80168a));
        textView.setSingleLine(true);
        frameLayout.addView(progressBar, layoutParams3);
        frameLayout.addView(imageView, layoutParams);
        frameLayout.addView(imageView2, layoutParams2);
        frameLayout.addView(textView, layoutParams4);
        ViewGroup.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, i2);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.topMargin = i2;
        ImageView imageView3 = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(i2, i2);
        layoutParams7.gravity = 5;
        layoutParams7.topMargin = (int) (35.0d * dM80168a);
        int i3 = (int) (dM80168a * 10.0d);
        imageView3.setPadding(i3, i3, i3, i3);
        imageView3.setVisibility(8);
        imageView3.setImageDrawable(C23180l.m79245a("ubix/ic_close_light.png"));
        frameLayout2.setId(10006);
        imageView3.setId(10007);
        frameLayout2.addView(imageView3, layoutParams7);
        addView(frameLayout, layoutParams5);
        addView(frameLayout2, layoutParams6);
    }
}
