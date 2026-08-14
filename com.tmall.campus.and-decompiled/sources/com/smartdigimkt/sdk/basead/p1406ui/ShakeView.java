package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class ShakeView extends BaseShakeView {
    public static final String TAG = "ShakeView";

    /* JADX INFO: renamed from: m */
    public View f69406m;

    /* JADX INFO: renamed from: n */
    public View f69407n;

    /* JADX INFO: renamed from: o */
    public TextView f69408o;

    /* JADX INFO: renamed from: p */
    public TextView f69409p;

    /* JADX INFO: renamed from: q */
    public String f69410q;

    public ShakeView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: a */
    public final void mo77777a() {
        setOrientation(1);
        setGravity(1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_shake_button", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
        this.f69406m = viewInflate;
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(AbstractC19247k.m78321a(getContext(), 300.0f), AbstractC19247k.m78321a(getContext(), 100.0f)));
        TextView textView = (TextView) this.f69406m.findViewById(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "tv_splash_shake_view_hint_text", "id"));
        this.f69408o = textView;
        if (textView != null) {
            textView.setText(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_shake_full_title", "string"));
        }
        this.f69138a = (ImageView) this.f69406m.findViewById(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "tv_splash_shake_view_icon", "id"));
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_splash_shake_hint_text", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
        this.f69407n = viewInflate2;
        viewInflate2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = (TextView) this.f69407n.findViewById(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "tv_splash_shake_hint_text", "id"));
        this.f69409p = textView2;
        if (textView2 != null) {
            textView2.setText(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_shake_full_title", "string"));
        }
        this.f69139b = (ImageView) this.f69407n.findViewById(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "tv_splash_shake_hint_icon", "id"));
        this.f69407n.setVisibility(8);
        addView(this.f69406m);
        addView(this.f69407n);
    }

    public void replaceShakeCTAButton(View view) {
        View view2;
        if (view == null || (view2 = this.f69406m) == null) {
            return;
        }
        try {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            this.f69406m.setVisibility(8);
            this.f69406m = view;
            view.setVisibility(0);
            if (view.getLayoutParams() != null && (view.getLayoutParams() instanceof ViewGroup.LayoutParams)) {
                layoutParams = view.getLayoutParams();
            }
            AbstractC19107d.m78052a(view);
            if (C19229g.m78213f().m78231k()) {
                Log.d(TAG, "DIRECTLY Splash View replace shake cta success");
            }
            addView(view, layoutParams);
        } catch (Throwable th) {
            if (C19229g.m78213f().m78231k()) {
                Log.d(TAG, "DIRECTLY Splash View replace shake cta fail:" + th.getMessage());
            }
            AbstractC19107d.m78052a(this.f69406m);
            addView(this.f69406m);
            this.f69406m.setVisibility(0);
        }
    }

    public void setNeedHideShakeIcon(boolean z) {
        if (z) {
            View view = this.f69407n;
            if (view != null) {
                view.setVisibility(0);
                ImageView imageView = this.f69139b;
                if (imageView != null) {
                    this.f69138a = imageView;
                }
            }
            View view2 = this.f69406m;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        try {
            this.f69406m.setOnClickListener(onClickListener);
            this.f69407n.setOnClickListener(onClickListener);
        } catch (Throwable unused) {
        }
    }

    public void setShakeHintText(String str) {
        this.f69410q = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextView textView = this.f69408o;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.f69409p;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    public void setShakeSetting(AbstractC18075d abstractC18075d, int i) {
        super.setShakeSetting(abstractC18075d, i);
        if (TextUtils.isEmpty(this.f69410q)) {
            if (!TextUtils.isEmpty(this.f69144g)) {
                TextView textView = this.f69408o;
                if (textView != null) {
                    textView.setText(this.f69144g);
                }
                TextView textView2 = this.f69409p;
                if (textView2 != null) {
                    textView2.setText(this.f69144g);
                    return;
                }
                return;
            }
            int iM77983a = AbstractC19080z.m77983a(getContext(), i);
            String str = iM77983a <= 0 ? (i == 1 || i == 4) ? "摇动或点击下载应用" : "摇动或点击查看详情" : "";
            TextView textView3 = this.f69408o;
            if (textView3 != null) {
                if (iM77983a > 0) {
                    textView3.setText(iM77983a);
                } else if (!TextUtils.isEmpty(str)) {
                    this.f69408o.setText(str);
                }
            }
            TextView textView4 = this.f69409p;
            if (textView4 != null) {
                if (iM77983a > 0) {
                    textView4.setText(iM77983a);
                } else {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    this.f69409p.setText(str);
                }
            }
        }
    }

    @Override // android.view.View
    public void startAnimation(Animation animation) {
        super.startAnimation(animation);
    }

    public ShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShakeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public ShakeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
