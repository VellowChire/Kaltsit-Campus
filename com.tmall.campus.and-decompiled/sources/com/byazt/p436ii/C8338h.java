package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p626rg.C9752t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 417})
public class C8338h {
    /* JADX INFO: renamed from: vf */
    public static C9752t m38248vf(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        float fNextDouble = 0.0f;
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "fFamily":
                    strNextString = jsonReader.nextString();
                    break;
                case "ascent":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "fStyle":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "fName":
                    strNextString3 = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new C9752t(strNextString, strNextString3, strNextString2, fNextDouble);
    }
}
