package com.byazt.p440im;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, 1031})
public class TTRatingBar2 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public LinearLayout f36859a;

    /* JADX INFO: renamed from: dt */
    public int f36860dt;

    /* JADX INFO: renamed from: g */
    public int f36861g;

    /* JADX INFO: renamed from: i */
    public double f36862i;

    /* JADX INFO: renamed from: mj */
    public int f36863mj;

    /* JADX INFO: renamed from: t */
    public int f36864t;

    /* JADX INFO: renamed from: vf */
    public LinearLayout f36865vf;

    /* JADX INFO: renamed from: w */
    public int f36866w;

    /* JADX INFO: renamed from: y */
    public int f36867y;

    public TTRatingBar2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36865vf = new LinearLayout(getContext());
        this.f36859a = new LinearLayout(getContext());
        this.f36865vf.setOrientation(0);
        this.f36865vf.setGravity(GravityCompat.START);
        this.f36859a.setOrientation(0);
        this.f36859a.setGravity(GravityCompat.START);
    }

    public void setRating(double d) {
        this.f36862i = d;
    }

    /* JADX INFO: renamed from: vf */
    public void m38341vf(int i, int i2) {
        this.f36864t = i2;
        this.f36860dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m38340vf() {
        removeAllViews();
        C8819lg.m41043vf(getContext(), "tt_ratingbar_full_star2", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.im.TTRatingBar2.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(TTRatingBar2.this.getContext().getResources(), bitmap);
                for (int i = 0; i < 5; i++) {
                    ImageView starImageView = TTRatingBar2.this.getStarImageView();
                    starImageView.setImageDrawable(bitmapDrawable);
                    TTRatingBar2.this.f36859a.addView(starImageView);
                }
            }
        }, 320);
        C8819lg.m41043vf(getContext(), "tt_ratingbar_empty_star2", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.im.TTRatingBar2.2
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(TTRatingBar2.this.getContext().getResources(), bitmap);
                for (int i = 0; i < 5; i++) {
                    ImageView starImageView = TTRatingBar2.this.getStarImageView();
                    starImageView.setImageDrawable(bitmapDrawable);
                    TTRatingBar2.this.f36865vf.addView(starImageView);
                }
            }
        }, 320);
        addView(this.f36865vf);
        addView(this.f36859a);
        requestLayout();
    }

    /* JADX INFO: renamed from: vf */
    public void m38342vf(int i, int i2, int i3, int i4) {
        this.f36866w = i;
        this.f36863mj = i2;
        this.f36867y = i3;
        this.f36861g = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f36864t, this.f36860dt);
        layoutParams.leftMargin = this.f36866w;
        layoutParams.topMargin = this.f36863mj;
        layoutParams.rightMargin = this.f36867y;
        layoutParams.bottomMargin = this.f36861g;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f36865vf.measure(i, i2);
        double dFloor = Math.floor(this.f36862i);
        int i3 = this.f36866w;
        int i4 = this.f36867y + i3;
        int i5 = this.f36864t;
        this.f36859a.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (i4 + i5)) * dFloor) + ((double) i3) + ((this.f36862i - dFloor) * ((double) i5))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f36865vf.getMeasuredHeight(), 1073741824));
    }
}
