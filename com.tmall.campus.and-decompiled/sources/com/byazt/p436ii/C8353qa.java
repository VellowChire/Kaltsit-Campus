package com.byazt.p436ii;

import android.graphics.Path;
import android.util.JsonReader;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7357t;
import com.byazt.p302ci.C7359w;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8435i;
import com.byazt.p448iu.EnumC8440mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.ii.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 50})
public class C8353qa {
    /* JADX INFO: renamed from: vf */
    public static C8435i m38287vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        int iNextInt;
        C7349dt c7349dtM38225a = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strNextString = null;
        EnumC8440mj enumC8440mj = null;
        C7357t c7357tM38232vf = null;
        C7359w c7359wM38229t = null;
        C7359w c7359wM38229t2 = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            iNextInt = -1;
            switch (strNextName) {
                case "e":
                    c7359wM38229t2 = C8331dt.m38229t(jsonReader, c8317w);
                    break;
                case "g":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(C13009t.f54740a)) {
                            c7357tM38232vf = C8331dt.m38232vf(jsonReader, c8317w, iNextInt);
                        } else if (strNextName2.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "o":
                    c7349dtM38225a = C8331dt.m38225a(jsonReader, c8317w);
                    break;
                case "r":
                    fillType = jsonReader.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case "s":
                    c7359wM38229t = C8331dt.m38229t(jsonReader, c8317w);
                    break;
                case "t":
                    enumC8440mj = jsonReader.nextInt() == 1 ? EnumC8440mj.LINEAR : EnumC8440mj.RADIAL;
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
        return new C8435i(strNextString, enumC8440mj, fillType, c7357tM38232vf, c7349dtM38225a == null ? new C7349dt(Collections.singletonList(new C7333vf(100))) : c7349dtM38225a, c7359wM38229t, c7359wM38229t2, null, null, zNextBoolean);
    }
}
