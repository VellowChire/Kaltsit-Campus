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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AlbumScaleItemView03 extends BaseAlbumScaleItemView {

    /* JADX INFO: renamed from: e */
    public ImageView f69586e;

    /* JADX INFO: renamed from: f */
    public ImageView f69587f;

    /* JADX INFO: renamed from: g */
    public ImageView f69588g;

    /* JADX INFO: renamed from: h */
    public ImageView f69589h;

    /* JADX INFO: renamed from: i */
    public ImageView f69590i;

    /* JADX INFO: renamed from: j */
    public ImageView f69591j;

    /* JADX INFO: renamed from: k */
    public ImageView f69592k;

    public AlbumScaleItemView03(Context context) {
        this(context, null);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView
    /* JADX INFO: renamed from: a */
    public final int mo77815a(Context context) {
        return AbstractC19247k.m78322a(context, "myoffer_scale_third", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView
    public void initView(View view) {
        super.initView(view);
        Context context = getContext();
        this.f69586e = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_left_01", "id"));
        this.f69587f = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_left_02", "id"));
        this.f69588g = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_left_03", "id"));
        this.f69589h = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_left_04", "id"));
        this.f69590i = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_right_01", "id"));
        this.f69591j = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_right_02", "id"));
        this.f69592k = (ImageView) view.findViewById(AbstractC19247k.m78322a(context, "iv_right_03", "id"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView, com.smartdigimkt.p1415u1.InterfaceC19012l
    public void setBitmapResources(List<Bitmap> list) {
        if (list == null || list.size() < 4) {
            return;
        }
        ImageView imageView = this.f69586e;
        if (imageView != null) {
            imageView.setImageBitmap(list.get(2));
        }
        ImageView imageView2 = this.f69587f;
        if (imageView2 != null) {
            imageView2.setImageBitmap(list.get(0));
        }
        ImageView imageView3 = this.f69588g;
        if (imageView3 != null) {
            imageView3.setImageBitmap(list.get(3));
        }
        ImageView imageView4 = this.f69589h;
        if (imageView4 != null) {
            imageView4.setImageBitmap(list.get(0));
        }
        ImageView imageView5 = this.f69590i;
        if (imageView5 != null) {
            imageView5.setImageBitmap(list.get(1));
        }
        ImageView imageView6 = this.f69591j;
        if (imageView6 != null) {
            imageView6.setImageBitmap(list.get(2));
        }
        ImageView imageView7 = this.f69592k;
        if (imageView7 != null) {
            imageView7.setImageBitmap(list.get(3));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.scale.BaseAlbumScaleItemView, com.smartdigimkt.p1415u1.InterfaceC19012l
    public void start() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        if (this.f69600a == null) {
            this.f69600a = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            if (this.f69602c) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69588g, "translationX", 0.0f, -dip2px(20.0f));
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f69588g, "translationY", 0.0f, dip2px(15.0f));
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69590i, "translationX", 0.0f, dip2px(15.0f));
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f69590i, "translationY", 0.0f, dip2px(15.0f));
            }
            arrayList.add(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, this.f69601b);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, this.f69601b);
            arrayList.add(objectAnimatorOfFloat3);
            arrayList.add(objectAnimatorOfFloat4);
            this.f69600a.setDuration(4000L);
            this.f69600a.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f69600a.playTogether(arrayList);
            long j = this.f69603d;
            if (j > 0) {
                this.f69600a.setStartDelay(j);
            }
        }
        this.f69600a.start();
    }

    public AlbumScaleItemView03(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlbumScaleItemView03(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
