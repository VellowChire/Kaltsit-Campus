package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartyNativeExtView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private TextView f14511a;

    /* JADX INFO: renamed from: b */
    private TextView f14512b;

    /* JADX INFO: renamed from: c */
    private TextView f14513c;

    public ThirdPartyNativeExtView(Context context) {
        this(context, null);
    }

    public ThirdPartyNativeExtView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ThirdPartyNativeExtView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void initView(String str, String str2, String str3) {
        setOrientation(0);
        Context context = getContext();
        if (!TextUtils.isEmpty(str)) {
            TextView textView = new TextView(context);
            this.f14511a = textView;
            textView.setText(str);
            m11326a(this.f14511a);
            addView(this.f14511a);
        }
        if (!TextUtils.isEmpty(str2)) {
            TextView textView2 = new TextView(context);
            this.f14512b = textView2;
            textView2.setText(str2);
            m11326a(this.f14512b);
            if (getChildCount() > 0) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = C5202p.m14640a(context, 10.0f);
                addView(this.f14512b, layoutParams);
            } else {
                addView(this.f14512b);
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            TextView textView3 = new TextView(context);
            this.f14513c = textView3;
            textView3.setText(str3);
            m11326a(this.f14513c);
            if (getChildCount() > 0) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.leftMargin = C5202p.m14640a(context, 10.0f);
                addView(this.f14513c, layoutParams2);
            } else {
                addView(this.f14513c);
            }
        }
        setGravity(16);
    }

    public TextView getDomainView() {
        return this.f14511a;
    }

    public TextView getWarningView() {
        return this.f14512b;
    }

    public TextView getAdFromView() {
        return this.f14513c;
    }

    /* JADX INFO: renamed from: a */
    private static void m11326a(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setTextSize(1, 10.0f);
        textView.setTextColor(Color.parseColor("#A0A0A0"));
        textView.setSelected(true);
        textView.setSingleLine();
        textView.setMarqueeRepeatLimit(-1);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
    }
}
