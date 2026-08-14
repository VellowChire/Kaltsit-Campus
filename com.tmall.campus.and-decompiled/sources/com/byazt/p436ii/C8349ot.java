package com.byazt.p436ii;

import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p297cd.C7333vf;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.C10679g;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ii.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 5})
public class C8349ot {
    /* JADX INFO: renamed from: vf */
    public static <T> List<C7333vf<T>> m38263vf(JsonReader jsonReader, C8317w c8317w, float f, InterfaceC8344m<T> interfaceC8344m, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            c8317w.m38071vf("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals(C13009t.f54740a)) {
                if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                    jsonReader.beginArray();
                    if (jsonReader.peek() == JsonToken.NUMBER) {
                        arrayList.add(C8328c.m38218vf(jsonReader, c8317w, f, interfaceC8344m, false, z));
                    } else {
                        while (jsonReader.hasNext()) {
                            arrayList.add(C8328c.m38218vf(jsonReader, c8317w, f, interfaceC8344m, true, z));
                        }
                    }
                    jsonReader.endArray();
                } else {
                    arrayList.add(C8328c.m38218vf(jsonReader, c8317w, f, interfaceC8344m, false, z));
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        m38264vf(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static <T> void m38264vf(List<? extends C7333vf<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            C7333vf<T> c7333vf = list.get(i2);
            i2++;
            C7333vf<T> c7333vf2 = list.get(i2);
            c7333vf.f30999mj = Float.valueOf(c7333vf2.f31003w);
            if (c7333vf.f30990a == null && (t = c7333vf2.f31002vf) != null) {
                c7333vf.f30990a = t;
                if (c7333vf instanceof C10679g) {
                    ((C10679g) c7333vf).m52457vf();
                }
            }
        }
        C7333vf<T> c7333vf3 = list.get(i);
        if ((c7333vf3.f31002vf == null || c7333vf3.f30990a == null) && list.size() > 1) {
            list.remove(c7333vf3);
        }
    }
}
