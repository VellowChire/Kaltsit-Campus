package com.byazt.p436ii;

import android.util.JsonReader;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.byazt.p401gx.C8090w;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.InterfaceC8442t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8363y {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC8442t m38310vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        InterfaceC8442t interfaceC8442tM38307vf;
        String strNextString;
        jsonReader.beginObject();
        int iNextInt = 2;
        while (true) {
            interfaceC8442tM38307vf = null;
            if (!jsonReader.hasNext()) {
                strNextString = null;
                break;
            }
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (!strNextName.equals("d")) {
                if (strNextName.equals(C3770a.f5517s)) {
                    strNextString = jsonReader.nextString();
                    break;
                }
                jsonReader.skipValue();
            } else {
                iNextInt = jsonReader.nextInt();
            }
        }
        if (strNextString == null) {
            return null;
        }
        switch (strNextString) {
            case "el":
                interfaceC8442tM38307vf = C8360w.m38307vf(jsonReader, c8317w, iNextInt);
                break;
            case "fl":
                interfaceC8442tM38307vf = C8334fj.m38238vf(jsonReader, c8317w);
                break;
            case "gf":
                interfaceC8442tM38307vf = C8353qa.m38287vf(jsonReader, c8317w);
                break;
            case "gr":
                interfaceC8442tM38307vf = C8351po.m38285vf(jsonReader, c8317w);
                break;
            case "gs":
                interfaceC8442tM38307vf = C8330cz.m38224vf(jsonReader, c8317w);
                break;
            case "mm":
                interfaceC8442tM38307vf = C8352pw.m38286vf(jsonReader);
                c8317w.m38071vf("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case "rc":
                interfaceC8442tM38307vf = C8337gn.m38247vf(jsonReader, c8317w);
                break;
            case "rd":
                interfaceC8442tM38307vf = C8354r.m38288vf(jsonReader, c8317w);
                break;
            case "rp":
                interfaceC8442tM38307vf = C8348n.m38262vf(jsonReader, c8317w);
                break;
            case "sh":
                interfaceC8442tM38307vf = C8327ab.m38213vf(jsonReader, c8317w);
                break;
            case "sr":
                interfaceC8442tM38307vf = C8345mg.m38259vf(jsonReader, c8317w, iNextInt);
                break;
            case "st":
                interfaceC8442tM38307vf = C8347mp.m38261vf(jsonReader, c8317w);
                break;
            case "tm":
                interfaceC8442tM38307vf = C8333f.m38237vf(jsonReader, c8317w);
                break;
            case "tr":
                interfaceC8442tM38307vf = C8356t.m38292vf(jsonReader, c8317w);
                break;
            default:
                C8090w.m36330a("Unknown shape type ".concat(strNextString));
                break;
        }
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return interfaceC8442tM38307vf;
    }
}
