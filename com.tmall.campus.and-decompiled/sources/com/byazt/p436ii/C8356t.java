package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p297cd.C7331dt;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7351g;
import com.byazt.p302ci.C7353i;
import com.byazt.p302ci.C7355l;
import com.byazt.p302ci.C7356mj;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 15})
public class C8356t {
    /* JADX INFO: renamed from: vf */
    public static C7355l m38292vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        C7348a c7348a = null;
        C7353i c7353iM38306vf = null;
        InterfaceC7354ju<PointF, PointF> interfaceC7354juM38305a = null;
        C7356mj c7356mjM38226dt = null;
        C7348a c7348aM38231vf = null;
        C7348a c7348aM38231vf2 = null;
        C7349dt c7349dtM38225a = null;
        C7348a c7348aM38231vf3 = null;
        C7348a c7348aM38231vf4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(C13009t.f54740a)) {
                            c7353iM38306vf = C8359vf.m38306vf(jsonReader, c8317w);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                    break;
                case "o":
                    c7349dtM38225a = C8331dt.m38225a(jsonReader, c8317w);
                    continue;
                    break;
                case "p":
                    interfaceC7354juM38305a = C8359vf.m38305a(jsonReader, c8317w);
                    continue;
                    break;
                case "r":
                    break;
                case "s":
                    c7356mjM38226dt = C8331dt.m38226dt(jsonReader, c8317w);
                    continue;
                    break;
                case "eo":
                    c7348aM38231vf4 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    continue;
                    break;
                case "rz":
                    c8317w.m38071vf("Lottie doesn't support 3D layers.");
                    break;
                case "sa":
                    c7348aM38231vf2 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    continue;
                    break;
                case "sk":
                    c7348aM38231vf = C8331dt.m38231vf(jsonReader, c8317w, false);
                    continue;
                    break;
                case "so":
                    c7348aM38231vf3 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    continue;
                    break;
            }
            C7348a c7348aM38231vf5 = C8331dt.m38231vf(jsonReader, c8317w, false);
            if (c7348aM38231vf5.mo31023t().isEmpty()) {
                c7348aM38231vf5.mo31023t().add(new C7333vf(c8317w, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c8317w.m38063mj())));
            } else if (((C7333vf) c7348aM38231vf5.mo31023t().get(0)).f31002vf == 0) {
                c7348aM38231vf5.mo31023t().set(0, new C7333vf(c8317w, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c8317w.m38063mj())));
            }
            c7348a = c7348aM38231vf5;
        }
        if (z) {
            jsonReader.endObject();
        }
        C7353i c7353i = m38294vf(c7353iM38306vf) ? null : c7353iM38306vf;
        if (m38295vf(interfaceC7354juM38305a)) {
            interfaceC7354juM38305a = null;
        }
        return new C7355l(c7353i, interfaceC7354juM38305a, m38296vf(c7356mjM38226dt) ? null : c7356mjM38226dt, m38293vf(c7348a) ? null : c7348a, c7349dtM38225a, c7348aM38231vf3, c7348aM38231vf4, m38290a(c7348aM38231vf) ? null : c7348aM38231vf, m38291t(c7348aM38231vf2) ? null : c7348aM38231vf2);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m38294vf(C7353i c7353i) {
        if (c7353i != null) {
            return c7353i.mo31022a() && c7353i.mo31023t().get(0).f31002vf.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m38295vf(InterfaceC7354ju<PointF, PointF> interfaceC7354ju) {
        if (interfaceC7354ju != null) {
            return !(interfaceC7354ju instanceof C7351g) && interfaceC7354ju.mo31022a() && interfaceC7354ju.mo31023t().get(0).f31002vf.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private static boolean m38293vf(C7348a c7348a) {
        if (c7348a != null) {
            return c7348a.mo31022a() && ((Float) ((C7333vf) c7348a.mo31023t().get(0)).f31002vf).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private static boolean m38296vf(C7356mj c7356mj) {
        if (c7356mj != null) {
            return c7356mj.mo31022a() && ((C7331dt) ((C7333vf) c7356mj.mo31023t().get(0)).f31002vf).m30947a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private static boolean m38290a(C7348a c7348a) {
        if (c7348a != null) {
            return c7348a.mo31022a() && ((Float) ((C7333vf) c7348a.mo31023t().get(0)).f31002vf).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    private static boolean m38291t(C7348a c7348a) {
        if (c7348a != null) {
            return c7348a.mo31022a() && ((Float) ((C7333vf) c7348a.mo31023t().get(0)).f31002vf).floatValue() == 0.0f;
        }
        return true;
    }
}
