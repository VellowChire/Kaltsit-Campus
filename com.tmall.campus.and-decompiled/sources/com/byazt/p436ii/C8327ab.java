package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p302ci.C7360y;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8430cz;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.ab */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 1722})
public class C8327ab {
    /* JADX INFO: renamed from: vf */
    public static C8430cz m38213vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        String strNextString = null;
        C7360y c7360yM38227i = null;
        int iNextInt = 0;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ks":
                    c7360yM38227i = C8331dt.m38227i(jsonReader, c8317w);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "ind":
                    iNextInt = jsonReader.nextInt();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C8430cz(strNextString, iNextInt, c7360yM38227i, zNextBoolean);
    }
}
