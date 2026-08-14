package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7358vf;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8365z {

    /* JADX INFO: renamed from: a */
    public C7348a f36815a;

    /* JADX INFO: renamed from: dt */
    public C7348a f36816dt;

    /* JADX INFO: renamed from: i */
    public C7348a f36817i;

    /* JADX INFO: renamed from: t */
    public C7348a f36818t;

    /* JADX INFO: renamed from: vf */
    public C7358vf f36819vf;

    /* JADX INFO: renamed from: vf */
    public C8335fo m38313vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        C7348a c7348a;
        C7348a c7348a2;
        C7348a c7348a3;
        C7348a c7348a4;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    m38312a(jsonReader, c8317w);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        C7358vf c7358vf = this.f36819vf;
        if (c7358vf == null || (c7348a = this.f36815a) == null || (c7348a2 = this.f36818t) == null || (c7348a3 = this.f36816dt) == null || (c7348a4 = this.f36817i) == null) {
            return null;
        }
        return new C8335fo(c7358vf, c7348a, c7348a2, c7348a3, c7348a4);
    }

    /* JADX INFO: renamed from: a */
    private void m38312a(JsonReader jsonReader, C8317w c8317w) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("v")) {
                strNextString.hashCode();
                switch (strNextString) {
                    case "Distance":
                        this.f36816dt = C8331dt.m38230vf(jsonReader, c8317w);
                        break;
                    case "Opacity":
                        this.f36815a = C8331dt.m38231vf(jsonReader, c8317w, false);
                        break;
                    case "Direction":
                        this.f36818t = C8331dt.m38231vf(jsonReader, c8317w, false);
                        break;
                    case "Shadow Color":
                        this.f36819vf = C8331dt.m38228mj(jsonReader, c8317w);
                        break;
                    case "Softness":
                        this.f36817i = C8331dt.m38230vf(jsonReader, c8317w);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (strNextName.equals("nm")) {
                strNextString = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }
}
