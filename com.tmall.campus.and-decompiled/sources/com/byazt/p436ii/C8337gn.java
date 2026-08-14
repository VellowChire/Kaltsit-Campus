package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7359w;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8447z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.gn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 1750})
public class C8337gn {
    /* JADX INFO: renamed from: vf */
    public static C8447z m38247vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        String strNextString = null;
        InterfaceC7354ju<PointF, PointF> interfaceC7354juM38305a = null;
        C7359w c7359wM38229t = null;
        C7348a c7348aM38230vf = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "p":
                    interfaceC7354juM38305a = C8359vf.m38305a(jsonReader, c8317w);
                    break;
                case "r":
                    c7348aM38230vf = C8331dt.m38230vf(jsonReader, c8317w);
                    break;
                case "s":
                    c7359wM38229t = C8331dt.m38229t(jsonReader, c8317w);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C8447z(strNextString, interfaceC7354juM38305a, c7359wM38229t, c7348aM38230vf, zNextBoolean);
    }
}
