package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.AdSettings;
import p007cj.mobile.p013jt.core.JuTuiAssets;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2577c extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final int f4023a;

    /* JADX INFO: renamed from: b */
    public String f4024b;

    /* JADX INFO: renamed from: c */
    public int f4025c;

    /* JADX INFO: renamed from: d */
    public int f4026d;

    /* JADX INFO: renamed from: e */
    public final String f4027e;

    public C2577c(Context context, C2574b c2574b) {
        super(context);
        this.f4023a = c2574b.f4019a;
        c2574b.getClass();
        this.f4025c = 0;
        this.f4024b = c2574b.f4020b;
        c2574b.getClass();
        this.f4026d = 0;
        c2574b.f4021c;
        this.f4027e = c2574b.f4022d;
        m1778a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m1778a(Context context) {
        int i = this.f4023a;
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, i == 0 ? -2 : (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f));
        setOrientation(0);
        setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(this.f4027e)) {
            setBackgroundColor(Color.parseColor("#80000000"));
        }
        setPadding(3, 3, 3, 3);
        ImageView imageView = new ImageView(getContext());
        if (this.f4026d == 0) {
            this.f4026d = 15;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C2325j1.m1518a(getContext(), this.f4026d), C2325j1.m1518a(getContext(), this.f4026d));
        layoutParams2.gravity = 17;
        imageView.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_LOGO));
        imageView.setLayoutParams(layoutParams2);
        addView(imageView);
        LinearLayout linearLayout = new LinearLayout(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = C2325j1.m1518a(getContext(), 2.0f);
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(1);
        Context context2 = getContext();
        String str = AdSettings.needPersonalRecommend() ? "推荐广告" : "广告";
        TextView textView = new TextView(context2);
        textView.setText(str);
        if (this.f4025c == 0) {
            this.f4025c = 5;
        }
        textView.setTextSize(2, this.f4025c);
        if (TextUtils.isEmpty(this.f4024b)) {
            this.f4024b = "#FFFFFFFF";
        }
        textView.setTextColor(Color.parseColor(this.f4024b));
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(textView);
        addView(linearLayout);
    }
}
