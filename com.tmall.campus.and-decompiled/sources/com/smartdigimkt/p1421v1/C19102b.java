package com.smartdigimkt.p1421v1;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Random;

/* JADX INFO: renamed from: com.smartdigimkt.v1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19102b {

    /* JADX INFO: renamed from: a */
    public Bitmap f70371a;

    /* JADX INFO: renamed from: b */
    public final int f70372b;

    /* JADX INFO: renamed from: c */
    public final int f70373c;

    /* JADX INFO: renamed from: d */
    public final float f70374d;

    /* JADX INFO: renamed from: e */
    public float f70375e;

    /* JADX INFO: renamed from: f */
    public float f70376f;

    public C19102b(Context context, Bitmap bitmap, double d, double d2, int i) {
        i = i == 0 ? Math.min(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels) : i;
        double dNextInt = ((d * 100.0d) + ((double) new Random().nextInt(6))) / 100.0d;
        if (dNextInt >= d && dNextInt <= d2) {
            d2 = dNextInt;
        }
        Log.d("RedPacketBean", "widthScale: " + d2);
        int i2 = (int) (((double) i) * d2);
        this.f70372b = i2;
        if (bitmap != null && !bitmap.isRecycled()) {
            int height = (bitmap.getHeight() * i2) / bitmap.getWidth();
            this.f70373c = height;
            try {
                this.f70371a = Bitmap.createScaledBitmap(bitmap, i2, height, true);
            } catch (Throwable th) {
                Log.e("RedPacketBean", "createScaledBitmap failed: " + th.getMessage());
            }
        }
        this.f70374d = (new Random().nextFloat() * 30.0f) - 15.0f;
    }
}
