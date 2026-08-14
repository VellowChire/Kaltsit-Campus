package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p302ci.C7348a;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8443tn;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.f */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 85})
public class C8333f {
    /* JADX INFO: renamed from: vf */
    public static C8443tn m38237vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        String strNextString = null;
        C8443tn.vf vfVarM38591vf = null;
        C7348a c7348aM38231vf = null;
        C7348a c7348aM38231vf2 = null;
        C7348a c7348aM38231vf3 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    c7348aM38231vf2 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "m":
                    vfVarM38591vf = C8443tn.vf.m38591vf(jsonReader.nextInt());
                    break;
                case "o":
                    c7348aM38231vf3 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "s":
                    c7348aM38231vf = C8331dt.m38231vf(jsonReader, c8317w, false);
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
        return new C8443tn(strNextString, vfVarM38591vf, c7348aM38231vf, c7348aM38231vf2, c7348aM38231vf3, zNextBoolean);
    }
}
