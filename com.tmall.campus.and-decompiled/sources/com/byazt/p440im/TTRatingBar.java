package com.byazt.p440im;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, 1964})
public class TTRatingBar extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public int f36852a;

    /* JADX INFO: renamed from: dt */
    public float f36853dt;

    /* JADX INFO: renamed from: i */
    public float f36854i;

    /* JADX INFO: renamed from: t */
    public float f36855t;

    /* JADX INFO: renamed from: vf */
    public int f36856vf;

    public TTRatingBar(Context context) {
        super(context);
        this.f36856vf = 5;
        this.f36852a = 0;
        m38337vf(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m38337vf(Context context) {
        setOrientation(0);
        this.f36855t = m38335vf(context, 15.0f);
        this.f36853dt = m38335vf(context, 15.0f);
        this.f36854i = m38335vf(context, 5.0f);
    }

    /* JADX INFO: renamed from: vf */
    private int m38335vf(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public int getStarFillNum() {
        return this.f36856vf;
    }

    public void setStarFillNum(int i) {
        this.f36856vf = i;
    }

    public int getStarEmptyNum() {
        return this.f36852a;
    }

    public void setStarEmptyNum(int i) {
        this.f36852a = i;
    }

    public float getStarImageWidth() {
        return this.f36855t;
    }

    public void setStarImageWidth(float f) {
        this.f36855t = f;
    }

    public float getStarImageHeight() {
        return this.f36853dt;
    }

    public void setStarImageHeight(float f) {
        this.f36853dt = f;
    }

    public float getStarImagePadding() {
        return this.f36854i;
    }

    public void setStarImagePadding(float f) {
        this.f36854i = f;
    }

    /* JADX INFO: renamed from: vf */
    public void m38338vf() {
        removeAllViews();
        C8819lg.m41043vf(getContext(), "tt_star_full_bg", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.im.TTRatingBar.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(TTRatingBar.this.getContext().getResources(), bitmap);
                for (int i = 0; i < TTRatingBar.this.getStarFillNum(); i++) {
                    ImageView starImageView = TTRatingBar.this.getStarImageView();
                    starImageView.setImageDrawable(bitmapDrawable);
                    TTRatingBar.this.addView(starImageView);
                }
                TTRatingBar.this.m38333a();
            }
        }, 320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38333a() {
        C8819lg.m41043vf(getContext(), "tt_star_empty_bg", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.im.TTRatingBar.2
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(TTRatingBar.this.getContext().getResources(), bitmap);
                for (int i = 0; i < TTRatingBar.this.getStarEmptyNum(); i++) {
                    ImageView starImageView = TTRatingBar.this.getStarImageView();
                    starImageView.setImageDrawable(bitmapDrawable);
                    TTRatingBar.this.addView(starImageView);
                }
            }
        }, 320);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(Math.round(this.f36855t), Math.round(this.f36853dt)));
        imageView.setPadding(0, 0, Math.round(this.f36854i), 0);
        return imageView;
    }
}
