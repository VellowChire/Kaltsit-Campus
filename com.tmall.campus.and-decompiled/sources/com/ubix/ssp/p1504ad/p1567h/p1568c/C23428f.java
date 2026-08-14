package com.ubix.ssp.p1504ad.p1567h.p1568c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23172d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23318i;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23428f extends AbstractViewOnClickListenerC23424b {

    /* JADX INFO: renamed from: v */
    private int f73369v;

    /* JADX INFO: renamed from: w */
    private int f73370w;

    /* JADX INFO: renamed from: x */
    private Bitmap f73371x;

    /* JADX INFO: renamed from: y */
    private Rect f73372y;

    /* JADX INFO: renamed from: z */
    WindowManager f73373z;

    public C23428f(Context context, Bundle bundle) {
        super(context, bundle);
        this.f73371x = null;
        this.f73372y = new Rect();
        this.f73373z = null;
        this.f73369v = C23326q.m80161a().m80174h(getContext());
        this.f73370w = C23326q.m80161a().m80169c(getContext()) - C23312c.m80006e(getContext());
        setWillNotDraw(false);
        m80627e();
    }

    /* JADX INFO: renamed from: a */
    private void m80626a(Bitmap bitmap) {
        if (bitmap != null && bitmap.getWidth() - this.f73333c >= 0 && bitmap.getHeight() - this.f73334d >= 0) {
            int width = (bitmap.getWidth() - this.f73333c) / 2;
            int height = bitmap.getHeight();
            int i = this.f73334d;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, width, (height - i) / 2, this.f73333c, i);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f73333c, this.f73334d, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Rect rect = new Rect(0, 0, this.f73333c, this.f73334d);
            canvas.drawRoundRect(new RectF(rect), 12.0f, 12.0f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmapCreateBitmap, rect, rect, paint);
            this.f73371x = C23318i.m80093a(bitmapCreateBitmap2, 50, true);
            Drawable drawableM79972a = C23312c.m79972a(getContext(), Color.parseColor("#A6020202"), 12);
            drawableM79972a.setBounds(0, 0, this.f73333c, this.f73334d);
            drawableM79972a.draw(canvas);
            GradientDrawable gradientDrawableM79976a = C23312c.m79976a(Color.parseColor("#CCC9C9C9"), Color.parseColor("#6BEDEDED"), 12, GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawableM79976a.setBounds(0, 0, this.f73333c, this.f73334d);
            gradientDrawableM79976a.draw(canvas);
            GradientDrawable gradientDrawableM79975a = C23312c.m79975a(Color.parseColor("#00000000"), Color.parseColor("#40000000"), 12);
            int i2 = this.f73334d;
            gradientDrawableM79975a.setBounds(0, i2 - 100, this.f73333c, i2);
            gradientDrawableM79975a.draw(canvas);
            ((Activity) findViewById(400004).getContext()).getWindow().getDecorView().setDrawingCacheEnabled(false);
            ((Activity) findViewById(400004).getContext()).getWindow().getDecorView().destroyDrawingCache();
            int i3 = this.f73369v;
            int i4 = this.f73333c;
            int i5 = this.f73370w;
            int i6 = this.f73334d;
            this.f73372y = new Rect((i3 - i4) / 2, (i5 - i6) / 2, (i3 + i4) / 2, (i5 + i6) / 2);
            setLayoutParams(new RelativeLayout.LayoutParams(this.f73369v, this.f73370w));
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m80627e() {
        ((Activity) findViewById(400004).getContext()).getWindow().getDecorView().setDrawingCacheEnabled(true);
        m80626a(((Activity) findViewById(400004).getContext()).getWindow().getDecorView().getDrawingCache());
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    /* JADX INFO: renamed from: a */
    public boolean mo80613a(int i) {
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    public int getRealTemplateId() {
        return 6013;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            Bitmap bitmap = this.f73371x;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f73372y, (Paint) null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f1 A[PHI: r6 r7 r8
  0x01f1: PHI (r6v45 int) = (r6v44 int), (r6v47 int) binds: [B:53:0x01ea, B:46:0x01c6] A[DONT_GENERATE, DONT_INLINE]
  0x01f1: PHI (r7v38 int) = (r7v37 int), (r7v40 int) binds: [B:53:0x01ea, B:46:0x01c6] A[DONT_GENERATE, DONT_INLINE]
  0x01f1: PHI (r8v40 int) = (r8v39 int), (r8v45 int) binds: [B:53:0x01ea, B:46:0x01c6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int appInfoTop;
        int i9;
        int i10;
        boolean z2;
        int measuredWidth;
        int iM80160a;
        int measuredWidth2;
        int iM80160a2;
        super.onLayout(z, i, i2, i3, i4);
        int i11 = this.f73331a;
        if (getResources().getConfiguration().orientation == 2) {
            i11 = this.f73332b;
        }
        int i12 = i11;
        for (int i13 = 0; i13 < getChildCount(); i13 = i5 + 1) {
            View childAt = getChildAt(i13);
            switch (childAt.getId()) {
                case 400001:
                    i5 = i13;
                    int i14 = this.f73369v;
                    int i15 = (this.f73331a + i14) / 2;
                    int iMin = Math.min(i14, this.f73370w) / 16;
                    int i16 = this.f73340j * 4;
                    int i17 = i15 - (iMin + i16);
                    int i18 = this.f73370w;
                    int i19 = (i18 - this.f73334d) / 2;
                    int i20 = this.f73369v;
                    childAt.layout(i17, i19 + i16, ((this.f73331a + i20) / 2) - i16, i19 + (Math.min(i20, i18) / 16) + (this.f73340j * 4));
                    break;
                case 400002:
                    i5 = i13;
                    childAt.layout(((this.f73369v - this.f73331a) / 2) + (this.f73340j * 2), getAppInfoTop() - (i12 / 28), ((this.f73369v - this.f73331a) / 2) + (this.f73340j * 2) + (i12 / 12), getAppInfoTop());
                    break;
                case 400003:
                    i5 = i13;
                    View viewFindViewById = findViewById(400002);
                    childAt.layout(viewFindViewById.getRight() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById.getRight() + this.f73340j + getMeasuredWidth(), viewFindViewById.getTop() + ((viewFindViewById.getHeight() + childAt.getMeasuredHeight()) / 2));
                    break;
                case 400004:
                    i5 = i13;
                    int i21 = this.f73369v;
                    int i22 = this.f73331a;
                    int i23 = this.f73340j * 2;
                    int i24 = (this.f73370w - this.f73334d) / 2;
                    childAt.layout(((i21 - i22) / 2) + i23, i24 + i23, ((i21 + i22) / 2) - i23, (i24 + this.f73332b) - i23);
                    break;
                case 400007:
                    i5 = i13;
                    if (this.f73349s) {
                        int iM80163b = ((this.f73369v - this.f73331a) / 2) + (this.f73340j * 6) + C23326q.m80163b(20.0f);
                        int i25 = this.f73370w;
                        int i26 = ((i25 - this.f73334d) / 2) + (this.f73340j * 4);
                        int i27 = this.f73369v;
                        int iMin2 = ((i27 - this.f73331a) / 2) + (Math.min(i27, i25) / 16) + C23326q.m80163b(20.0f) + (this.f73340j * 6);
                        int i28 = this.f73370w;
                        childAt.layout(iM80163b, i26, iMin2, ((i28 - this.f73334d) / 2) + (Math.min(this.f73369v, i28) / 16) + (this.f73340j * 4));
                    } else {
                        int i29 = this.f73369v;
                        int i30 = (i29 - this.f73331a) / 2;
                        int i31 = this.f73340j * 4;
                        int i32 = i30 + i31;
                        int i33 = this.f73370w;
                        int i34 = ((i33 - this.f73334d) / 2) + i31;
                        int iMin3 = i30 + (Math.min(i29, i33) / 16) + (this.f73340j * 4);
                        int i35 = this.f73370w;
                        childAt.layout(i32, i34, iMin3, ((i35 - this.f73334d) / 2) + (Math.min(this.f73369v, i35) / 16) + (this.f73340j * 4));
                    }
                    break;
                case 400008:
                    i5 = i13;
                    childAt.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    int i36 = this.f73331a;
                    int i37 = this.f73340j * 2;
                    layoutParams.width = i36 - i37;
                    layoutParams.height = this.f73332b - i37;
                    int i212 = this.f73369v;
                    int i222 = this.f73331a;
                    int i232 = this.f73340j * 2;
                    int i242 = (this.f73370w - this.f73334d) / 2;
                    childAt.layout(((i212 - i222) / 2) + i232, i242 + i232, ((i212 + i222) / 2) - i232, (i242 + this.f73332b) - i232);
                    break;
                case 910100:
                case 910200:
                    i5 = i13;
                    int top2 = findViewById(400002) != null ? findViewById(400002).getTop() : i4;
                    if (findViewById(910301) != null) {
                        top2 = findViewById(910301).getTop();
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (findViewById(400004) != null) {
                        findViewById(400004).getBottom();
                    }
                    int measuredHeight = top2 - childAt.getMeasuredHeight();
                    int i38 = (this.f73369v - this.f73331a) / 2;
                    if (getRealTemplateId() == 6003) {
                        measuredWidth = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i38;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(20.0f) : 0);
                        measuredWidth2 = i38 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        iM80160a2 = z2 ? C23326q.m80160a(20.0f) : 0;
                        childAt.layout(measuredWidth, iM80160a, measuredWidth2, top2 - iM80160a2);
                    } else {
                        measuredWidth = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i38;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(40.0f) : 0);
                        measuredWidth2 = i38 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        if (z2) {
                            iM80160a2 = C23326q.m80160a(40.0f);
                        }
                        childAt.layout(measuredWidth, iM80160a, measuredWidth2, top2 - iM80160a2);
                    }
                    break;
                case 910301:
                    try {
                        i6 = (int) ((this.f73345o * 25.0d) / 2.0d);
                        int i39 = this.f73331a;
                        double d = i39;
                        i7 = (int) (d * 0.88d * 0.16d);
                        i8 = ((int) (((double) ((this.f73369v - i39) / 2)) + (d * 0.06d))) - i6;
                        appInfoTop = (((getAppInfoTop() - (i12 / 20)) - 50) - i7) - i6;
                        i9 = this.f73369v;
                        i10 = this.f73331a;
                        i5 = i13;
                    } catch (Exception e) {
                        e = e;
                        i5 = i13;
                    }
                    try {
                        childAt.layout(i8, appInfoTop, ((int) (((double) ((i9 + i10) / 2)) - (((double) i10) * 0.06d))) + i6, ((getAppInfoTop() - (i12 / 20)) - 50) + i6);
                        ((C23170b) childAt).m79149b();
                        int i40 = i6 * 2;
                        ((C23170b) childAt).m79148a(((int) (((double) this.f73331a) * 0.88d)) + i40, i7 + i40);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                    break;
                case 910401:
                    View viewFindViewById2 = findViewById(920101);
                    int i41 = (int) ((this.f73345o * 25.0d) / 2.0d);
                    int i42 = (int) (((double) (this.f73331a - (this.f73340j * 6))) * 0.212d);
                    int height = viewFindViewById2 != null ? viewFindViewById2.getHeight() : 0;
                    int i43 = this.f73369v;
                    int i44 = this.f73331a;
                    int i45 = (this.f73370w + this.f73334d) / 2;
                    double d2 = ((double) (height + (i12 / 20) + 50 + (i41 * 2) + i42)) * 1.6d;
                    childAt.layout((i43 - i44) / 2, (int) (((double) i45) - d2), (i43 + i44) / 2, i45);
                    ((C23172d) childAt).m79158a(this.f73331a, (int) d2);
                    i5 = i13;
                    break;
                case 920101:
                    int i46 = ((this.f73369v - this.f73331a) / 2) + (this.f73340j * 2);
                    int measuredHeight2 = ((this.f73370w + this.f73334d) / 2) - childAt.getMeasuredHeight();
                    int i47 = this.f73340j;
                    int i48 = i47 * 3;
                    childAt.layout(i46, measuredHeight2 - i48, ((this.f73369v + this.f73331a) / 2) - (i47 * 2), ((this.f73370w + this.f73334d) / 2) - i48);
                    childAt.getLayoutParams().width = this.f73331a - (this.f73340j * 4);
                    i5 = i13;
                    break;
                case 920301:
                    int i49 = (this.f73369v - this.f73331a) / 2;
                    int i50 = this.f73340j * 4;
                    childAt.layout(i49 + i50, ((this.f73370w - this.f73334d) / 2) + i50, i49 + C23326q.m80163b(20.0f) + (this.f73340j * 4), ((this.f73370w - this.f73334d) / 2) + C23326q.m80163b(12.0f) + (this.f73340j * 4));
                    i5 = i13;
                    break;
                default:
                    i5 = i13;
                    break;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iM80173g;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f73373z == null) {
            this.f73373z = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
        }
        int orientation = this.f73373z.getDefaultDisplay().getOrientation();
        m80620a(this.f73339i);
        if (orientation == 1 || orientation == 3) {
            this.f73369v = C23326q.m80161a().m80172f(getContext());
            iM80173g = C23326q.m80161a().m80173g(getContext());
        } else {
            this.f73369v = C23326q.m80161a().m80174h(getContext());
            iM80173g = C23326q.m80161a().m80169c(getContext());
        }
        this.f73370w = iM80173g - C23312c.m80006e(getContext());
        int i5 = this.f73369v;
        int i6 = this.f73333c;
        int i7 = this.f73370w;
        int i8 = this.f73334d;
        this.f73372y = new Rect((i5 - i6) / 2, (i7 - i8) / 2, (i5 + i6) / 2, (i7 + i8) / 2);
    }
}
