package com.amap.api.col.p0933l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.amap.api.col.p0933l.C3956fr;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.maps.model.BaseHoleOptions;
import com.amap.api.maps.model.CircleHoleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.PolygonHoleOptions;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.VirtualEarthProjection;
import com.autonavi.amap.mapcore.interfaces.IMapConfig;
import com.autonavi.base.amap.mapcore.AeUtil;
import com.autonavi.base.amap.mapcore.FPoint;
import com.autonavi.base.amap.mapcore.FileUtil;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.dx */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3908dx {

    /* JADX INFO: renamed from: a */
    public static FPoint[] f6324a = {FPoint.obtain(), FPoint.obtain(), FPoint.obtain(), FPoint.obtain()};

    /* JADX INFO: renamed from: b */
    public static List<Float> f6325b = new ArrayList(4);

    /* JADX INFO: renamed from: c */
    public static List<Float> f6326c = new ArrayList(4);

    /* JADX INFO: renamed from: d */
    public static int f6327d = 0;

    /* JADX INFO: renamed from: a */
    public static double m3923a(double d, double d2, double d3, double d4, double d5, double d6) {
        return ((d3 - d) * (d6 - d2)) - ((d5 - d) * (d4 - d2));
    }

    /* JADX INFO: renamed from: a */
    public static void m3950a(Bitmap bitmap) {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3953a(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        double d8 = d3 - d;
        double d9 = d7 - d6;
        double d10 = d4 - d2;
        double d11 = 180.0d - d5;
        double d12 = (d8 * d9) - (d10 * d11);
        if (d12 != 0.0d) {
            double d13 = d2 - d6;
            double d14 = d - d5;
            double d15 = ((d11 * d13) - (d9 * d14)) / d12;
            double d16 = ((d13 * d8) - (d14 * d10)) / d12;
            if (d15 >= 0.0d && d15 <= 1.0d && d16 >= 0.0d && d16 <= 1.0d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m3934a(Context context, String str) {
        try {
            InputStream inputStreamOpen = C3902dr.m3890a(context).open(str);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            inputStreamOpen.close();
            return bitmapDecodeStream;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "Util", "fromAsset");
            m3952a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3951a(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3948a(String str, Object obj) {
        return str + "=" + String.valueOf(obj);
    }

    /* JADX INFO: renamed from: a */
    public static float m3931a(IMapConfig iMapConfig, float f, float f2) {
        boolean z;
        if (iMapConfig != null) {
            boolean zIsAbroadEnable = iMapConfig.isAbroadEnable();
            z = iMapConfig.getAbroadState() != 1;
            z = zIsAbroadEnable;
        } else {
            z = false;
        }
        float f3 = f >= 0.0f ? f : 0.0f;
        if (z && z) {
            if (f3 > 40.0f) {
                return 40.0f;
            }
            return f3;
        }
        if (iMapConfig != null && iMapConfig.isTerrainEnable()) {
            if (f3 > 80.0f) {
                return 80.0f;
            }
            return f3;
        }
        if (f <= 40.0f) {
            return f3;
        }
        float f4 = f2 <= 15.0f ? 40 : f2 <= 16.0f ? 56 : f2 <= 17.0f ? 66 : f2 <= 18.0f ? 74 : f2 <= 18.0f ? 78 : 80;
        return f3 > f4 ? f4 : f3;
    }

    /* JADX INFO: renamed from: a */
    public static float m3930a(IMapConfig iMapConfig, float f) {
        if (iMapConfig != null) {
            if (f > iMapConfig.getMaxZoomLevel()) {
                return iMapConfig.getMaxZoomLevel();
            }
            return f < iMapConfig.getMinZoomLevel() ? iMapConfig.getMinZoomLevel() : f;
        }
        float f2 = 20.0f;
        if (f <= 20.0f) {
            f2 = 3.0f;
            if (f >= 3.0f) {
                return f;
            }
        }
        return f2;
    }

    /* JADX INFO: renamed from: a */
    public static String m3949a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            sb.append(str);
            if (i != strArr.length - 1) {
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            i++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static int m3933a(Object[] objArr) {
        return Arrays.hashCode(objArr);
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m3935a(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f), (int) (bitmap.getHeight() * f), true);
    }

    /* JADX INFO: renamed from: a */
    public static String m3944a(Context context) {
        File file = new File(FileUtil.getMapBaseStorage(context), AeUtil.ROOT_DATA_PATH_NAME);
        if (!file.exists()) {
            file.mkdir();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(file.toString());
        String str = File.separator;
        sb.append(str);
        File file2 = new File(sb.toString());
        if (!file2.exists()) {
            file2.mkdir();
        }
        return file.toString() + str;
    }

    /* JADX INFO: renamed from: b */
    public static String m3972b(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(FileUtil.getMapBaseStorage(context));
        String str = File.separator;
        sb.append(str);
        sb.append("data");
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m3980c(Context context) {
        String strM3944a = m3944a(context);
        if (strM3944a == null) {
            return null;
        }
        File file = new File(strM3944a, "VMAP2");
        if (!file.exists()) {
            file.mkdir();
        }
        return file.toString() + File.separator;
    }

    /* JADX INFO: renamed from: a */
    public static String m3943a(int i) {
        if (i < 1000) {
            return i + C13009t.f54752m;
        }
        return (i / 1000) + "km";
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3982d(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        NetworkInfo.State state;
        return (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || (state = activeNetworkInfo.getState()) == null || state == NetworkInfo.State.DISCONNECTED || state == NetworkInfo.State.DISCONNECTING) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static String m3946a(InputStream inputStream) {
        try {
            return new String(m3979b(inputStream), SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "Util", "decodeAssetResData");
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m3979b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[2048];
        while (true) {
            int i = inputStream.read(bArr, 0, 2048);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00e7 A[Catch: IOException -> 0x00d5, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x00d5, blocks: (B:103:0x00e7, B:92:0x00d1, B:85:0x00c5), top: B:109:0x00c3, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0090 A[Catch: IOException -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0034, blocks: (B:16:0x002f, B:24:0x0040, B:61:0x0090, B:52:0x007f, B:81:0x00bb, B:72:0x00aa, B:45:0x0073, B:15:0x002c), top: B:112:0x0008, inners: #0, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00bb A[Catch: IOException -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0034, blocks: (B:16:0x002f, B:24:0x0040, B:61:0x0090, B:52:0x007f, B:81:0x00bb, B:72:0x00aa, B:45:0x0073, B:15:0x002c), top: B:112:0x0008, inners: #0, #22 }] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m3945a(File file) throws Throwable {
        ?? bufferedReader;
        ?? r7;
        FileInputStream fileInputStream;
        IOException e;
        FileNotFoundException e2;
        StringBuffer stringBuffer = new StringBuffer();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, SymbolExpUtil.CHARSET_UTF8));
                } catch (FileNotFoundException e3) {
                    e2 = e3;
                    bufferedReader = 0;
                } catch (IOException e4) {
                    e = e4;
                    bufferedReader = 0;
                } catch (Throwable th2) {
                    th = th2;
                    file = null;
                    fileInputStream2 = fileInputStream;
                    r7 = file;
                    try {
                        try {
                            if (fileInputStream2 == null) {
                                try {
                                    fileInputStream2.close();
                                    if (r7 != 0) {
                                        r7.close();
                                    }
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                    if (r7 != 0) {
                                        r7.close();
                                    }
                                    throw th;
                                }
                            } else if (r7 != 0) {
                            }
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                        throw th;
                    } catch (Throwable th3) {
                        if (r7 != 0) {
                            try {
                                r7.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            } catch (FileNotFoundException e8) {
                fileInputStream = null;
                e2 = e8;
                bufferedReader = 0;
            } catch (IOException e9) {
                fileInputStream = null;
                e = e9;
                bufferedReader = 0;
            } catch (Throwable th4) {
                th = th4;
                r7 = 0;
                if (fileInputStream2 == null) {
                }
                throw th;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            bufferedReader = e10;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                try {
                    if (line != null) {
                        stringBuffer.append(line);
                    } else {
                        try {
                            break;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            bufferedReader.close();
                            bufferedReader = bufferedReader;
                        }
                    }
                } finally {
                    try {
                        bufferedReader.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
            } catch (FileNotFoundException e13) {
                e2 = e13;
                C3987gv.m4789b(e2, "Util", "readFile fileNotFound");
                e2.printStackTrace();
                try {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            if (bufferedReader != 0) {
                                bufferedReader.close();
                            }
                        } catch (IOException e14) {
                            e14.printStackTrace();
                            if (bufferedReader != 0) {
                                bufferedReader.close();
                            }
                        }
                    } else if (bufferedReader != 0) {
                    }
                } finally {
                }
            } catch (IOException e15) {
                e = e15;
                C3987gv.m4789b(e, "Util", "readFile io");
                e.printStackTrace();
                if (fileInputStream != null) {
                    try {
                        try {
                            fileInputStream.close();
                            if (bufferedReader != 0) {
                                bufferedReader.close();
                            }
                        } catch (IOException e16) {
                            e16.printStackTrace();
                            if (bufferedReader != 0) {
                                bufferedReader.close();
                            }
                        }
                    } finally {
                    }
                } else if (bufferedReader != 0) {
                }
            }
            return stringBuffer.toString();
        }
        fileInputStream.close();
        bufferedReader.close();
        bufferedReader = bufferedReader;
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3961a(LatLng latLng, List<LatLng> list) {
        boolean z;
        if (latLng == null || list == null) {
            return false;
        }
        double d = latLng.longitude;
        double d2 = latLng.latitude;
        if (list.size() < 3) {
            return false;
        }
        if (list.get(0).equals(list.get(list.size() - 1))) {
            z = false;
        } else {
            list.add(list.get(0));
            z = true;
        }
        int i = 0;
        int i2 = 0;
        while (i < list.size() - 1) {
            try {
                double d3 = list.get(i).longitude;
                double d4 = list.get(i).latitude;
                i++;
                double d5 = list.get(i).longitude;
                double d6 = list.get(i).latitude;
                double d7 = d2;
                double d8 = d;
                if (m3974b(d, d2, d3, d4, d5, d6)) {
                    if (z) {
                        list.remove(list.size() - 1);
                    }
                    return true;
                }
                if (Math.abs(d6 - d4) >= 1.0E-9d) {
                    if (m3974b(d3, d4, d8, d7, 180.0d, d7)) {
                        if (d4 > d6) {
                            i2++;
                        }
                    } else if (m3974b(d5, d6, d8, d7, 180.0d, d7)) {
                        if (d6 > d4) {
                            i2++;
                        }
                    } else if (m3953a(d3, d4, d5, d6, d8, d7, d7)) {
                        i2++;
                    }
                }
                d2 = d7;
                d = d8;
            } catch (Throwable th) {
                if (z) {
                    list.remove(list.size() - 1);
                }
                throw th;
            }
        }
        boolean z2 = i2 % 2 != 0;
        if (z) {
            list.remove(list.size() - 1);
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3974b(double d, double d2, double d3, double d4, double d5, double d6) {
        return Math.abs(m3923a(d, d2, d3, d4, d5, d6)) < 1.0E-9d && (d - d3) * (d - d5) <= 0.0d && (d2 - d4) * (d2 - d6) <= 0.0d;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3959a(BaseHoleOptions baseHoleOptions, LatLng latLng) {
        if (baseHoleOptions instanceof CircleHoleOptions) {
            CircleHoleOptions circleHoleOptions = (CircleHoleOptions) baseHoleOptions;
            LatLng center = circleHoleOptions.getCenter();
            return center != null && ((double) AMapUtils.calculateLineDistance(center, latLng)) <= circleHoleOptions.getRadius();
        }
        List<LatLng> points = ((PolygonHoleOptions) baseHoleOptions).getPoints();
        if (points == null || points.size() == 0) {
            return false;
        }
        return m3961a(latLng, points);
    }

    /* JADX INFO: renamed from: a */
    public static C3956fr m3941a() {
        try {
            if (C4112w.f7980e == null) {
                C4112w.f7980e = new C3956fr.a("3dmap", "9.6.0", C4112w.f7978c).m4520a(new String[]{"com.amap.api.maps", "com.amap.api.mapcore", "com.autonavi.amap.mapcore", "com.autonavi.amap", "com.autonavi.ae", "com.autonavi.base", "com.autonavi.patch", "com.amap.api.3dmap.admic", "com.amap.api.trace", "com.amap.api.trace.core"}).m4519a("9.6.0").m4521a();
            }
            return C4112w.f7980e;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3981c(View view) {
        int i = 0;
        if (!(view instanceof ViewGroup)) {
            if (view instanceof TextView) {
                ((TextView) view).setHorizontallyScrolling(false);
            }
        } else {
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i >= viewGroup.getChildCount()) {
                    return;
                }
                m3981c(viewGroup.getChildAt(i));
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m3936a(View view) {
        try {
            m3981c(view);
            view.destroyDrawingCache();
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            Bitmap drawingCache = view.getDrawingCache();
            if (drawingCache != null) {
                return drawingCache.copy(Bitmap.Config.ARGB_8888, false);
            }
            return null;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "Utils", "getBitmapFromView");
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static DPoint m3942a(LatLng latLng) {
        double d = (latLng.longitude / 360.0d) + 0.5d;
        double dSin = Math.sin(Math.toRadians(latLng.latitude));
        return DPoint.obtain(d * 1.0d, (((Math.log((dSin + 1.0d) / (1.0d - dSin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3958a(Rect rect, int i, int i2) {
        return rect.contains(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public static Pair<Float, IPoint> m3939a(AbstractCameraUpdateMessage abstractCameraUpdateMessage, IMapConfig iMapConfig) {
        return m3940a(iMapConfig, Math.max(abstractCameraUpdateMessage.paddingLeft, 1), Math.max(abstractCameraUpdateMessage.paddingRight, 1), Math.max(abstractCameraUpdateMessage.paddingTop, 1), Math.max(abstractCameraUpdateMessage.paddingBottom, 1), abstractCameraUpdateMessage.bounds, abstractCameraUpdateMessage.width, abstractCameraUpdateMessage.height);
    }

    /* JADX INFO: renamed from: a */
    public static Pair<Float, IPoint> m3940a(IMapConfig iMapConfig, int i, int i2, int i3, int i4, LatLngBounds latLngBounds, int i5, int i6) {
        LatLng latLng;
        int i7;
        float f;
        float f2;
        int i8;
        if (latLngBounds == null || (latLng = latLngBounds.northeast) == null || latLngBounds.southwest == null || iMapConfig == null) {
            return null;
        }
        Point pointLatLongToPixels = VirtualEarthProjection.latLongToPixels(latLng.latitude, latLng.longitude, 20);
        LatLng latLng2 = latLngBounds.southwest;
        Point pointLatLongToPixels2 = VirtualEarthProjection.latLongToPixels(latLng2.latitude, latLng2.longitude, 20);
        int i9 = pointLatLongToPixels.x;
        int i10 = pointLatLongToPixels2.x;
        int i11 = i9 - i10;
        int i12 = pointLatLongToPixels2.y;
        int i13 = pointLatLongToPixels.y;
        int i14 = i12 - i13;
        int i15 = i5 - (i + i2);
        int i16 = i6 - (i3 + i4);
        if (i11 < 0 && i14 < 0) {
            return null;
        }
        if (i11 <= 0) {
            i11 = 1;
        }
        int i17 = i14 <= 0 ? 1 : i14;
        if (i15 <= 0) {
            i15 = 1;
        }
        if (i16 <= 0) {
            i16 = 1;
        }
        Pair<Float, Boolean> pairM3971b = m3971b(iMapConfig, i9, i13, i10, i12, i15, i16);
        Float f3 = (Float) pairM3971b.first;
        float fFloatValue = f3.floatValue();
        boolean zBooleanValue = ((Boolean) pairM3971b.second).booleanValue();
        float fM3925a = m3925a(iMapConfig.getMapZoomScale(), fFloatValue, i11);
        float fM3925a2 = m3925a(iMapConfig.getMapZoomScale(), fFloatValue, i17);
        if (fFloatValue >= iMapConfig.getMaxZoomLevel()) {
            i7 = (int) (pointLatLongToPixels2.x + ((((i2 - i) + fM3925a) * i11) / (fM3925a * 2.0f)));
            i8 = pointLatLongToPixels.y;
        } else if (zBooleanValue) {
            i7 = (int) (pointLatLongToPixels2.x + ((((i5 / 2) - i) / fM3925a) * i11));
            i8 = pointLatLongToPixels.y;
        } else {
            i7 = (int) (pointLatLongToPixels2.x + ((((i2 - i) + fM3925a) * i11) / (fM3925a * 2.0f)));
            f = pointLatLongToPixels.y;
            f2 = (((i6 / 2) - i3) / fM3925a2) * i17;
            return new Pair<>(f3, IPoint.obtain((int) (i7 + m3926a(iMapConfig.getMapZoomScale(), fFloatValue, iMapConfig.getAnchorX() - (iMapConfig.getMapWidth() >> 1))), (int) (((int) (f + f2)) + m3926a(iMapConfig.getMapZoomScale(), fFloatValue, iMapConfig.getAnchorY() - (iMapConfig.getMapHeight() >> 1)))));
        }
        f = i8;
        f2 = (((i4 - i3) + fM3925a2) * i17) / (fM3925a2 * 2.0f);
        return new Pair<>(f3, IPoint.obtain((int) (i7 + m3926a(iMapConfig.getMapZoomScale(), fFloatValue, iMapConfig.getAnchorX() - (iMapConfig.getMapWidth() >> 1))), (int) (((int) (f + f2)) + m3926a(iMapConfig.getMapZoomScale(), fFloatValue, iMapConfig.getAnchorY() - (iMapConfig.getMapHeight() >> 1)))));
    }

    /* JADX INFO: renamed from: a */
    public static double m3924a(float f, double d, double d2) {
        return 20.0d - (Math.log(d2 / (d * ((double) f))) / Math.log(2.0d));
    }

    /* JADX INFO: renamed from: a */
    public static float m3925a(float f, float f2, double d) {
        return (float) (d / (Math.pow(2.0d, 20.0f - f2) * ((double) f)));
    }

    /* JADX INFO: renamed from: a */
    public static float m3926a(float f, float f2, float f3) {
        return (float) (((double) f3) * Math.pow(2.0d, 20.0f - f2) * ((double) f));
    }

    /* JADX INFO: renamed from: b */
    public static Pair<Float, Boolean> m3971b(IMapConfig iMapConfig, int i, int i2, int i3, int i4, int i5, int i6) {
        float fMin;
        iMapConfig.getSZ();
        if (i == i3 && i2 == i4) {
            fMin = iMapConfig.getMaxZoomLevel();
        } else {
            float fM3924a = (float) m3924a(iMapConfig.getMapZoomScale(), i6, Math.abs(i4 - i2));
            float fM3924a2 = (float) m3924a(iMapConfig.getMapZoomScale(), i5, Math.abs(i3 - i));
            float fMin2 = Math.min(fM3924a2, fM3924a);
            z = fMin2 == fM3924a2;
            fMin = Math.min(iMapConfig.getMaxZoomLevel(), Math.max(iMapConfig.getMinZoomLevel(), fMin2));
        }
        return new Pair<>(Float.valueOf(fMin), Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: a */
    public static float m3932a(IMapConfig iMapConfig, int i, int i2, int i3, int i4, int i5, int i6) {
        float sz = iMapConfig.getSZ();
        if (i == i3 || i2 == i4) {
            return sz;
        }
        return Math.max((float) m3924a(iMapConfig.getMapZoomScale(), i5, Math.abs(i3 - i)), (float) m3924a(iMapConfig.getMapZoomScale(), i6, Math.abs(i4 - i2)));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3957a(int i, int i2) {
        if (i > 0 && i2 > 0) {
            return true;
        }
        Log.w("3dmap", "the map must have a size");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static float m3927a(IGLMapState iGLMapState, int i, int i2, double d, double d2, int i3) {
        IPoint iPointObtain = IPoint.obtain();
        VirtualEarthProjection.latLongToPixels(d, d2, 20, iPointObtain);
        float fM3928a = m3928a(iGLMapState, i, i2, ((Point) iPointObtain).x, ((Point) iPointObtain).y, i3);
        iPointObtain.recycle();
        return fM3928a;
    }

    /* JADX INFO: renamed from: a */
    public static float m3928a(IGLMapState iGLMapState, int i, int i2, int i3, int i4, int i5) {
        if (iGLMapState != null) {
            return iGLMapState.calculateMapZoomer(i, i2, i3, i4, i5);
        }
        return 3.0f;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized int[] m3969a(int i, int i2, int i3, int i4, IMapConfig iMapConfig, IGLMapState iGLMapState, int i5, int i6) {
        int mapWidth;
        int mapHeight;
        mapWidth = iMapConfig.getMapWidth();
        mapHeight = iMapConfig.getMapHeight();
        return new int[]{(int) Math.max(i3 + m3926a(iMapConfig.getMapZoomScale(), iGLMapState.getMapZoomer(), iMapConfig.getAnchorX()), Math.min(i5, i - m3926a(iMapConfig.getMapZoomScale(), iGLMapState.getMapZoomer(), mapWidth - r3))), (int) Math.max(i2 + m3926a(iMapConfig.getMapZoomScale(), iGLMapState.getMapZoomer(), iMapConfig.getAnchorY()), Math.min(i6, i4 - m3926a(iMapConfig.getMapZoomScale(), iGLMapState.getMapZoomer(), mapHeight - r4)))};
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m3967a(byte[] bArr, int i) {
        return m3968a(bArr, i, i, true);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m3968a(byte[] bArr, int i, int i2, boolean z) {
        try {
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            Bitmap bitmapCopy = bitmapDecodeByteArray.copy(bitmapDecodeByteArray.getConfig(), true);
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            for (int i3 = 0; i3 < width; i3++) {
                for (int i4 = 0; i4 < height; i4++) {
                    if (i3 != 0 && i4 != 0) {
                        bitmapCopy.setPixel(i3, i4, i);
                    } else if (!z) {
                        bitmapCopy.setPixel(i3, i4, i2);
                    }
                }
            }
            byte[] bArrM3978b = m3978b(bitmapCopy);
            if (bArrM3978b == null) {
                bArrM3978b = bArr;
            }
            m3950a(bitmapCopy);
            m3950a(bitmapDecodeByteArray);
            return bArrM3978b;
        } catch (Throwable th) {
            th.printStackTrace();
            return bArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m3978b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable unused) {
            byteArrayOutputStream = null;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return byteArray;
        } catch (Throwable unused2) {
            if (byteArrayOutputStream != null) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3963a(List<BaseHoleOptions> list, PolygonHoleOptions polygonHoleOptions) {
        boolean zM3975b = false;
        for (int i = 0; i < list.size(); i++) {
            BaseHoleOptions baseHoleOptions = list.get(i);
            if (baseHoleOptions instanceof PolygonHoleOptions) {
                zM3975b = m3964a(((PolygonHoleOptions) baseHoleOptions).getPoints(), polygonHoleOptions.getPoints());
                if (zM3975b) {
                    return true;
                }
            } else if (baseHoleOptions instanceof CircleHoleOptions) {
                zM3975b = m3975b(polygonHoleOptions.getPoints(), (CircleHoleOptions) baseHoleOptions);
                if (zM3975b) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return zM3975b;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3962a(List<BaseHoleOptions> list, CircleHoleOptions circleHoleOptions) {
        boolean zM3960a = false;
        for (int i = 0; i < list.size(); i++) {
            BaseHoleOptions baseHoleOptions = list.get(i);
            if (baseHoleOptions instanceof PolygonHoleOptions) {
                zM3960a = m3975b(((PolygonHoleOptions) baseHoleOptions).getPoints(), circleHoleOptions);
                if (zM3960a) {
                    return true;
                }
            } else if ((baseHoleOptions instanceof CircleHoleOptions) && (zM3960a = m3960a(circleHoleOptions, (CircleHoleOptions) baseHoleOptions))) {
                return true;
            }
        }
        return zM3960a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3960a(CircleHoleOptions circleHoleOptions, CircleHoleOptions circleHoleOptions2) {
        try {
            return ((double) AMapUtils.calculateLineDistance(circleHoleOptions2.getCenter(), circleHoleOptions.getCenter())) < circleHoleOptions.getRadius() + circleHoleOptions2.getRadius();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "Util", "isPolygon2CircleIntersect");
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3975b(List<LatLng> list, CircleHoleOptions circleHoleOptions) {
        int i;
        try {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                arrayList.add(list.get(i2));
            }
            arrayList.add(list.get(0));
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            while (i3 < arrayList.size() && (i = i3 + 1) < arrayList.size()) {
                if (circleHoleOptions.getRadius() < AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), (LatLng) arrayList.get(i3)) && circleHoleOptions.getRadius() < AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), (LatLng) arrayList.get(i))) {
                    arrayList2.clear();
                    arrayList2.add(arrayList.get(i3));
                    arrayList2.add(arrayList.get(i));
                    if (circleHoleOptions.getRadius() >= AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), (LatLng) SpatialRelationUtil.calShortestDistancePoint(arrayList2, circleHoleOptions.getCenter()).second)) {
                        return true;
                    }
                    i3 = i;
                }
                return true;
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "Util", "isPolygon2CircleIntersect");
            th.printStackTrace();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3964a(List<LatLng> list, List<LatLng> list2) {
        for (int i = 0; i < list2.size(); i++) {
            try {
                if (m3961a(list2.get(i), list)) {
                    return true;
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "Util", "isPolygon2PolygonIntersect");
                th.printStackTrace();
                return false;
            }
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (m3961a(list.get(i2), list2)) {
                return true;
            }
        }
        return m3977b(list, list2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3977b(List<LatLng> list, List<LatLng> list2) {
        int i;
        int i2;
        int i3 = 0;
        while (i3 < list.size() && (i = i3 + 1) < list.size()) {
            try {
                int i4 = 0;
                while (i4 < list2.size() && (i2 = i4 + 1) < list2.size()) {
                    boolean zM3892a = C3903ds.m3892a(list.get(i3), list.get(i), list2.get(i4), list2.get(i2));
                    if (zM3892a) {
                        return zM3892a;
                    }
                    i4 = i2;
                }
                i3 = i;
            } catch (Throwable th) {
                C3987gv.m4789b(th, "Util", "isSegmentsIntersect");
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3983e(Context context) {
        File file = new File(m3972b(context));
        if (file.exists()) {
            return FileUtil.deleteFile(file);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static float m3929a(DPoint dPoint, DPoint dPoint2) {
        if (dPoint == null || dPoint2 == null) {
            return 0.0f;
        }
        double d = dPoint.f20472x;
        double d2 = dPoint2.f20472x;
        return (float) ((Math.atan2(dPoint2.f20473y - dPoint.f20473y, d2 - d) / 3.141592653589793d) * 180.0d);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3976b(List<LatLng> list, PolygonHoleOptions polygonHoleOptions) {
        boolean z = false;
        if (list == null || polygonHoleOptions == null) {
            return false;
        }
        try {
            List<LatLng> points = polygonHoleOptions.getPoints();
            boolean zM3961a = false;
            for (int i = 0; i < points.size(); i++) {
                try {
                    zM3961a = m3961a(points.get(i), list);
                    if (!zM3961a) {
                        return zM3961a;
                    }
                } catch (Throwable th) {
                    th = th;
                    z = zM3961a;
                    C3987gv.m4789b(th, "PolygonDelegateImp", "isPolygonInPolygon");
                    th.printStackTrace();
                    return z;
                }
            }
            return zM3961a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3965a(List<LatLng> list, List<BaseHoleOptions> list2, CircleHoleOptions circleHoleOptions) {
        try {
            if (m3975b(list, circleHoleOptions)) {
                return false;
            }
            return m3966a(list, list2, circleHoleOptions.getCenter());
        } catch (Throwable th) {
            C3987gv.m4789b(th, "PolygonDelegateImp", "isCircleInPolygon");
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3966a(List<LatLng> list, List<BaseHoleOptions> list2, LatLng latLng) throws RemoteException {
        if (latLng == null) {
            return false;
        }
        if (list2 != null) {
            try {
                if (list2.size() > 0) {
                    Iterator<BaseHoleOptions> it = list2.iterator();
                    while (it.hasNext()) {
                        if (m3959a(it.next(), latLng)) {
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                C3987gv.m4789b(th, "PolygonDelegateImp", "contains");
                th.printStackTrace();
                return false;
            }
        }
        return m3961a(latLng, list);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3956a(double d, LatLng latLng, List<BaseHoleOptions> list, PolygonHoleOptions polygonHoleOptions) {
        boolean zM3955a = true;
        try {
            List<LatLng> points = polygonHoleOptions.getPoints();
            for (int i = 0; i < points.size() && (zM3955a = m3955a(d, latLng, list, points.get(i))); i++) {
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "CircleDelegateImp", "isPolygonInCircle");
            th.printStackTrace();
        }
        return zM3955a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3954a(double d, LatLng latLng, CircleHoleOptions circleHoleOptions) {
        try {
            return ((double) AMapUtils.calculateLineDistance(circleHoleOptions.getCenter(), latLng)) <= d - circleHoleOptions.getRadius();
        } catch (Throwable th) {
            C3987gv.m4789b(th, "CircleDelegateImp", "isCircleInCircle");
            th.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3955a(double d, LatLng latLng, List<BaseHoleOptions> list, LatLng latLng2) throws RemoteException {
        if (list != null && list.size() > 0) {
            Iterator<BaseHoleOptions> it = list.iterator();
            while (it.hasNext()) {
                if (m3959a(it.next(), latLng2)) {
                    return false;
                }
            }
        }
        return d >= ((double) AMapUtils.calculateLineDistance(latLng, latLng2));
    }

    /* JADX INFO: renamed from: a */
    public static void m3952a(Throwable th) {
        try {
            if (MapsInitializer.getExceptionLogger() != null) {
                MapsInitializer.getExceptionLogger().onException(th);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3947a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri.getAuthority() != null && uri.getAuthority().startsWith("dualstack-")) {
                return str;
            }
            if (uri.getAuthority() != null && uri.getAuthority().startsWith("restsdk.amap.com")) {
                return uri.buildUpon().authority("dualstack-arestapi.amap.com").build().toString();
            }
            return uri.buildUpon().authority("dualstack-" + uri.getAuthority()).build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m3937a(int[] iArr, int i, int i2) {
        return m3938a(iArr, i, i2, false);
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m3938a(int[] iArr, int i, int i2, boolean z) {
        try {
            int[] iArr2 = new int[iArr.length];
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i; i4++) {
                    int i5 = (i3 * i) + i4;
                    int i6 = iArr[i5];
                    int i7 = (i6 & (-16711936)) | ((i6 << 16) & 16711680) | ((i6 >> 16) & 255);
                    if (z) {
                        iArr2[(((i2 - i3) - 1) * i) + i4] = i7;
                    } else {
                        iArr2[i5] = i7;
                    }
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr2, 0, i, 0, 0, i, i2);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "Util", "rgbaToArgb");
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m3973b(View view) {
        StringBuilder sb = new StringBuilder();
        if (view != null) {
            try {
                if (view instanceof TextView) {
                    sb = new StringBuilder(((TextView) view).getText().toString());
                }
                if (view instanceof ViewGroup) {
                    int childCount = ((ViewGroup) view).getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        String strM3973b = m3973b(((ViewGroup) view).getChildAt(i));
                        if (!TextUtils.isEmpty(strM3973b)) {
                            sb.append("--");
                            sb.append(strM3973b);
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static synchronized int m3970b() {
        try {
            int i = f6327d + 1;
            f6327d = i;
            if (i == Integer.MAX_VALUE) {
                f6327d = 0;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6327d;
    }
}
