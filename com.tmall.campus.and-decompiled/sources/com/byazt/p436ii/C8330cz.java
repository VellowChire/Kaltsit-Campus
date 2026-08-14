package com.byazt.p436ii;

import android.util.JsonReader;
import com.anythink.core.common.p183r.C5084g;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7357t;
import com.byazt.p302ci.C7359w;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8436jq;
import com.byazt.p448iu.C8445w;
import com.byazt.p448iu.EnumC8440mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.ii.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C8330cz {
    /* JADX INFO: renamed from: vf */
    public static C8445w m38224vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        boolean z;
        C7348a c7348a;
        float f;
        C8436jq.vf vfVar;
        C8436jq.a aVar;
        ArrayList arrayList = new ArrayList();
        float fNextDouble = 0.0f;
        String strNextString = null;
        EnumC8440mj enumC8440mj = null;
        C7357t c7357tM38232vf = null;
        C7359w c7359wM38229t = null;
        C7359w c7359wM38229t2 = null;
        C7348a c7348aM38230vf = null;
        C8436jq.vf vfVar2 = null;
        C8436jq.a aVar2 = null;
        C7348a c7348a2 = null;
        boolean zNextBoolean = false;
        C7349dt c7349dt = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            z = zNextBoolean;
            c7348a = c7348a2;
            f = fNextDouble;
            switch (strNextName) {
                case "d":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        C7348a c7348aM38230vf2 = null;
                        String strNextString2 = null;
                        while (jsonReader.hasNext()) {
                            C8436jq.a aVar3 = aVar2;
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            C8436jq.vf vfVar3 = vfVar2;
                            if (strNextName2.equals("n")) {
                                strNextString2 = jsonReader.nextString();
                            } else if (strNextName2.equals("v")) {
                                c7348aM38230vf2 = C8331dt.m38230vf(jsonReader, c8317w);
                            } else {
                                jsonReader.skipValue();
                            }
                            aVar2 = aVar3;
                            vfVar2 = vfVar3;
                        }
                        C8436jq.vf vfVar4 = vfVar2;
                        C8436jq.a aVar4 = aVar2;
                        jsonReader.endObject();
                        if ("o".equals(strNextString2)) {
                            c7348a = c7348aM38230vf2;
                        } else if ("d".equals(strNextString2) || C5084g.f16817a.equals(strNextString2)) {
                            c8317w.m38072vf(true);
                            arrayList.add(c7348aM38230vf2);
                        }
                        aVar2 = aVar4;
                        vfVar2 = vfVar4;
                    }
                    vfVar = vfVar2;
                    aVar = aVar2;
                    jsonReader.endArray();
                    if (arrayList.size() != 1) {
                        c7348a2 = c7348a;
                        zNextBoolean = z;
                        aVar2 = aVar;
                        fNextDouble = f;
                        vfVar2 = vfVar;
                        break;
                    } else {
                        arrayList.add(arrayList.get(0));
                        zNextBoolean = z;
                        c7348a2 = c7348a;
                        aVar2 = aVar;
                        fNextDouble = f;
                        vfVar2 = vfVar;
                        break;
                    }
                    break;
                case "e":
                    c7359wM38229t2 = C8331dt.m38229t(jsonReader, c8317w);
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "g":
                    jsonReader.beginObject();
                    int iNextInt = -1;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        strNextName3.hashCode();
                        if (strNextName3.equals(C13009t.f54740a)) {
                            c7357tM38232vf = C8331dt.m38232vf(jsonReader, c8317w, iNextInt);
                        } else if (strNextName3.equals("p")) {
                            iNextInt = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "o":
                    c7349dt = C8331dt.m38225a(jsonReader, c8317w);
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "s":
                    c7359wM38229t = C8331dt.m38229t(jsonReader, c8317w);
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "t":
                    enumC8440mj = jsonReader.nextInt() == 1 ? EnumC8440mj.LINEAR : EnumC8440mj.RADIAL;
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "w":
                    c7348aM38230vf = C8331dt.m38230vf(jsonReader, c8317w);
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "lc":
                    vfVar2 = C8436jq.vf.values()[jsonReader.nextInt() - 1];
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "lj":
                    aVar2 = C8436jq.a.values()[jsonReader.nextInt() - 1];
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                case "ml":
                    fNextDouble = (float) jsonReader.nextDouble();
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    zNextBoolean = z;
                    c7348a2 = c7348a;
                    fNextDouble = f;
                    break;
                default:
                    jsonReader.skipValue();
                    vfVar = vfVar2;
                    aVar = aVar2;
                    c7348a2 = c7348a;
                    zNextBoolean = z;
                    aVar2 = aVar;
                    fNextDouble = f;
                    vfVar2 = vfVar;
                    break;
            }
        }
        C8436jq.vf vfVar5 = vfVar2;
        C8436jq.a aVar5 = aVar2;
        float f2 = fNextDouble;
        C7348a c7348a3 = c7348a2;
        boolean z2 = zNextBoolean;
        if (c7349dt == null) {
            c7349dt = new C7349dt(Collections.singletonList(new C7333vf(100)));
        }
        return new C8445w(strNextString, enumC8440mj, c7357tM38232vf, c7349dt, c7359wM38229t, c7359wM38229t2, c7348aM38230vf, vfVar5, aVar5, f2, arrayList, c7348a3, z2);
    }
}
