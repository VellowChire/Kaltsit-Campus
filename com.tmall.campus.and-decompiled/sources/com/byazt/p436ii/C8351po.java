package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8441qa;
import com.byazt.p448iu.InterfaceC8442t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.ii.po */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 1459})
public class C8351po {
    /* JADX INFO: renamed from: vf */
    public static C8441qa m38285vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strNextString = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "it":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        InterfaceC8442t interfaceC8442tM38310vf = C8363y.m38310vf(jsonReader, c8317w);
                        if (interfaceC8442tM38310vf != null) {
                            arrayList.add(interfaceC8442tM38310vf);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new C8441qa(strNextString, arrayList, zNextBoolean);
    }
}
