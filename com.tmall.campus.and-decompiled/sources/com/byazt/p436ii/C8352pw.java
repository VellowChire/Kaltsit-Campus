package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p448iu.C8433g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.pw */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 34})
public class C8352pw {
    /* JADX INFO: renamed from: vf */
    public static C8433g m38286vf(JsonReader jsonReader) throws IOException {
        String strNextString = null;
        C8433g.vf vfVarM38544vf = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mm":
                    vfVarM38544vf = C8433g.vf.m38544vf(jsonReader.nextInt());
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C8433g(strNextString, vfVarM38544vf, zNextBoolean);
    }
}
