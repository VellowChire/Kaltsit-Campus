package com.byazt.eyz;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.eyz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1987, 16})
public class C7725vf {

    /* JADX INFO: renamed from: dt */
    public int f32965dt;

    /* JADX INFO: renamed from: i */
    public int f32968i;

    /* JADX INFO: renamed from: mj */
    public final int f32969mj;

    /* JADX INFO: renamed from: t */
    public final Bitmap.Config f32970t;

    /* JADX INFO: renamed from: w */
    public final int f32971w;

    /* JADX INFO: renamed from: y */
    public final ImageView.ScaleType f32972y;

    /* JADX INFO: renamed from: vf */
    public static final ImageView.ScaleType f32964vf = ImageView.ScaleType.CENTER_INSIDE;

    /* JADX INFO: renamed from: a */
    public static final Bitmap.Config f32963a = Bitmap.Config.ARGB_4444;

    /* JADX INFO: renamed from: g */
    public final int f32967g = 3840;

    /* JADX INFO: renamed from: fo */
    public final int f32966fo = 104857600;

    public C7725vf(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.f32970t = config;
        this.f32965dt = i;
        this.f32968i = i2;
        this.f32972y = scaleType;
        this.f32971w = i3;
        this.f32969mj = i4;
        m33741vf(i, i2);
    }

    /* JADX INFO: renamed from: vf */
    public static int m33739vf(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i, i2)) / ((double) Math.max(i5, i6)), ((double) Math.min(i, i2)) / ((double) Math.min(i5, i6))));
        }
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > dMin) {
                return (int) f;
            }
            f = f2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m33740vf(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d2 = i2;
            return ((double) i) * d < d2 ? (int) (d2 / d) : i;
        }
        double d3 = i2;
        return ((double) i) * d > d3 ? (int) (d3 / d) : i;
    }

    /* JADX INFO: renamed from: vf */
    public Bitmap m33742vf(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f32965dt == 0 && this.f32968i == 0) {
            options.inPreferredConfig = this.f32970t;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int iM33740vf = m33740vf(this.f32965dt, this.f32968i, i, i2, this.f32972y);
            int iM33740vf2 = m33740vf(this.f32968i, this.f32965dt, i2, i, this.f32972y);
            options.inJustDecodeBounds = false;
            options.inSampleSize = m33739vf(i, i2, iM33740vf, iM33740vf2, this.f32971w, this.f32969mj);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iM33740vf || bitmapDecodeByteArray.getHeight() > iM33740vf2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iM33740vf, iM33740vf2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 104857600) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    /* JADX INFO: renamed from: vf */
    private void m33741vf(int i, int i2) {
        if (i > 3840 && i2 > 3840) {
            if (i > i2) {
                this.f32965dt = 3840;
                this.f32968i = (i2 * 3840) / i;
                return;
            } else {
                this.f32965dt = (i * 3840) / i2;
                this.f32968i = 3840;
                return;
            }
        }
        if (i > 3840) {
            this.f32965dt = 3840;
            this.f32968i = (i2 * 3840) / i;
        } else if (i2 > 3840) {
            this.f32965dt = (i * 3840) / i2;
            this.f32968i = 3840;
        }
    }
}
