package com.kwad.components.p890ad.reward.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class KsToastView extends LinearLayout {

    /* JADX INFO: renamed from: FA */
    private Runnable f57743FA;

    /* JADX INFO: renamed from: Fy */
    TextView f57744Fy;

    /* JADX INFO: renamed from: Fz */
    private String f57745Fz;
    private int countDown;

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m62184b(KsToastView ksToastView) {
        int i = ksToastView.countDown;
        ksToastView.countDown = i - 1;
        return i;
    }

    public KsToastView(Context context) {
        super(context);
        this.countDown = 3;
        this.f57745Fz = "%ss后自动进入";
        this.f57743FA = null;
        init(context);
    }

    public KsToastView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.countDown = 3;
        this.f57745Fz = "%ss后自动进入";
        this.f57743FA = null;
        init(context);
    }

    public KsToastView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.countDown = 3;
        this.f57745Fz = "%ss后自动进入";
        this.f57743FA = null;
        init(context);
    }

    public KsToastView(Context context, boolean z) {
        super(context);
        this.countDown = 3;
        this.f57745Fz = "%ss后自动进入";
        this.f57743FA = null;
        init(context);
    }

    private void init(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_interstitial_toast_layout, this);
        this.f57744Fy = (TextView) findViewById(C14385R.id.ksad_total_count_down_text);
    }

    /* JADX INFO: renamed from: au */
    public final void m62185au(int i) {
        if (this.f57743FA == null) {
            this.f57743FA = new Runnable() { // from class: com.kwad.components.ad.reward.widget.KsToastView.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (KsToastView.this.countDown == 0) {
                        return;
                    }
                    KsToastView ksToastView = KsToastView.this;
                    ksToastView.m62181R(ksToastView.countDown);
                    KsToastView.m62184b(KsToastView.this);
                    KsToastView.this.postDelayed(this, 1000L);
                }
            };
        }
        this.countDown = 3;
        post(this.f57743FA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m62181R(int i) {
        this.f57744Fy.setText(String.format(this.f57745Fz, Integer.valueOf(i)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f57743FA);
    }
}
