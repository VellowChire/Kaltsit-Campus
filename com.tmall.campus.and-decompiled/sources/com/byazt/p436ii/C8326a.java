package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7358vf;
import com.byazt.p302ci.C7361z;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 63})
public class C8326a {
    /* JADX INFO: renamed from: vf */
    public static C7361z m38212vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        jsonReader.beginObject();
        C7361z c7361zM38211a = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("a")) {
                c7361zM38211a = m38211a(jsonReader, c8317w);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return c7361zM38211a == null ? new C7361z(null, null, null, null) : c7361zM38211a;
    }

    /* JADX INFO: renamed from: a */
    private static C7361z m38211a(JsonReader jsonReader, C8317w c8317w) throws IOException {
        jsonReader.beginObject();
        C7358vf c7358vfM38228mj = null;
        C7358vf c7358vfM38228mj2 = null;
        C7348a c7348aM38230vf = null;
        C7348a c7348aM38230vf2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "t":
                    c7348aM38230vf2 = C8331dt.m38230vf(jsonReader, c8317w);
                    break;
                case "fc":
                    c7358vfM38228mj = C8331dt.m38228mj(jsonReader, c8317w);
                    break;
                case "sc":
                    c7358vfM38228mj2 = C8331dt.m38228mj(jsonReader, c8317w);
                    break;
                case "sw":
                    c7348aM38230vf = C8331dt.m38230vf(jsonReader, c8317w);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new C7361z(c7358vfM38228mj, c7358vfM38228mj2, c7348aM38230vf, c7348aM38230vf2);
    }
}
