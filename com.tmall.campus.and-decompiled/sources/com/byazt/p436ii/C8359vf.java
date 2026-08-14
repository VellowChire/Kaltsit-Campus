package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7351g;
import com.byazt.p302ci.C7353i;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.ii.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 16})
public class C8359vf {
    /* JADX INFO: renamed from: vf */
    public static C7353i m38306vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(C8361ww.m38308vf(jsonReader, c8317w));
            }
            jsonReader.endArray();
            C8349ot.m38264vf(arrayList);
        } else {
            arrayList.add(new C7333vf(C8358tn.m38299a(jsonReader, C8084fo.m36265vf())));
        }
        return new C7353i(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7354ju<PointF, PointF> m38305a(JsonReader jsonReader, C8317w c8317w) throws IOException {
        jsonReader.beginObject();
        C7353i c7353iM38306vf = null;
        C7348a c7348aM38230vf = null;
        C7348a c7348aM38230vf2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "k":
                    c7353iM38306vf = m38306vf(jsonReader, c8317w);
                    break;
                case "x":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        c7348aM38230vf = C8331dt.m38230vf(jsonReader, c8317w);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                case "y":
                    if (jsonReader.peek() != JsonToken.STRING) {
                        c7348aM38230vf2 = C8331dt.m38230vf(jsonReader, c8317w);
                        break;
                    } else {
                        z = true;
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z) {
            c8317w.m38071vf("Lottie doesn't support expressions.");
        }
        return c7353iM38306vf != null ? c7353iM38306vf : new C7351g(c7348aM38230vf, c7348aM38230vf2);
    }
}
