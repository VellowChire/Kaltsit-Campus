package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p302ci.C7348a;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8437ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.r */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 474})
public class C8354r {
    /* JADX INFO: renamed from: vf */
    public static C8437ju m38288vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        String strNextString = null;
        C7348a c7348aM38231vf = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "r":
                    c7348aM38231vf = C8331dt.m38231vf(jsonReader, c8317w, true);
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
        if (zNextBoolean) {
            return null;
        }
        return new C8437ju(strNextString, c7348aM38231vf);
    }
}
