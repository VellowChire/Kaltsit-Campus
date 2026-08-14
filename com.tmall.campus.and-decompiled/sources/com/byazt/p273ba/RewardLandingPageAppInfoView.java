package com.byazt.p273ba;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7119w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11124i;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 687, 2419})
public class RewardLandingPageAppInfoView extends LinearLayout {

    /* JADX INFO: renamed from: vf */
    public DownloadItemView f29824vf;

    public RewardLandingPageAppInfoView(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m29246vf(C7088k c7088k, String str) {
        if (c7088k == null) {
            return;
        }
        setBackgroundColor(-1);
        setOrientation(1);
        Context context = getContext();
        m29245vf(c7088k);
        C7119w c7119wMo28259jq = c7088k.mo28259jq();
        if (c7119wMo28259jq == null) {
            return;
        }
        int iM54256t = C11112ab.m54256t(context, 12.0f);
        View viewM29244vf = m29244vf(context, c7119wMo28259jq);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = iM54256t;
        addView(viewM29244vf, layoutParams);
        View viewM29243vf = m29243vf(context, c7088k, c7119wMo28259jq, str);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = iM54256t;
        addView(viewM29243vf, layoutParams2);
        int iM54256t2 = C11112ab.m54256t(context, 16.0f);
        setPadding(iM54256t2, iM54256t, iM54256t2, iM54256t);
    }

    /* JADX INFO: renamed from: vf */
    private void m29245vf(C7088k c7088k) {
        DownloadItemView downloadItemView = new DownloadItemView(getContext());
        this.f29824vf = downloadItemView;
        downloadItemView.m29228vf(c7088k);
        addView(this.f29824vf);
    }

    /* JADX INFO: renamed from: vf */
    private View m29244vf(Context context, C7119w c7119w) {
        TextView textView = new TextView(context);
        textView.setText(c7119w.m28938mj());
        textView.setTextColor(Color.parseColor("#888888"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        return textView;
    }

    public void setDownLoadClickListener(View.OnClickListener onClickListener) {
        DownloadItemView downloadItemView = this.f29824vf;
        if (downloadItemView == null || onClickListener == null) {
            return;
        }
        downloadItemView.setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: vf */
    private View m29243vf(final Context context, final C7088k c7088k, C7119w c7119w, final String str) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        TextView textView = new TextView(context);
        textView.setText(String.format("版本号：%s", c7119w.m28934i()));
        textView.setTextColor(Color.parseColor("#888888"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int id = -1;
        layoutParams.addRule(9, -1);
        textView.setId(View.generateViewId());
        relativeLayout.addView(textView, layoutParams);
        if (!TextUtils.isEmpty(c7119w.m28951z())) {
            View viewM29241vf = m29241vf(context, relativeLayout);
            id = m29242vf(context, relativeLayout, viewM29241vf.getId()).getId();
            viewM29241vf.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ba.RewardLandingPageAppInfoView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C11124i.m54382vf(c7088k, context, str);
                }
            });
        }
        View viewM29238a = m29238a(context, relativeLayout, id);
        viewM29238a.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ba.RewardLandingPageAppInfoView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C11124i.m54358a(c7088k, context, str);
            }
        });
        View viewM29239dt = m29239dt(context, relativeLayout, m29242vf(context, relativeLayout, viewM29238a.getId()).getId());
        viewM29239dt.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ba.RewardLandingPageAppInfoView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C11124i.m54365t(c7088k, context, str);
            }
        });
        m29240t(context, relativeLayout, m29242vf(context, relativeLayout, viewM29239dt.getId()).getId()).setOnClickListener(new View.OnClickListener() { // from class: com.byazt.ba.RewardLandingPageAppInfoView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C11124i.m54370vf(context, c7088k, str);
            }
        });
        return relativeLayout;
    }

    /* JADX INFO: renamed from: vf */
    private View m29242vf(Context context, RelativeLayout relativeLayout, int i) {
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#22000000"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C11112ab.m54256t(context, 1.5f), C11112ab.m54256t(context, 8.0f));
        layoutParams.rightMargin = C11112ab.m54256t(context, 6.0f);
        view.setId(View.generateViewId());
        layoutParams.addRule(0, i);
        layoutParams.addRule(15, -1);
        relativeLayout.addView(view, layoutParams);
        return view;
    }

    /* JADX INFO: renamed from: vf */
    private View m29241vf(Context context, RelativeLayout relativeLayout) {
        TextView textView = new TextView(context);
        textView.setText("备案");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        textView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11, -1);
        relativeLayout.addView(textView, layoutParams);
        int iM54256t = C11112ab.m54256t(context, 6.0f);
        C11112ab.m54271vf(textView, iM54256t, iM54256t, 0, 0);
        return textView;
    }

    /* JADX INFO: renamed from: a */
    private View m29238a(Context context, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(context);
        textView.setText("隐私");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        textView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (i == -1) {
            layoutParams.addRule(11, -1);
        } else {
            layoutParams.addRule(0, i);
            layoutParams.rightMargin = C11112ab.m54256t(context, 6.0f);
        }
        relativeLayout.addView(textView, layoutParams);
        int iM54256t = C11112ab.m54256t(context, 6.0f);
        C11112ab.m54271vf(textView, iM54256t, iM54256t, 0, 0);
        return textView;
    }

    /* JADX INFO: renamed from: t */
    private View m29240t(Context context, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(context);
        textView.setText("功能");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        textView.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(0, i);
        layoutParams.rightMargin = C11112ab.m54256t(context, 6.0f);
        relativeLayout.addView(textView, layoutParams);
        int iM54256t = C11112ab.m54256t(context, 6.0f);
        C11112ab.m54271vf(textView, iM54256t, iM54256t, 0, 0);
        return textView;
    }

    /* JADX INFO: renamed from: dt */
    private View m29239dt(Context context, RelativeLayout relativeLayout, int i) {
        TextView textView = new TextView(context);
        textView.setText("权限");
        textView.setTextColor(Color.parseColor("#262626"));
        textView.setTextSize(2, 10.0f);
        textView.setId(View.generateViewId());
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(10);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(0, i);
        layoutParams.rightMargin = C11112ab.m54256t(context, 6.0f);
        relativeLayout.addView(textView, layoutParams);
        int iM54256t = C11112ab.m54256t(context, 6.0f);
        C11112ab.m54271vf(textView, iM54256t, iM54256t, 0, 0);
        return textView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }
}
