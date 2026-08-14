package p007cj.mobile.p013jt.common.video;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.core.JuTuiAssets;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2395m0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f3448a;

    /* JADX INFO: renamed from: b */
    public ImageView f3449b;

    /* JADX INFO: renamed from: c */
    public ImageView f3450c;

    /* JADX INFO: renamed from: d */
    public boolean f3451d;

    /* JADX INFO: renamed from: e */
    public boolean f3452e;

    /* JADX INFO: renamed from: f */
    public boolean f3453f;

    /* JADX INFO: renamed from: g */
    public boolean f3454g;

    /* JADX INFO: renamed from: h */
    public InterfaceC2393l0 f3455h;

    public C2395m0(Context context) {
        super(context);
        this.f3451d = true;
        this.f3452e = false;
        this.f3453f = false;
        this.f3454g = false;
        m1600a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1600a() {
        C2168a.m1336a("VideoControlOverlay", "init");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#00000000"));
        setBackground(gradientDrawable);
        this.f3450c = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.f3450c, layoutParams);
        ImageView imageView = new ImageView(getContext());
        this.f3448a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        this.f3448a.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_VIDEO_PLAY));
        int iM1518a = C2325j1.m1518a(getContext(), 12.0f);
        this.f3448a.setPadding(iM1518a, iM1518a, iM1518a, iM1518a);
        int iM1518a2 = C2325j1.m1518a(getContext(), 64.0f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iM1518a2, iM1518a2);
        layoutParams2.gravity = 17;
        if (this.f3452e) {
            this.f3448a.setVisibility(8);
        } else {
            this.f3448a.setVisibility(0);
        }
        this.f3448a.setOnClickListener(new ViewOnClickListenerC2387i0(this));
        addView(this.f3448a, layoutParams2);
        ImageView imageView2 = new ImageView(getContext());
        this.f3449b = imageView2;
        imageView2.setScaleType(scaleType);
        int iM1518a3 = C2325j1.m1518a(getContext(), 48.0f);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iM1518a3, iM1518a3);
        layoutParams3.gravity = 53;
        if (this.f3453f) {
            this.f3449b.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_VOLUME_OFF));
        } else {
            this.f3449b.setImageBitmap(JuTuiAssets.getAsset2Bitmap(getContext(), JuTuiAssets.IC_VOLUME_ON));
        }
        this.f3449b.setOnClickListener(new ViewOnClickListenerC2389j0(this));
        addView(this.f3449b, layoutParams3);
        if (this.f3451d) {
            return;
        }
        C2168a.m1336a("VideoControlOverlay", "showControls");
        this.f3451d = true;
        setVisibility(0);
        if (this.f3455h != null) {
            C2168a.m1336a("JuTuiVideoPlayer", "Control overlay visibility changed: true");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        C2168a.m1336a("VideoControlOverlay", "onMeasure: " + size + "x" + size2);
        setMeasuredDimension(size, size2);
    }

    public void setOnControlListener(InterfaceC2393l0 interfaceC2393l0) {
        this.f3455h = interfaceC2393l0;
    }
}
