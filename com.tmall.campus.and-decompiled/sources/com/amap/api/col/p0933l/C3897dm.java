package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.amap.api.col.3l.dm */
/* JADX INFO: compiled from: NinePatchTool.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3897dm {
    /* JADX INFO: renamed from: a */
    public static Drawable m3856a(Context context, String str) throws Exception {
        Bitmap bitmapM3862b = m3862b(context, str);
        if (bitmapM3862b.getNinePatchChunk() == null) {
            return new BitmapDrawable(context.getResources(), bitmapM3862b);
        }
        Rect rect = new Rect();
        m3860a(bitmapM3862b.getNinePatchChunk(), rect);
        return new NinePatchDrawable(context.getResources(), bitmapM3862b, bitmapM3862b.getNinePatchChunk(), rect, null);
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m3855a(InputStream inputStream) throws Exception {
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
        byte[] bArrM3861a = m3861a(bitmapDecodeStream);
        if (!NinePatch.isNinePatchChunk(bArrM3861a)) {
            return bitmapDecodeStream;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 1, 1, bitmapDecodeStream.getWidth() - 2, bitmapDecodeStream.getHeight() - 2);
        C3908dx.m3950a(bitmapDecodeStream);
        if (Build.VERSION.SDK_INT >= 28) {
            Method declaredMethod = bitmapCreateBitmap.getClass().getDeclaredMethod("setNinePatchChunk", byte[].class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(bitmapCreateBitmap, bArrM3861a);
        } else {
            Field declaredField = bitmapCreateBitmap.getClass().getDeclaredField("mNinePatchChunk");
            declaredField.setAccessible(true);
            declaredField.set(bitmapCreateBitmap, bArrM3861a);
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m3862b(Context context, String str) throws Exception {
        InputStream inputStreamOpen = C3902dr.m3890a(context).open(str);
        Bitmap bitmapM3855a = m3855a(inputStreamOpen);
        inputStreamOpen.close();
        return bitmapM3855a;
    }

    /* JADX INFO: renamed from: a */
    public static void m3860a(byte[] bArr, Rect rect) {
        rect.left = m3854a(bArr, 12);
        rect.right = m3854a(bArr, 16);
        rect.top = m3854a(bArr, 20);
        rect.bottom = m3854a(bArr, 24);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m3861a(Bitmap bitmap) throws IOException {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i < 32; i++) {
            byteArrayOutputStream.write(0);
        }
        int i2 = width - 2;
        int[] iArr = new int[i2];
        bitmap.getPixels(iArr, 0, width, 1, 0, i2, 1);
        boolean z = iArr[0] == -16777216;
        boolean z2 = iArr[width - 3] == -16777216;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (i3 != iArr[i5]) {
                i4++;
                m3858a(byteArrayOutputStream, i5);
                i3 = iArr[i5];
            }
        }
        if (z2) {
            i4++;
            m3858a(byteArrayOutputStream, i2);
        }
        int i6 = i4 + 1;
        if (z) {
            i6 = i4;
        }
        if (z2) {
            i6--;
        }
        int i7 = height - 2;
        int[] iArr2 = new int[i7];
        bitmap.getPixels(iArr2, 0, 1, 0, 1, 1, i7);
        boolean z3 = iArr2[0] == -16777216;
        boolean z4 = iArr2[height - 3] == -16777216;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            if (i8 != iArr2[i10]) {
                i9++;
                m3858a(byteArrayOutputStream, i10);
                i8 = iArr2[i10];
            }
        }
        if (z4) {
            i9++;
            m3858a(byteArrayOutputStream, i7);
        }
        int i11 = i9 + 1;
        if (z3) {
            i11 = i9;
        }
        if (z4) {
            i11--;
        }
        int i12 = 0;
        while (true) {
            int i13 = i6 * i11;
            if (i12 < i13) {
                m3858a(byteArrayOutputStream, 1);
                i12++;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArray[0] = 1;
                byteArray[1] = (byte) i4;
                byteArray[2] = (byte) i9;
                byteArray[3] = (byte) i13;
                m3857a(bitmap, byteArray);
                return byteArray;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3857a(Bitmap bitmap, byte[] bArr) {
        int width = bitmap.getWidth();
        int i = width - 2;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, i, 1, bitmap.getHeight() - 1, i, 1);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                break;
            }
            if (-16777216 == iArr[i3]) {
                m3859a(bArr, 12, i3);
                break;
            }
            i3++;
        }
        int i4 = width - 3;
        while (true) {
            if (i4 < 0) {
                break;
            }
            if (-16777216 == iArr[i4]) {
                m3859a(bArr, 16, (i - i4) - 2);
                break;
            }
            i4--;
        }
        int height = bitmap.getHeight();
        int i5 = height - 2;
        int[] iArr2 = new int[i5];
        bitmap.getPixels(iArr2, 0, 1, bitmap.getWidth() - 1, 0, 1, i5);
        while (true) {
            if (i2 >= i5) {
                break;
            }
            if (-16777216 == iArr2[i2]) {
                m3859a(bArr, 20, i2);
                break;
            }
            i2++;
        }
        for (int i6 = height - 3; i6 >= 0; i6--) {
            if (-16777216 == iArr2[i6]) {
                m3859a(bArr, 24, (i5 - i6) - 2);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3858a(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    /* JADX INFO: renamed from: a */
    public static void m3859a(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        bArr[i + 2] = (byte) (i2 >> 16);
        bArr[i + 3] = (byte) (i2 >> 24);
    }

    /* JADX INFO: renamed from: a */
    public static int m3854a(byte[] bArr, int i) {
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        return (bArr[i + 3] << 24) | (b & 255) | (b2 << 8) | (b3 << 16);
    }
}
