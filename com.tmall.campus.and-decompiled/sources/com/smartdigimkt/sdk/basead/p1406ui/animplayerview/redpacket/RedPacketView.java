package com.smartdigimkt.sdk.basead.p1406ui.animplayerview.redpacket;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.smartdigimkt.p1421v1.C19102b;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class RedPacketView extends View {
    public static final String TAG = "RedPacketView";

    /* JADX INFO: renamed from: a */
    public double f69558a;

    /* JADX INFO: renamed from: b */
    public double f69559b;

    /* JADX INFO: renamed from: c */
    public final Matrix f69560c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f69561d;

    /* JADX INFO: renamed from: e */
    public final HashMap f69562e;

    /* JADX INFO: renamed from: f */
    public ArrayList f69563f;

    /* JADX INFO: renamed from: g */
    public final Paint f69564g;

    /* JADX INFO: renamed from: h */
    public int f69565h;

    /* JADX INFO: renamed from: i */
    public int f69566i;

    /* JADX INFO: renamed from: j */
    public int f69567j;

    /* JADX INFO: renamed from: k */
    public int f69568k;

    /* JADX INFO: renamed from: l */
    public int f69569l;

    /* JADX INFO: renamed from: m */
    public Bitmap f69570m;

    /* JADX INFO: renamed from: n */
    public boolean f69571n;

    /* JADX INFO: renamed from: o */
    public final Random f69572o;

    public RedPacketView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m77814a(C19102b c19102b, int i) {
        int i2;
        Object obj;
        if (c19102b.f70372b <= 0 || (i2 = c19102b.f70373c) <= 0) {
            return;
        }
        int i3 = i % 4;
        if (i3 == 0) {
            i3 = (i / 4) * 9;
        } else if (i3 == 1) {
            i3 = ((i / 4) * 9) + 2;
        } else if (i3 == 2) {
            i3 = ((i / 4) * 9) + 4;
        } else if (i3 == 3) {
            i3 = ((i / 4) * 9) + 8;
        }
        int i4 = this.f69566i;
        int i5 = i3 / i4;
        int i6 = i3 % i4;
        int i7 = this.f69568k / i4;
        int i8 = this.f69569l / this.f69567j;
        c19102b.f70375e = (i6 * i7) + ((i7 - r0) >> 1);
        int iNextInt = this.f69572o.nextInt(21) - 10;
        int i9 = i2 / 3;
        int iNextInt2 = this.f69572o.nextInt(i9) + i9;
        if (i5 > 0 && (obj = this.f69562e.get(Integer.valueOf(i3 - this.f69566i))) != null) {
            float fFloatValue = ((Float) obj).floatValue() + iNextInt2 + iNextInt;
            c19102b.f70376f = fFloatValue;
            if ((this.f69569l - fFloatValue) - AbstractC19247k.m78321a(getContext(), 5) < i2) {
                if (this.f69563f == null) {
                    this.f69563f = new ArrayList();
                }
                this.f69563f.add(Integer.valueOf(i));
            }
        }
        if (c19102b.f70376f == 0.0f) {
            c19102b.f70376f = (i5 * i8) + iNextInt2 + iNextInt;
        }
        float f = i2;
        if (c19102b.f70376f + f > this.f69569l) {
            c19102b.f70376f = (r4 - i2) - AbstractC19247k.m78321a(getContext(), 5);
        }
        if (c19102b.f70376f < 0.0f) {
            c19102b.f70376f = i2 >> 1;
        }
        this.f69562e.put(Integer.valueOf(i3), Float.valueOf(c19102b.f70376f + f));
    }

    public void initRedPacketList(Bitmap bitmap) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        this.f69570m = bitmap;
        if ((bitmap == null || !bitmap.isRecycled()) && !this.f69571n) {
            this.f69571n = true;
            try {
                if (this.f69570m == null) {
                    this.f69570m = BitmapFactory.decodeResource(getResources(), AbstractC19247k.m78322a(getContext(), "myoffer_icon_red_packet", "drawable"));
                }
                bitmap2 = this.f69570m;
            } catch (Exception e) {
                Log.e(TAG, "initRedPacketList failed: " + e.getMessage());
            }
            if (bitmap2 == null) {
                Log.e(TAG, "redPacketBitmap is null, decodeResource failed.");
                return;
            }
            int height = (int) (((double) this.f69569l) / (((((double) this.f69568k) * this.f69559b) * ((double) bitmap2.getHeight())) / ((double) bitmap2.getWidth())));
            this.f69567j = height;
            this.f69566i = 3;
            int i = (height * 12) / 9;
            this.f69565h = i;
            if (i <= 0 || height <= 0) {
                return;
            }
            this.f69561d.clear();
            for (int i2 = 0; i2 < this.f69565h; i2++) {
                C19102b c19102b = new C19102b(getContext(), this.f69570m, this.f69558a, this.f69559b, this.f69568k);
                m77814a(c19102b, i2);
                this.f69561d.add(c19102b);
            }
            ArrayList arrayList = this.f69563f;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = this.f69563f.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    if (iIntValue >= 0 && iIntValue < this.f69561d.size()) {
                        C19102b c19102b2 = (C19102b) this.f69561d.get(iIntValue);
                        if (c19102b2 != null && (bitmap3 = c19102b2.f70371a) != null && !bitmap3.isRecycled()) {
                            c19102b2.f70371a.recycle();
                            c19102b2.f70371a = null;
                        }
                        this.f69561d.remove(iIntValue);
                    }
                }
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        C19102b c19102b;
        Bitmap bitmap;
        super.onDraw(canvas);
        Iterator it = this.f69561d.iterator();
        while (it.hasNext() && (bitmap = (c19102b = (C19102b) it.next()).f70371a) != null) {
            this.f69560c.setTranslate((-c19102b.f70372b) >> 1, (-c19102b.f70373c) >> 1);
            this.f69560c.postRotate(c19102b.f70374d);
            this.f69560c.postTranslate((c19102b.f70372b >> 1) + c19102b.f70375e, (c19102b.f70373c >> 1) + c19102b.f70376f);
            canvas.drawBitmap(bitmap, this.f69560c, this.f69564g);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f69568k = getMeasuredWidth();
        this.f69569l = getMeasuredHeight();
    }

    public void release() {
        this.f69571n = false;
        try {
            Bitmap bitmap = this.f69570m;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.f69570m.recycle();
            }
            for (C19102b c19102b : this.f69561d) {
                Bitmap bitmap2 = c19102b.f70371a;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    c19102b.f70371a.recycle();
                    c19102b.f70371a = null;
                }
            }
            this.f69561d.clear();
            HashMap map = this.f69562e;
            if (map != null) {
                map.clear();
            }
            ArrayList arrayList = this.f69563f;
            if (arrayList != null) {
                arrayList.clear();
            }
        } catch (Exception e) {
            Log.e(TAG, "release failed: " + e.getMessage());
        }
    }

    public RedPacketView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RedPacketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69558a = 0.15d;
        this.f69559b = 0.2d;
        this.f69560c = new Matrix();
        this.f69561d = new ArrayList();
        this.f69562e = new HashMap();
        Paint paint = new Paint();
        this.f69564g = paint;
        paint.setFilterBitmap(true);
        paint.setDither(true);
        paint.setAntiAlias(true);
        setLayerType(2, null);
        this.f69572o = new Random(System.currentTimeMillis());
    }
}
