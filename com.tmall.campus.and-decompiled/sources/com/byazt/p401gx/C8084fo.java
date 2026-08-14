package com.byazt.p401gx;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import android.text.TextUtils;
import com.byazt.p433if.C8306i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p527mr.C8976ot;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.C10677dt;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: renamed from: com.byazt.gx.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, 88})
public final class C8084fo {

    /* JADX INFO: renamed from: vf */
    public static final ThreadLocal<PathMeasure> f34936vf = new ThreadLocal<PathMeasure>() { // from class: com.byazt.gx.fo.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<Path> f34932a = new ThreadLocal<Path>() { // from class: com.byazt.gx.fo.2
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };

    /* JADX INFO: renamed from: t */
    public static final ThreadLocal<Path> f34935t = new ThreadLocal<Path>() { // from class: com.byazt.gx.fo.3
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    };

    /* JADX INFO: renamed from: dt */
    public static final ThreadLocal<float[]> f34933dt = new ThreadLocal<float[]>() { // from class: com.byazt.gx.fo.4
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    };

    /* JADX INFO: renamed from: i */
    public static final float f34934i = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: vf */
    public static int m36269vf(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (f * 527.0f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36277vf(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    /* JADX INFO: renamed from: vf */
    public static Path m36271vf(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
            float f = pointF3.x + pointF.x;
            float f2 = pointF.y + pointF3.y;
            float f3 = pointF2.x;
            float f4 = f3 + pointF4.x;
            float f5 = pointF2.y;
            path.cubicTo(f, f2, f4, f5 + pointF4.y, f3, f5);
        } else {
            path.lineTo(pointF2.x, pointF2.y);
        }
        return path;
    }

    /* JADX INFO: renamed from: vf */
    public static void m36276vf(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static float m36267vf(Matrix matrix) {
        float[] fArr = f34933dt.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = f34934i;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36264a(Matrix matrix) {
        float[] fArr = f34933dt.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: vf */
    public static void m36275vf(Path path, C8976ot c8976ot) {
        if (c8976ot == null || c8976ot.m42013i()) {
            return;
        }
        m36274vf(path, ((C10677dt) c8976ot.m42011a()).m52453g() / 100.0f, ((C10677dt) c8976ot.m42014t()).m52453g() / 100.0f, ((C10677dt) c8976ot.m42012dt()).m52453g() / 360.0f);
    }

    /* JADX INFO: renamed from: vf */
    public static void m36274vf(Path path, float f, float f2, float f3) {
        C8306i.m37978vf("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f34936vf.get();
        Path path2 = f34932a.get();
        Path path3 = f34935t.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            C8306i.m37975a("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            C8306i.m37975a("applyTrimPathIfNeeded");
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float fMin = Math.min(f4, f5) + f6;
        float fMax = Math.max(f4, f5) + f6;
        if (fMin >= length && fMax >= length) {
            fMin = C8085g.m36287vf(fMin, length);
            fMax = C8085g.m36287vf(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = C8085g.m36287vf(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = C8085g.m36287vf(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            C8306i.m37975a("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        C8306i.m37975a("applyTrimPathIfNeeded");
    }

    /* JADX INFO: renamed from: vf */
    public static float m36265vf() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: vf */
    public static float m36266vf(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: renamed from: vf */
    public static Bitmap m36270vf(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36278vf(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* JADX INFO: renamed from: vf */
    public static void m36272vf(Canvas canvas, RectF rectF, Paint paint) {
        m36273vf(canvas, rectF, paint, 31);
    }

    /* JADX INFO: renamed from: vf */
    public static void m36273vf(Canvas canvas, RectF rectF, Paint paint, int i) {
        C8306i.m37978vf("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        C8306i.m37975a("Utils#saveLayer");
    }

    /* JADX INFO: renamed from: vf */
    public static float m36268vf(String str, String str2, int i) {
        if (str2 != null) {
            try {
                if (str2.contains("%")) {
                    return (Integer.parseInt(str2.substring(0, str2.length() - 1)) / 100.0f) * i;
                }
                return Integer.parseInt(str2) * m36265vf();
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        if (TextUtils.equals("x", str) || TextUtils.equals("y", str)) {
            return 0.0f;
        }
        return i;
    }
}
