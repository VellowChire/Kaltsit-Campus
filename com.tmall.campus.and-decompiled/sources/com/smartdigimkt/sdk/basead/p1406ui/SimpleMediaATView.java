package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18634h5;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleMediaATView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public int f69423a;

    /* JADX INFO: renamed from: b */
    public int f69424b;

    /* JADX INFO: renamed from: c */
    public int f69425c;

    /* JADX INFO: renamed from: d */
    public ImageView f69426d;

    /* JADX INFO: renamed from: e */
    public ImageView f69427e;

    /* JADX INFO: renamed from: f */
    public Bitmap f69428f;

    public SimpleMediaATView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m77801a(Bitmap bitmap) {
        int[] iArrM78053a = AbstractC19107d.m78053a(this.f69423a, this.f69424b, bitmap.getWidth() / bitmap.getHeight());
        ViewGroup.LayoutParams layoutParams = this.f69426d.getLayoutParams();
        layoutParams.width = iArrM78053a[0];
        layoutParams.height = iArrM78053a[1];
        this.f69426d.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            int i = layoutParams2.width == -2 ? iArrM78053a[0] : this.f69423a;
            int i2 = layoutParams2.height == -2 ? iArrM78053a[1] : this.f69424b;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (!childAt.equals(this.f69426d)) {
                    ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                    layoutParams3.width = i;
                    childAt.setLayoutParams(layoutParams3);
                    ViewGroup.LayoutParams layoutParams4 = childAt.getLayoutParams();
                    layoutParams4.height = i2;
                    childAt.setLayoutParams(layoutParams4);
                }
            }
        }
    }

    public void initView(AbstractC18074c abstractC18074c) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_simple_media_ad_view", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.f69425c = iMax;
        this.f69423a = iMax;
        this.f69424b = iMax;
        this.f69427e = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_simple_background", "id"));
        ImageView imageView = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_simple_main_image", "id"));
        this.f69426d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        String str = abstractC18074c.f66774f;
        try {
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), -1, -1, new C18634h5(this, str));
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.f69428f;
        if (bitmap == null) {
            if (size != 0 && size < this.f69423a) {
                this.f69423a = size;
            }
            if (size2 == 0 || size2 >= this.f69424b) {
                return;
            }
            this.f69424b = size2;
            return;
        }
        if (size == 0 || size >= this.f69423a) {
            z = false;
        } else {
            this.f69423a = size;
            z = true;
        }
        if (size2 != 0 && size2 < this.f69424b) {
            this.f69424b = size2;
        } else if (!z) {
            return;
        }
        m77801a(bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        boolean z;
        int i;
        Bitmap bitmap;
        super.setLayoutParams(layoutParams);
        int i2 = layoutParams.width;
        boolean z2 = true;
        if (i2 != -1 && i2 != -2) {
            if (this.f69423a != i2) {
                this.f69423a = i2;
                z = true;
            }
            i = layoutParams.height;
            if (i == -1 && i != -2) {
                if (this.f69424b != i) {
                    this.f69424b = i;
                }
                bitmap = this.f69428f;
                if (bitmap == null || !z2) {
                    return;
                }
                m77801a(bitmap);
                return;
            }
            this.f69424b = this.f69425c;
            z2 = z;
            bitmap = this.f69428f;
            if (bitmap == null) {
                return;
            } else {
                return;
            }
        }
        this.f69423a = this.f69425c;
        z = false;
        i = layoutParams.height;
        if (i == -1) {
            this.f69424b = this.f69425c;
            z2 = z;
        }
        bitmap = this.f69428f;
        if (bitmap == null) {
        }
    }

    public SimpleMediaATView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleMediaATView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
