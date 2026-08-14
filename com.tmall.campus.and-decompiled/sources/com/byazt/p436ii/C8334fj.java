package com.byazt.p436ii;

import android.graphics.Path;
import android.util.JsonReader;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7358vf;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8439lg;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.ii.fj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 937})
public class C8334fj {
    /* JADX INFO: renamed from: vf */
    public static C8439lg m38238vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        C7349dt c7349dt = null;
        String strNextString = null;
        C7358vf c7358vfM38228mj = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        int iNextInt = 1;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "fillEnabled":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "c":
                    c7358vfM38228mj = C8331dt.m38228mj(jsonReader, c8317w);
                    break;
                case "o":
                    c7349dt = C8331dt.m38225a(jsonReader, c8317w);
                    break;
                case "r":
                    iNextInt = jsonReader.nextInt();
                    break;
                case "hd":
                    zNextBoolean2 = jsonReader.nextBoolean();
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        if (c7349dt == null) {
            c7349dt = new C7349dt(Collections.singletonList(new C7333vf(100)));
        }
        return new C8439lg(strNextString, zNextBoolean, iNextInt == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c7358vfM38228mj, c7349dt, zNextBoolean2);
    }
}
