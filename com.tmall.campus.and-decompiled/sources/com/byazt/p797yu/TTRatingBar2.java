package com.byazt.p797yu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p777xt.C10839z;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1031})
public class TTRatingBar2 extends FrameLayout {

    /* JADX INFO: renamed from: mj */
    public static final int f50357mj = (C10839z.m52968a("", 0.0f, true)[1] / 2) + 1;

    /* JADX INFO: renamed from: y */
    public static final int f50358y = (C10839z.m52968a("", 0.0f, true)[1] / 2) + 3;

    /* JADX INFO: renamed from: a */
    public LinearLayout f50359a;

    /* JADX INFO: renamed from: dt */
    public float f50360dt;

    /* JADX INFO: renamed from: i */
    public double f50361i;

    /* JADX INFO: renamed from: t */
    public float f50362t;

    /* JADX INFO: renamed from: vf */
    public LinearLayout f50363vf;

    /* JADX INFO: renamed from: w */
    public float f50364w;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f50363vf = new LinearLayout(getContext());
        this.f50359a = new LinearLayout(getContext());
        this.f50363vf.setOrientation(0);
        this.f50363vf.setGravity(GravityCompat.START);
        this.f50359a.setOrientation(0);
        this.f50359a.setGravity(GravityCompat.START);
    }

    /* JADX INFO: renamed from: vf */
    public void m53707vf(double d, final int i, int i2, int i3) {
        float f = i2;
        this.f50362t = (int) C11201y.m54954t(getContext(), f);
        this.f50360dt = (int) C11201y.m54954t(getContext(), f);
        this.f50361i = d;
        this.f50364w = i3;
        removeAllViews();
        C8819lg.m41043vf(getContext(), "tt_star", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.yu.TTRatingBar2.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(TTRatingBar2.this.getContext().getResources(), bitmap);
                for (int i4 = 0; i4 < 5; i4++) {
                    ImageView starImageView = TTRatingBar2.this.getStarImageView();
                    starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
                    starImageView.setImageDrawable(bitmapDrawable);
                    TTRatingBar2.this.f50359a.addView(starImageView);
                }
            }
        }, 320);
        C8819lg.m41043vf(getContext(), "tt_star_thick", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.yu.TTRatingBar2.2
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(TTRatingBar2.this.getContext().getResources(), bitmap);
                for (int i4 = 0; i4 < 5; i4++) {
                    ImageView starImageView = TTRatingBar2.this.getStarImageView();
                    starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    starImageView.setImageDrawable(bitmapDrawable);
                    TTRatingBar2.this.f50363vf.addView(starImageView);
                }
            }
        }, 320);
        addView(this.f50363vf);
        addView(this.f50359a);
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.f50362t, (int) this.f50360dt));
        imageView.setPadding(1, f50357mj, 1, f50358y);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f50363vf.measure(i, i2);
        double d = this.f50361i;
        float f = this.f50362t;
        this.f50359a.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) d) * f) + 1.0f)) + (((double) (f - 2.0f)) * (d - ((double) ((int) d))))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f50363vf.getMeasuredHeight(), 1073741824));
        if (this.f50364w > 0.0f) {
            this.f50363vf.setPadding(0, ((int) (r7.getMeasuredHeight() - this.f50364w)) / 2, 0, 0);
            this.f50359a.setPadding(0, ((int) (this.f50363vf.getMeasuredHeight() - this.f50364w)) / 2, 0, 0);
        }
    }
}
