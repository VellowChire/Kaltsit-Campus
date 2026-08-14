package com.kwad.components.p890ad.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.kwad.sdk.C14385R;

/* JADX INFO: loaded from: classes5.dex */
public class AppScoreView extends LinearLayout {

    /* JADX INFO: renamed from: NY */
    private ImageView f58411NY;

    /* JADX INFO: renamed from: NZ */
    private ImageView f58412NZ;

    public AppScoreView(Context context) {
        this(context, null);
    }

    public AppScoreView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppScoreView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        View.inflate(getContext(), C14385R.layout.ksad_app_score, this);
        this.f58411NY = (ImageView) findViewById(C14385R.id.ksad_score_fourth);
        this.f58412NZ = (ImageView) findViewById(C14385R.id.ksad_score_fifth);
    }

    public void setScore(float f) {
        double d = f;
        if (d > 4.5d) {
            this.f58411NY.setImageResource(C14385R.drawable.ksad_star_checked);
            this.f58412NZ.setImageResource(C14385R.drawable.ksad_star_checked);
            return;
        }
        if (d > 4.0d) {
            this.f58411NY.setImageResource(C14385R.drawable.ksad_star_checked);
            this.f58412NZ.setImageResource(C14385R.drawable.ksad_star_half);
            return;
        }
        if (d > 3.5d) {
            this.f58411NY.setImageResource(C14385R.drawable.ksad_star_checked);
            this.f58412NZ.setImageResource(C14385R.drawable.ksad_star_unchecked);
        } else if (d > 3.0d) {
            this.f58411NY.setImageResource(C14385R.drawable.ksad_star_half);
            this.f58412NZ.setImageResource(C14385R.drawable.ksad_star_unchecked);
        } else if (d == 3.0d) {
            this.f58411NY.setImageResource(C14385R.drawable.ksad_star_unchecked);
            this.f58412NZ.setImageResource(C14385R.drawable.ksad_star_unchecked);
        }
    }
}
