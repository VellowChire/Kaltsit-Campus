package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8441qa;
import com.byazt.p626rg.C9749dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.ii.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 3})
public class C8341ju {
    /* JADX INFO: renamed from: vf */
    public static C9749dt m38252vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        double dNextDouble = 0.0d;
        String strNextString = null;
        String strNextString2 = null;
        char cCharAt = 0;
        double dNextDouble2 = 0.0d;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "fFamily":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "w":
                    dNextDouble = jsonReader.nextDouble();
                    break;
                case "ch":
                    cCharAt = jsonReader.nextString().charAt(0);
                    break;
                case "data":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        if ("shapes".equals(jsonReader.nextName())) {
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                arrayList.add((C8441qa) C8363y.m38310vf(jsonReader, c8317w));
                            }
                            jsonReader.endArray();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "size":
                    dNextDouble2 = jsonReader.nextDouble();
                    break;
                case "style":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new C9749dt(arrayList, cCharAt, dNextDouble2, dNextDouble, strNextString, strNextString2);
    }
}
