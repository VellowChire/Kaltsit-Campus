package com.byazt.p436ii;

import android.util.JsonReader;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8444vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 73})
public class C8339i {
    /* JADX INFO: renamed from: vf */
    public static C8444vf m38250vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        C8444vf c8444vf = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    C8444vf c8444vfM38249a = m38249a(jsonReader, c8317w);
                    if (c8444vfM38249a != null) {
                        c8444vf = c8444vfM38249a;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return c8444vf;
    }

    /* JADX INFO: renamed from: a */
    private static C8444vf m38249a(JsonReader jsonReader, C8317w c8317w) throws IOException {
        jsonReader.beginObject();
        C8444vf c8444vf = null;
        while (true) {
            boolean z = false;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                if (strNextName.equals("v")) {
                    if (z) {
                        c8444vf = new C8444vf(C8331dt.m38230vf(jsonReader, c8317w));
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (strNextName.equals(C3770a.f5517s)) {
                    if (jsonReader.nextInt() == 0) {
                        z = true;
                    }
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return c8444vf;
        }
    }
}
