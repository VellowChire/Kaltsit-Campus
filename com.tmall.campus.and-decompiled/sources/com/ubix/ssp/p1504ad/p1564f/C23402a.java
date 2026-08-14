package com.ubix.ssp.p1504ad.p1564f;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23414d;

/* JADX INFO: renamed from: com.ubix.ssp.ad.f.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23402a extends AbstractC23137b {

    /* JADX INFO: renamed from: l */
    private int f73274l;

    /* JADX INFO: renamed from: m */
    private int f73275m;

    /* JADX INFO: renamed from: n */
    private int f73276n;

    /* JADX INFO: renamed from: o */
    private int f73277o;

    /* JADX INFO: renamed from: p */
    private double f73278p;

    /* JADX INFO: renamed from: q */
    private InterfaceC23414d f73279q;

    public C23402a(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: o */
    private void m80522o() {
        C23200e c23200e = new C23200e(getContext());
        View imageView = new ImageView(getContext());
        View imageView2 = new ImageView(getContext());
        c23200e.setId(600001);
        imageView.setId(600002);
        imageView2.setId(600004);
        c23200e.setScaleType(ImageView.ScaleType.FIT_XY);
        c23200e.setSupportRound(false);
        addView(c23200e);
        addView(imageView);
        addView(imageView2);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78802a(Context context, Bundle bundle) {
        int iMin;
        double d;
        double d2;
        this.f73276n = C23326q.m80161a().m80174h(context);
        this.f73277o = C23326q.m80161a().m80169c(context);
        int i = bundle.getInt("AD_WIDTH");
        int i2 = bundle.getInt("AD_HEIGHT");
        double dM80168a = C23326q.m80161a().m80168a(context);
        this.f73278p = dM80168a;
        if (i == -1 && i2 == -2) {
            int i3 = (int) (dM80168a * 80.0d);
            this.f73275m = i3;
            this.f73274l = i3;
        } else {
            if (Math.min(i, i2) <= 60) {
                d = this.f73278p;
                d2 = 60.0d;
            } else if (Math.min(i, i2) >= 100) {
                d = this.f73278p;
                d2 = 100.0d;
            } else {
                this.f73274l = (int) (((double) Math.min(i, i2)) * this.f73278p);
                iMin = (int) (((double) Math.min(i, i2)) * this.f73278p);
                this.f73275m = iMin;
            }
            iMin = (int) (d * d2);
            this.f73274l = iMin;
            this.f73275m = iMin;
        }
        m80522o();
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public boolean mo78813a(Bundle bundle) {
        try {
            AbstractC23206e.m79414b().mo79399a(bundle.getStringArray("IMAGE_URL")[0], (ImageView) findViewById(600001), -1, null);
            ImageView imageView = (ImageView) findViewById(600002);
            ImageView imageView2 = (ImageView) findViewById(600004);
            if (imageView != null) {
                imageView.setImageDrawable(C23180l.m79245a("ubix/ic_logo_dark_bg.webp"));
            }
            if (imageView2 == null) {
                return true;
            }
            imageView2.setImageDrawable(C23180l.m79245a("ubix/ic_close_gray.webp"));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public InterfaceC23412b getInterface() {
        return this.f73279q;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            switch (childAt.getId()) {
                case 600001:
                    childAt.layout(0, 0, this.f73274l, this.f73275m);
                    break;
                case 600002:
                    double bottom = findViewById(600001).getBottom();
                    double d = this.f73278p;
                    childAt.layout(0, (int) (bottom - (6.36d * d)), (int) (d * 14.0d), findViewById(600001).getBottom());
                    break;
                case 600004:
                    childAt.layout((int) (((double) findViewById(600001).getRight()) - (this.f73278p * 12.0d)), findViewById(600001).getTop(), findViewById(600001).getRight(), (int) (((double) findViewById(600001).getTop()) + (this.f73278p * 12.0d)));
                    break;
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f73274l, this.f73275m);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public <T extends InterfaceC23412b> void setInnerListener(T t) {
        this.f73279q = (InterfaceC23414d) t;
    }
}
