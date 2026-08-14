package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.byazt.p297cd.C7333vf;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8085g;
import com.byazt.p433if.C8301cz;
import com.byazt.p433if.C8306i;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.ii.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 527})
public class C8328c {

    /* JADX INFO: renamed from: a */
    public static SparseArray<WeakReference<Interpolator>> f36797a;

    /* JADX INFO: renamed from: vf */
    public static final Interpolator f36798vf = new LinearInterpolator();

    /* JADX INFO: renamed from: vf */
    private static SparseArray<WeakReference<Interpolator>> m38215vf() {
        if (f36797a == null) {
            f36797a = new SparseArray<>();
        }
        return f36797a;
    }

    /* JADX INFO: renamed from: vf */
    private static WeakReference<Interpolator> m38220vf(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (C8328c.class) {
            weakReference = m38215vf().get(i);
        }
        return weakReference;
    }

    /* JADX INFO: renamed from: vf */
    private static void m38221vf(int i, WeakReference<Interpolator> weakReference) {
        synchronized (C8328c.class) {
            f36797a.put(i, weakReference);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static <T> C7333vf<T> m38218vf(JsonReader jsonReader, C8317w c8317w, float f, InterfaceC8344m<T> interfaceC8344m, boolean z, boolean z2) throws IOException {
        if (z && z2) {
            return m38214a(c8317w, jsonReader, f, interfaceC8344m);
        }
        if (z) {
            return m38219vf(c8317w, jsonReader, f, interfaceC8344m);
        }
        return m38217vf(jsonReader, f, interfaceC8344m);
    }

    /* JADX INFO: renamed from: vf */
    private static <T> C7333vf<T> m38219vf(C8317w c8317w, JsonReader jsonReader, float f, InterfaceC8344m<T> interfaceC8344m) throws IOException {
        Interpolator interpolatorM38216vf;
        jsonReader.beginObject();
        PointF pointFM38299a = null;
        T tMo38245a = null;
        T tMo38245a2 = null;
        PointF pointFM38299a2 = null;
        PointF pointFM38299a3 = null;
        float fNextDouble = 0.0f;
        boolean z = false;
        PointF pointFM38299a4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    tMo38245a = interfaceC8344m.mo38245a(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "i":
                    pointFM38299a4 = C8358tn.m38299a(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFM38299a = C8358tn.m38299a(jsonReader, 1.0f);
                    break;
                case "s":
                    tMo38245a2 = interfaceC8344m.mo38245a(jsonReader, f);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFM38299a3 = C8358tn.m38299a(jsonReader, f);
                    break;
                case "to":
                    pointFM38299a2 = C8358tn.m38299a(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z) {
            if (pointFM38299a != null && pointFM38299a4 != null) {
                interpolatorM38216vf = m38216vf(pointFM38299a, pointFM38299a4);
            }
            C7333vf<T> c7333vf = new C7333vf<>(c8317w, tMo38245a2, tMo38245a, interpolatorM38216vf, fNextDouble, null);
            c7333vf.f31004y = pointFM38299a2;
            c7333vf.f30993g = pointFM38299a3;
            return c7333vf;
        }
        tMo38245a = tMo38245a2;
        interpolatorM38216vf = f36798vf;
        C7333vf<T> c7333vf2 = new C7333vf<>(c8317w, tMo38245a2, tMo38245a, interpolatorM38216vf, fNextDouble, null);
        c7333vf2.f31004y = pointFM38299a2;
        c7333vf2.f30993g = pointFM38299a3;
        return c7333vf2;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x027f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0291  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static <T> C7333vf<T> m38214a(C8317w c8317w, JsonReader jsonReader, float f, InterfaceC8344m<T> interfaceC8344m) throws IOException {
        Interpolator interpolatorM38216vf;
        Interpolator interpolatorM38216vf2;
        T t;
        Interpolator interpolatorM38216vf3;
        PointF pointF;
        C7333vf<T> c7333vf;
        PointF pointF2;
        T t2;
        PointF pointF3;
        float f2;
        PointF pointF4;
        T t3;
        jsonReader.beginObject();
        PointF pointFM38299a = null;
        boolean z = false;
        PointF pointFM38299a2 = null;
        PointF pointFM38299a3 = null;
        PointF pointF5 = null;
        T tMo38245a = null;
        PointF pointF6 = null;
        PointF pointF7 = null;
        PointF pointF8 = null;
        float fNextDouble = 0.0f;
        PointF pointFM38299a4 = null;
        T tMo38245a2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    tMo38245a2 = interfaceC8344m.mo38245a(jsonReader, f);
                    continue;
                    break;
                case "h":
                    pointF2 = pointFM38299a;
                    t2 = tMo38245a;
                    pointF3 = pointF8;
                    f2 = fNextDouble;
                    pointF4 = pointFM38299a4;
                    if (jsonReader.nextInt() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "i":
                    pointF2 = pointFM38299a;
                    t2 = tMo38245a;
                    pointF3 = pointF8;
                    f2 = fNextDouble;
                    pointF4 = pointFM38299a4;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble2 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals("x")) {
                                JsonToken jsonTokenPeek = jsonReader.peek();
                                JsonToken jsonToken = JsonToken.NUMBER;
                                if (jsonTokenPeek == jsonToken) {
                                    fNextDouble4 = (float) jsonReader.nextDouble();
                                    fNextDouble2 = fNextDouble4;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble2 = (float) jsonReader.nextDouble();
                                    fNextDouble4 = jsonReader.peek() == jsonToken ? (float) jsonReader.nextDouble() : fNextDouble2;
                                    jsonReader.endArray();
                                }
                            } else if (strNextName2.equals("y")) {
                                JsonToken jsonTokenPeek2 = jsonReader.peek();
                                JsonToken jsonToken2 = JsonToken.NUMBER;
                                if (jsonTokenPeek2 == jsonToken2) {
                                    fNextDouble5 = (float) jsonReader.nextDouble();
                                    fNextDouble3 = fNextDouble5;
                                } else {
                                    jsonReader.beginArray();
                                    fNextDouble3 = (float) jsonReader.nextDouble();
                                    fNextDouble5 = jsonReader.peek() == jsonToken2 ? (float) jsonReader.nextDouble() : fNextDouble3;
                                    jsonReader.endArray();
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        PointF pointF9 = new PointF(fNextDouble2, fNextDouble3);
                        PointF pointF10 = new PointF(fNextDouble4, fNextDouble5);
                        jsonReader.endObject();
                        pointF8 = pointF10;
                        pointF7 = pointF9;
                        pointFM38299a4 = pointF4;
                        pointFM38299a = pointF2;
                        fNextDouble = f2;
                        tMo38245a = t2;
                        break;
                    } else {
                        pointFM38299a3 = C8358tn.m38299a(jsonReader, f);
                        break;
                    }
                    break;
                case "o":
                    PointF pointF11 = pointFM38299a4;
                    PointF pointF12 = pointFM38299a;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble6 = 0.0f;
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        float fNextDouble9 = 0.0f;
                        while (jsonReader.hasNext()) {
                            float f3 = fNextDouble;
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("x")) {
                                t3 = tMo38245a;
                                JsonToken jsonTokenPeek3 = jsonReader.peek();
                                JsonToken jsonToken3 = JsonToken.NUMBER;
                                if (jsonTokenPeek3 == jsonToken3) {
                                    fNextDouble8 = (float) jsonReader.nextDouble();
                                    fNextDouble6 = fNextDouble8;
                                    fNextDouble = f3;
                                    tMo38245a = t3;
                                } else {
                                    jsonReader.beginArray();
                                    PointF pointF13 = pointF8;
                                    fNextDouble6 = (float) jsonReader.nextDouble();
                                    fNextDouble8 = jsonReader.peek() == jsonToken3 ? (float) jsonReader.nextDouble() : fNextDouble6;
                                    jsonReader.endArray();
                                    fNextDouble = f3;
                                    tMo38245a = t3;
                                    pointF8 = pointF13;
                                }
                            } else {
                                if (strNextName3.equals("y")) {
                                    JsonToken jsonTokenPeek4 = jsonReader.peek();
                                    JsonToken jsonToken4 = JsonToken.NUMBER;
                                    if (jsonTokenPeek4 == jsonToken4) {
                                        fNextDouble9 = (float) jsonReader.nextDouble();
                                        fNextDouble7 = fNextDouble9;
                                    } else {
                                        jsonReader.beginArray();
                                        t3 = tMo38245a;
                                        fNextDouble7 = (float) jsonReader.nextDouble();
                                        fNextDouble9 = jsonReader.peek() == jsonToken4 ? (float) jsonReader.nextDouble() : fNextDouble7;
                                        jsonReader.endArray();
                                        fNextDouble = f3;
                                        tMo38245a = t3;
                                    }
                                } else {
                                    jsonReader.skipValue();
                                }
                                fNextDouble = f3;
                            }
                        }
                        PointF pointF14 = new PointF(fNextDouble6, fNextDouble7);
                        PointF pointF15 = new PointF(fNextDouble8, fNextDouble9);
                        jsonReader.endObject();
                        pointF6 = pointF15;
                        pointF5 = pointF14;
                    } else {
                        pointFM38299a2 = C8358tn.m38299a(jsonReader, f);
                    }
                    pointFM38299a4 = pointF11;
                    pointFM38299a = pointF12;
                    continue;
                    break;
                case "s":
                    tMo38245a = interfaceC8344m.mo38245a(jsonReader, f);
                    continue;
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "ti":
                    pointFM38299a = C8358tn.m38299a(jsonReader, f);
                    continue;
                    break;
                case "to":
                    pointFM38299a4 = C8358tn.m38299a(jsonReader, f);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            pointFM38299a4 = pointF4;
            pointFM38299a = pointF2;
            fNextDouble = f2;
            tMo38245a = t2;
            pointF8 = pointF3;
        }
        PointF pointF16 = pointFM38299a;
        T t4 = tMo38245a;
        PointF pointF17 = pointF8;
        float f4 = fNextDouble;
        PointF pointF18 = pointFM38299a4;
        jsonReader.endObject();
        if (z) {
            tMo38245a2 = t4;
        } else {
            if (pointFM38299a2 != null && pointFM38299a3 != null) {
                interpolatorM38216vf3 = m38216vf(pointFM38299a2, pointFM38299a3);
                t = tMo38245a2;
                interpolatorM38216vf = null;
                interpolatorM38216vf2 = null;
                if (interpolatorM38216vf != null) {
                    pointF = pointF18;
                    c7333vf = new C7333vf<>(c8317w, t4, t, interpolatorM38216vf3, f4, null);
                }
                c7333vf.f31004y = pointF;
                c7333vf.f30993g = pointF16;
                return c7333vf;
            }
            if (pointF5 != null && pointF6 != null && pointF7 != null && pointF17 != null) {
                interpolatorM38216vf = m38216vf(pointF5, pointF7);
                interpolatorM38216vf2 = m38216vf(pointF6, pointF17);
                t = tMo38245a2;
                interpolatorM38216vf3 = null;
                if (interpolatorM38216vf != null && interpolatorM38216vf2 != null) {
                    pointF = pointF18;
                    c7333vf = new C7333vf<>(c8317w, t4, t, interpolatorM38216vf, interpolatorM38216vf2, f4, null);
                } else {
                    pointF = pointF18;
                    c7333vf = new C7333vf<>(c8317w, t4, t, interpolatorM38216vf3, f4, null);
                }
                c7333vf.f31004y = pointF;
                c7333vf.f30993g = pointF16;
                return c7333vf;
            }
        }
        interpolatorM38216vf3 = f36798vf;
        t = tMo38245a2;
        interpolatorM38216vf = null;
        interpolatorM38216vf2 = null;
        if (interpolatorM38216vf != null) {
        }
        c7333vf.f31004y = pointF;
        c7333vf.f30993g = pointF16;
        return c7333vf;
    }

    /* JADX INFO: renamed from: vf */
    private static Interpolator m38216vf(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = C8085g.m36283a(pointF.x, -1.0f, 1.0f);
        pointF.y = C8085g.m36283a(pointF.y, -100.0f, 100.0f);
        pointF2.x = C8085g.m36283a(pointF2.x, -1.0f, 1.0f);
        float fM36283a = C8085g.m36283a(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM36283a;
        int iM36269vf = C8084fo.m36269vf(pointF.x, pointF.y, pointF2.x, fM36283a);
        WeakReference<Interpolator> weakReferenceM38220vf = C8306i.m37979vf() ? null : m38220vf(iM36269vf);
        Interpolator interpolator = weakReferenceM38220vf != null ? weakReferenceM38220vf.get() : null;
        if (weakReferenceM38220vf == null || interpolator == null) {
            try {
                linearInterpolator = C8301cz.m37949vf(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = C8301cz.m37949vf(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!C8306i.m37979vf()) {
                try {
                    m38221vf(iM36269vf, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    /* JADX INFO: renamed from: vf */
    private static <T> C7333vf<T> m38217vf(JsonReader jsonReader, float f, InterfaceC8344m<T> interfaceC8344m) throws IOException {
        return new C7333vf<>(interfaceC8344m.mo38245a(jsonReader, f));
    }
}
