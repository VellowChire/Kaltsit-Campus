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
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23172d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23318i;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23427e extends AbstractViewOnClickListenerC23424b {

    /* JADX INFO: renamed from: v */
    private int f73364v;

    /* JADX INFO: renamed from: w */
    private int f73365w;

    /* JADX INFO: renamed from: x */
    private Bitmap f73366x;

    /* JADX INFO: renamed from: y */
    private Rect f73367y;

    /* JADX INFO: renamed from: z */
    WindowManager f73368z;

    public C23427e(Context context, Bundle bundle) {
        super(context, bundle);
        this.f73366x = null;
        this.f73367y = new Rect();
        this.f73368z = null;
        this.f73364v = C23326q.m80161a().m80174h(getContext());
        this.f73365w = C23326q.m80161a().m80169c(getContext()) - C23312c.m80006e(getContext());
        setWillNotDraw(false);
        m80625e();
    }

    /* JADX INFO: renamed from: a */
    private void m80624a(Bitmap bitmap) {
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
            this.f73366x = C23318i.m80093a(bitmapCreateBitmap2, 50, true);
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
            int i3 = this.f73364v;
            int i4 = this.f73333c;
            int i5 = this.f73365w;
            int i6 = this.f73334d;
            this.f73367y = new Rect((i3 - i4) / 2, (i5 - i6) / 2, (i3 + i4) / 2, (i5 + i6) / 2);
            setLayoutParams(new RelativeLayout.LayoutParams(this.f73364v, this.f73365w));
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m80625e() {
        ((Activity) findViewById(400004).getContext()).getWindow().getDecorView().setDrawingCacheEnabled(true);
        m80624a(((Activity) findViewById(400004).getContext()).getWindow().getDecorView().getDrawingCache());
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    /* JADX INFO: renamed from: a */
    public boolean mo80613a(int i) {
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    public int getRealTemplateId() {
        return 6003;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            Bitmap bitmap = this.f73366x;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f73367y, (Paint) null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01f0 A[PHI: r6 r7 r8
  0x01f0: PHI (r6v23 int) = (r6v22 int), (r6v25 int) binds: [B:52:0x01e9, B:45:0x01c5] A[DONT_GENERATE, DONT_INLINE]
  0x01f0: PHI (r7v28 int) = (r7v27 int), (r7v30 int) binds: [B:52:0x01e9, B:45:0x01c5] A[DONT_GENERATE, DONT_INLINE]
  0x01f0: PHI (r8v24 int) = (r8v23 int), (r8v29 int) binds: [B:52:0x01e9, B:45:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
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
        int i13 = 0;
        while (i13 < getChildCount()) {
            View childAt = getChildAt(i13);
            switch (childAt.getId()) {
                case 400001:
                    i5 = i13;
                    int i14 = this.f73364v;
                    int i15 = (this.f73331a + i14) / 2;
                    int iMin = Math.min(i14, this.f73365w) / 16;
                    int i16 = this.f73340j * 4;
                    int i17 = i15 - (iMin + i16);
                    int i18 = this.f73365w;
                    int i19 = (i18 - this.f73334d) / 2;
                    int i20 = this.f73364v;
                    childAt.layout(i17, i19 + i16, ((this.f73331a + i20) / 2) - i16, i19 + (Math.min(i20, i18) / 16) + (this.f73340j * 4));
                    continue;
                    i13 = i5 + 1;
                    break;
                case 400002:
                    i5 = i13;
                    childAt.layout(((this.f73364v - this.f73331a) / 2) + (this.f73340j * 2), getAppInfoTop() - (i12 / 28), ((this.f73364v - this.f73331a) / 2) + (this.f73340j * 2) + (i12 / 12), getAppInfoTop());
                    continue;
                    i13 = i5 + 1;
                    break;
                case 400003:
                    i5 = i13;
                    View viewFindViewById = findViewById(400002);
                    childAt.layout(viewFindViewById.getRight() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById.getRight() + this.f73340j + getMeasuredWidth(), viewFindViewById.getTop() + ((viewFindViewById.getHeight() + childAt.getMeasuredHeight()) / 2));
                    continue;
                    i13 = i5 + 1;
                    break;
                case 400004:
                    i5 = i13;
                    int i21 = this.f73364v;
                    int i22 = this.f73331a;
                    int i23 = this.f73340j * 2;
                    int i24 = (this.f73365w - this.f73334d) / 2;
                    childAt.layout(((i21 - i22) / 2) + i23, i24 + i23, ((i21 + i22) / 2) - i23, (i24 + this.f73332b) - i23);
                    continue;
                    i13 = i5 + 1;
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
                    int i25 = (this.f73364v - this.f73331a) / 2;
                    if (getRealTemplateId() == 6003) {
                        measuredWidth = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i25;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(20.0f) : 0);
                        measuredWidth2 = i25 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        iM80160a2 = z2 ? C23326q.m80160a(20.0f) : 0;
                        childAt.layout(measuredWidth, iM80160a, measuredWidth2, top2 - iM80160a2);
                        continue;
                    } else {
                        measuredWidth = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i25;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(40.0f) : 0);
                        measuredWidth2 = i25 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        if (z2) {
                            iM80160a2 = C23326q.m80160a(40.0f);
                        }
                        childAt.layout(measuredWidth, iM80160a, measuredWidth2, top2 - iM80160a2);
                        continue;
                    }
                    i13 = i5 + 1;
                case 910301:
                    try {
                        i6 = (int) ((this.f73345o * 25.0d) / 2.0d);
                        int i26 = this.f73331a;
                        double d = i26;
                        i7 = (int) (d * 0.88d * 0.16d);
                        i8 = ((int) (((double) ((this.f73364v - i26) / 2)) + (d * 0.06d))) - i6;
                        appInfoTop = (((getAppInfoTop() - (i12 / 20)) - 50) - i7) - i6;
                        i9 = this.f73364v;
                        i10 = this.f73331a;
                        i5 = i13;
                    } catch (Exception e) {
                        e = e;
                        i5 = i13;
                    }
                    try {
                        childAt.layout(i8, appInfoTop, ((int) (((double) ((i9 + i10) / 2)) - (((double) i10) * 0.06d))) + i6, ((getAppInfoTop() - (i12 / 20)) - 50) + i6);
                        ((C23170b) childAt).m79149b();
                        int i27 = i6 * 2;
                        ((C23170b) childAt).m79148a(((int) (((double) this.f73331a) * 0.88d)) + i27, i7 + i27);
                        continue;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                    i13 = i5 + 1;
                    break;
                case 910401:
                    View viewFindViewById2 = findViewById(920101);
                    int i28 = (int) ((this.f73345o * 25.0d) / 2.0d);
                    int i29 = (int) (((double) (this.f73331a - (this.f73340j * 6))) * 0.212d);
                    int height = viewFindViewById2 != null ? viewFindViewById2.getHeight() : 0;
                    int i30 = this.f73364v;
                    int i31 = this.f73331a;
                    int i32 = (this.f73365w + this.f73334d) / 2;
                    double d2 = ((double) (height + (i12 / 20) + 50 + (i28 * 2) + i29)) * 1.6d;
                    childAt.layout((i30 - i31) / 2, (int) (((double) i32) - d2), (i30 + i31) / 2, i32);
                    ((C23172d) childAt).m79158a(this.f73331a, (int) d2);
                    break;
                case 920101:
                    int i33 = ((this.f73364v - this.f73331a) / 2) + (this.f73340j * 2);
                    int measuredHeight2 = ((this.f73365w + this.f73334d) / 2) - childAt.getMeasuredHeight();
                    int i34 = this.f73340j;
                    int i35 = i34 * 3;
                    childAt.layout(i33, measuredHeight2 - i35, ((this.f73364v + this.f73331a) / 2) - (i34 * 2), ((this.f73365w + this.f73334d) / 2) - i35);
                    childAt.getLayoutParams().width = this.f73331a - (this.f73340j * 4);
                    break;
                case 920301:
                    int i36 = (this.f73364v - this.f73331a) / 2;
                    int i37 = this.f73340j * 4;
                    childAt.layout(i36 + i37, ((this.f73365w - this.f73334d) / 2) + i37, i36 + C23326q.m80163b(20.0f) + (this.f73340j * 4), ((this.f73365w - this.f73334d) / 2) + C23326q.m80163b(12.0f) + (this.f73340j * 4));
                    break;
            }
            i5 = i13;
            i13 = i5 + 1;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iM80173g;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f73368z == null) {
            this.f73368z = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
        }
        int orientation = this.f73368z.getDefaultDisplay().getOrientation();
        m80620a(this.f73339i);
        if (orientation == 1 || orientation == 3) {
            this.f73364v = C23326q.m80161a().m80172f(getContext());
            iM80173g = C23326q.m80161a().m80173g(getContext());
        } else {
            this.f73364v = C23326q.m80161a().m80174h(getContext());
            iM80173g = C23326q.m80161a().m80169c(getContext());
        }
        this.f73365w = iM80173g - C23312c.m80006e(getContext());
        int i5 = this.f73364v;
        int i6 = this.f73333c;
        int i7 = this.f73365w;
        int i8 = this.f73334d;
        this.f73367y = new Rect((i5 - i6) / 2, (i7 - i8) / 2, (i5 + i6) / 2, (i7 + i8) / 2);
    }
}
