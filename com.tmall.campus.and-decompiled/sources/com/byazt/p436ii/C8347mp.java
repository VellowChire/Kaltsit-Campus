package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7358vf;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8436jq;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.ii.mp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 1764})
public class C8347mp {
    /* JADX INFO: renamed from: vf */
    public static C8436jq m38261vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        int i;
        C7348a c7348aM38230vf;
        int i2;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        String strNextString = null;
        C7348a c7348a = null;
        C7358vf c7358vfM38228mj = null;
        C7348a c7348aM38230vf2 = null;
        C8436jq.vf vfVar = null;
        C8436jq.a aVar = null;
        boolean zNextBoolean = false;
        C7349dt c7349dt = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            i = 1;
            switch (strNextName) {
                case "c":
                    c7358vfM38228mj = C8331dt.m38228mj(jsonReader, c8317w);
                    continue;
                    break;
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        c7348aM38230vf = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                c7348aM38230vf = C8331dt.m38230vf(jsonReader, c8317w);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        strNextString2.hashCode();
                        switch (strNextString2) {
                            case "d":
                            case "g":
                                i2 = 1;
                                c8317w.m38072vf(true);
                                arrayList.add(c7348aM38230vf);
                                i = i2;
                                break;
                            case "o":
                                c7348a = c7348aM38230vf;
                                i = 1;
                                break;
                            default:
                                i2 = 1;
                                i = i2;
                                break;
                        }
                    }
                    int i3 = i;
                    jsonReader.endArray();
                    if (arrayList.size() != i3) {
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        break;
                    }
                    break;
                case "o":
                    c7349dt = C8331dt.m38225a(jsonReader, c8317w);
                    continue;
                    break;
                case "w":
                    c7348aM38230vf2 = C8331dt.m38230vf(jsonReader, c8317w);
                    continue;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    continue;
                    break;
                case "lc":
                    vfVar = C8436jq.vf.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "lj":
                    aVar = C8436jq.a.values()[jsonReader.nextInt() - 1];
                    continue;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (c7349dt == null) {
            c7349dt = new C7349dt(Collections.singletonList(new C7333vf(100)));
        }
        return new C8436jq(strNextString, c7348a, arrayList, c7358vfM38228mj, c7349dt, c7348aM38230vf2, vfVar, aVar, fNextDouble, zNextBoolean);
    }
}
