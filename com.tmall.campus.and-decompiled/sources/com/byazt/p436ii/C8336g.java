package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import com.byazt.p626rg.C9748a;
import com.byazt.p626rg.C9750i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8336g implements InterfaceC8344m<C9748a> {

    /* JADX INFO: renamed from: vf */
    public static final C8336g f36805vf = new C8336g();

    private C8336g() {
    }

    @Override // com.byazt.p436ii.InterfaceC8344m
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C9748a mo38245a(JsonReader jsonReader, float f) throws IOException {
        float f2;
        PointF pointF;
        C9750i c9750i;
        C9748a.vf vfVar = C9748a.vf.CENTER;
        C9750i c9750i2 = new C9750i();
        jsonReader.beginObject();
        C9748a.vf vfVar2 = vfVar;
        String strNextString = null;
        PointF pointF2 = null;
        PointF pointF3 = null;
        String strNextString2 = null;
        String strNextString3 = null;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        int iNextInt = 0;
        int iM38303vf = 0;
        int iM38303vf2 = 0;
        boolean zNextBoolean = true;
        String strNextString4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "f":
                    strNextString = jsonReader.nextString();
                    continue;
                    break;
                case "j":
                    f2 = fNextDouble;
                    pointF = pointF2;
                    c9750i = c9750i2;
                    int iNextInt2 = jsonReader.nextInt();
                    vfVar2 = C9748a.vf.CENTER;
                    if (iNextInt2 <= vfVar2.ordinal() && iNextInt2 >= 0) {
                        vfVar2 = C9748a.vf.values()[iNextInt2];
                        break;
                    }
                    break;
                case "s":
                    fNextDouble = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "t":
                    f2 = fNextDouble;
                    pointF = pointF2;
                    c9750i = c9750i2;
                    strNextString4 = jsonReader.nextString();
                    if (strNextString4 == null) {
                        strNextString4 = "";
                        break;
                    }
                    break;
                case "fc":
                    iM38303vf = C8358tn.m38303vf(jsonReader);
                    continue;
                    break;
                case "lh":
                    fNextDouble2 = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "ls":
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "of":
                    zNextBoolean = jsonReader.nextBoolean();
                    continue;
                    break;
                case "ps":
                    jsonReader.beginArray();
                    pointF2 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    fNextDouble = fNextDouble;
                    continue;
                    break;
                case "sc":
                    iM38303vf2 = C8358tn.m38303vf(jsonReader);
                    continue;
                    break;
                case "sw":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    continue;
                    break;
                case "sz":
                    jsonReader.beginArray();
                    f2 = fNextDouble;
                    pointF = pointF2;
                    c9750i = c9750i2;
                    PointF pointF4 = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
                    jsonReader.endArray();
                    pointF3 = pointF4;
                    break;
                case "tr":
                    iNextInt = jsonReader.nextInt();
                    continue;
                    break;
                case "els":
                    strNextString3 = jsonReader.nextString();
                    continue;
                    break;
                case "elt":
                    strNextString2 = jsonReader.nextString();
                    continue;
                    break;
                case "line_cfg":
                    m38244vf(jsonReader, c9750i2);
                    continue;
                    break;
                default:
                    jsonReader.skipValue();
                    f2 = fNextDouble;
                    pointF = pointF2;
                    c9750i = c9750i2;
                    break;
            }
            fNextDouble = f2;
            c9750i2 = c9750i;
            pointF2 = pointF;
        }
        jsonReader.endObject();
        return new C9748a(strNextString4, strNextString, fNextDouble, vfVar2, iNextInt, fNextDouble2, fNextDouble3, iM38303vf, iM38303vf2, fNextDouble4, zNextBoolean, pointF2, pointF3, c9750i2, strNextString2, strNextString3);
    }

    /* JADX INFO: renamed from: vf */
    private static void m38244vf(JsonReader jsonReader, C9750i c9750i) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("l")) {
                c9750i.f43856vf = jsonReader.nextInt();
            } else if (strNextName.equals(C13009t.f54752m)) {
                int iNextInt = jsonReader.nextInt();
                if (iNextInt > 3 || iNextInt < 0) {
                    c9750i.f43855a = 0;
                } else {
                    c9750i.f43855a = iNextInt;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }
}
