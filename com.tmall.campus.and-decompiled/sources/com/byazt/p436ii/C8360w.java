package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import com.byazt.p302ci.C7359w;
import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8429a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 80})
public class C8360w {
    /* JADX INFO: renamed from: vf */
    public static C8429a m38307vf(JsonReader jsonReader, C8317w c8317w, int i) throws IOException {
        boolean z = i == 3;
        boolean zNextBoolean = false;
        String strNextString = null;
        InterfaceC7354ju<PointF, PointF> interfaceC7354juM38305a = null;
        C7359w c7359wM38229t = null;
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
        return new C8429a(strNextString, interfaceC7354juM38305a, c7359wM38229t, z, zNextBoolean);
    }
}
