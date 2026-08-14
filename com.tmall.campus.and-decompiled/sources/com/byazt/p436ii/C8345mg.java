package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8432fo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.mg */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 1719})
public class C8345mg {
    /* JADX INFO: renamed from: vf */
    public static C8432fo m38259vf(JsonReader jsonReader, C8317w c8317w, int i) throws IOException {
        boolean zNextBoolean = false;
        boolean z = i == 3;
        String strNextString = null;
        C8432fo.vf vfVarM38540vf = null;
        C7348a c7348aM38231vf = null;
        InterfaceC7354ju<PointF, PointF> interfaceC7354juM38305a = null;
        C7348a c7348aM38231vf2 = null;
        C7348a c7348aM38230vf = null;
        C7348a c7348aM38230vf2 = null;
        C7348a c7348aM38231vf3 = null;
        C7348a c7348aM38231vf4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                    break;
                case "p":
                    interfaceC7354juM38305a = C8359vf.m38305a(jsonReader, c8317w);
                    break;
                case "r":
                    c7348aM38231vf2 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ir":
                    c7348aM38230vf = C8331dt.m38230vf(jsonReader, c8317w);
                    break;
                case "is":
                    c7348aM38231vf3 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "or":
                    c7348aM38230vf2 = C8331dt.m38230vf(jsonReader, c8317w);
                    break;
                case "os":
                    c7348aM38231vf4 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "pt":
                    c7348aM38231vf = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "sy":
                    vfVarM38540vf = C8432fo.vf.m38540vf(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C8432fo(strNextString, vfVarM38540vf, c7348aM38231vf, interfaceC7354juM38305a, c7348aM38231vf2, c7348aM38230vf, c7348aM38230vf2, c7348aM38231vf3, c7348aM38231vf4, zNextBoolean, z);
    }
}
