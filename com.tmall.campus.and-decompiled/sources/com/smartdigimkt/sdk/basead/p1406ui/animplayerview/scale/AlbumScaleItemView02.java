package com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumScaleItemView02 extends BaseAlbumScaleItemView {

    /* JADX INFO: renamed from: e */
    public ImageView f69583e;

    /* JADX INFO: renamed from: f */
    public ImageView f69584f;

    /* JADX INFO: renamed from: g */
    public ImageView f69585g;

    public AlbumScaleItemView02(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView
    /* JADX INFO: renamed from: a */
    public final int mo77815a(Context context) {
        return AbstractC19247k.m78322a(context, "myoffer_scale_second", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView
    public void initView(View view) {
        super.initView(view);
        Context context = getContext();
        this.f69583e = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_left", "id"));
        this.f69584f = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_right_top", "id"));
        this.f69585g = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_right_bottom", "id"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView, com.smartdigimkt.p1415u1.InterfaceC19012l
    public void setBitmapResources(List<Bitmap> list) {
        if (list == null || list.size() < 4) {
            return;
        }
        ImageView imageView = this.f69584f;
        if (imageView != null) {
            imageView.setImageBitmap(list.get(0));
        }
        ImageView imageView2 = this.f69583e;
        if (imageView2 != null) {
            imageView2.setImageBitmap(list.get(1));
        }
        ImageView imageView3 = this.f69585g;
        if (imageView3 != null) {
            imageView3.setImageBitmap(list.get(3));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView, com.smartdigimkt.p1415u1.InterfaceC19012l
    public void start() {
        if (this.f69600a == null) {
            this.f69600a = new AnimatorSet();
            ImageView imageView = this.f69583e;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", 0.0f, -(imageView.getX() + this.f69583e.getWidth()));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f69583e, "translationY", 0.0f, (float) (-Math.cos(r6.getY())));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f69584f, "translationX", 0.0f, getScreenWidth() - this.f69584f.getX());
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f69584f, "translationY", 0.0f, (float) (-Math.cos(r9.getY())));
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f69585g, "translationX", 0.0f, getScreenWidth() - this.f69585g.getX());
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f69585g, "translationY", 0.0f, (float) Math.cos(getScreenHeight() - this.f69585g.getY()));
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 5.0f);
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 5.0f);
            this.f69600a.setDuration(2000L);
            this.f69600a.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f69600a.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat8);
            long j = this.f69603d;
            if (j > 0) {
                this.f69600a.setStartDelay(j);
            }
        }
        this.f69600a.start();
    }

    public AlbumScaleItemView02(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlbumScaleItemView02(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
