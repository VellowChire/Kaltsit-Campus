package com.byazt.p440im;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, 2472})
public class TTLoadingProgressBar extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f36849a;

    /* JADX INFO: renamed from: t */
    public View f36850t;

    /* JADX INFO: renamed from: vf */
    public View f36851vf;

    public View getProgressBar() {
        return this.f36851vf;
    }

    public ImageView getProgressIcon() {
        return this.f36849a;
    }

    public void setProgress(int i) {
        if (this.f36849a.getVisibility() == 0 && i > 3) {
            ((LinearLayout.LayoutParams) this.f36849a.getLayoutParams()).leftMargin = m38332vf(this.f36851vf.getContext(), -7.0f);
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f36851vf.getLayoutParams();
        float f = i / 100.0f;
        layoutParams.weight = f;
        this.f36851vf.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f36850t.getLayoutParams();
        layoutParams2.weight = 1.0f - f;
        this.f36850t.setLayoutParams(layoutParams2);
        requestLayout();
    }

    /* JADX INFO: renamed from: vf */
    private int m38332vf(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
