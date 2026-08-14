package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7355l;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8438l;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.n */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 48})
public class C8348n {
    /* JADX INFO: renamed from: vf */
    public static C8438l m38262vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        String strNextString = null;
        C7348a c7348aM38231vf = null;
        C7348a c7348aM38231vf2 = null;
        C7355l c7355lM38292vf = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "c":
                    c7348aM38231vf = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "o":
                    c7348aM38231vf2 = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "tr":
                    c7355lM38292vf = C8356t.m38292vf(jsonReader, c8317w);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C8438l(strNextString, c7348aM38231vf, c7348aM38231vf2, c7355lM38292vf, zNextBoolean);
    }
}
