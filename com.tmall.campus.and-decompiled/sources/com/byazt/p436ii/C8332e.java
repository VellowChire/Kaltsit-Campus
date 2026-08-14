package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p302ci.C7349dt;
import com.byazt.p302ci.C7360y;
import com.byazt.p401gx.C8090w;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8446y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.e */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C8332e {
    /* JADX INFO: renamed from: vf */
    public static C8446y m38236vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        String strNextName;
        jsonReader.beginObject();
        C8446y.vf vfVar = null;
        C7360y c7360yM38227i = null;
        C7349dt c7349dtM38225a = null;
        boolean zNextBoolean = false;
        while (jsonReader.hasNext()) {
            strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "o":
                    c7349dtM38225a = C8331dt.m38225a(jsonReader, c8317w);
                    break;
                case "pt":
                    c7360yM38227i = C8331dt.m38227i(jsonReader, c8317w);
                    break;
                case "inv":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "mode":
                    String strNextString = jsonReader.nextString();
                    strNextString.hashCode();
                    switch (strNextString) {
                        case "a":
                            vfVar = C8446y.vf.MASK_MODE_ADD;
                            break;
                        case "i":
                            c8317w.m38071vf("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            vfVar = C8446y.vf.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            vfVar = C8446y.vf.MASK_MODE_NONE;
                            break;
                        case "s":
                            vfVar = C8446y.vf.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            C8090w.m36330a("Unknown mask mode " + strNextName + ". Defaulting to Add.");
                            vfVar = C8446y.vf.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new C8446y(vfVar, c7360yM38227i, c7349dtM38225a, zNextBoolean);
    }
}
