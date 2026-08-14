package com.byazt.p436ii;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.byazt.p297cd.C7333vf;
import com.byazt.p302ci.C7348a;
import com.byazt.p302ci.C7350fo;
import com.byazt.p302ci.C7355l;
import com.byazt.p302ci.C7361z;
import com.byazt.p320dd.C7490y;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8317w;
import com.byazt.p448iu.C8444vf;
import com.byazt.p448iu.InterfaceC8442t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.byazt.ii.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 193})
public class C8329cp {
    /* JADX INFO: renamed from: vf */
    public static C7490y m38223vf(C8317w c8317w) {
        Rect rectM38054dt = c8317w.m38054dt();
        return new C7490y(Collections.emptyList(), c8317w, "__container", -1L, C7490y.vf.PRE_COMP, -1L, null, Collections.emptyList(), new C7355l(), 0, 0, 0, 0.0f, 0.0f, rectM38054dt.width(), rectM38054dt.height(), null, null, Collections.emptyList(), C7490y.a.NONE, null, false, null, null);
    }

    /* JADX INFO: renamed from: vf */
    public static C7490y m38222vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        ArrayList arrayList;
        C7490y.a aVar = C7490y.a.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        C7490y.a aVar2 = aVar;
        C7490y.vf vfVar = null;
        String strNextString = null;
        C7355l c7355lM38292vf = null;
        C7350fo c7350foM38235w = null;
        C7361z c7361zM38212vf = null;
        C7348a c7348aM38231vf = null;
        C8444vf c8444vfM38250vf = null;
        C8335fo c8335foM38313vf = null;
        long jNextInt = 0;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fM38063mj = 0.0f;
        long jNextInt2 = -1;
        float fNextDouble4 = 1.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        float fNextDouble5 = 0.0f;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "parent":
                    jNextInt2 = jsonReader.nextInt();
                    break;
                case "shapes":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        InterfaceC8442t interfaceC8442tM38310vf = C8363y.m38310vf(jsonReader, c8317w);
                        if (interfaceC8442tM38310vf != null) {
                            arrayList3.add(interfaceC8442tM38310vf);
                        }
                    }
                    jsonReader.endArray();
                    break;
                case "h":
                    fNextDouble3 = (float) (jsonReader.nextDouble() * ((double) C8084fo.m36265vf()));
                    break;
                case "t":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                c7361zM38212vf = C8326a.m38212vf(jsonReader, c8317w);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (strNextName2.equals("d")) {
                            c7350foM38235w = C8331dt.m38235w(jsonReader, c8317w);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case "w":
                    fNextDouble2 = (float) (jsonReader.nextDouble() * ((double) C8084fo.m36265vf()));
                    break;
                case "cl":
                    strNextString3 = jsonReader.nextString();
                    break;
                case "ef":
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals("nm")) {
                                arrayList4.add(jsonReader.nextString());
                            } else if (strNextName3.equals(C3770a.f5517s)) {
                                int iNextInt3 = jsonReader.nextInt();
                                if (iNextInt3 == 29) {
                                    c8444vfM38250vf = C8339i.m38250vf(jsonReader, c8317w);
                                } else if (iNextInt3 == 25) {
                                    c8335foM38313vf = new C8365z().m38313vf(jsonReader, c8317w);
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    c8317w.m38071vf("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList4)));
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ip":
                    fNextDouble5 = (float) jsonReader.nextDouble();
                    break;
                case "ks":
                    c7355lM38292vf = C8356t.m38292vf(jsonReader, c8317w);
                    break;
                case "nm":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "op":
                    fM38063mj = (float) jsonReader.nextDouble();
                    break;
                case "sc":
                    color = Color.parseColor(jsonReader.nextString());
                    break;
                case "sh":
                    iNextInt2 = (int) (jsonReader.nextInt() * C8084fo.m36265vf());
                    break;
                case "sr":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case "st":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "sw":
                    iNextInt = (int) (jsonReader.nextInt() * C8084fo.m36265vf());
                    break;
                case "tm":
                    c7348aM38231vf = C8331dt.m38231vf(jsonReader, c8317w, false);
                    break;
                case "tt":
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= C7490y.a.values().length) {
                        c8317w.m38071vf("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                        break;
                    } else {
                        aVar2 = C7490y.a.values()[iNextInt4];
                        int i = AnonymousClass1.f36799vf[aVar2.ordinal()];
                        if (i == 1) {
                            c8317w.m38071vf("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            c8317w.m38071vf("Unsupported matte type: Luma Inverted");
                        }
                        c8317w.m38069vf(1);
                        break;
                    }
                    break;
                case "ty":
                    int iNextInt5 = jsonReader.nextInt();
                    vfVar = C7490y.vf.UNKNOWN;
                    if (iNextInt5 >= vfVar.ordinal()) {
                        break;
                    } else {
                        vfVar = C7490y.vf.values()[iNextInt5];
                        break;
                    }
                    break;
                case "ind":
                    jNextInt = jsonReader.nextInt();
                    break;
                case "refId":
                    strNextString = jsonReader.nextString();
                    break;
                case "masksProperties":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(C8332e.m38236vf(jsonReader, c8317w));
                    }
                    c8317w.m38069vf(arrayList2.size());
                    jsonReader.endArray();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (fNextDouble5 > 0.0f) {
            arrayList = arrayList2;
            arrayList5.add(new C7333vf(c8317w, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble5)));
        } else {
            arrayList = arrayList2;
        }
        if (fM38063mj <= 0.0f) {
            fM38063mj = c8317w.m38063mj();
        }
        arrayList5.add(new C7333vf(c8317w, fValueOf2, fValueOf2, null, fNextDouble5, Float.valueOf(fM38063mj)));
        arrayList5.add(new C7333vf(c8317w, fValueOf, fValueOf, null, fM38063mj, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(strNextString3)) {
            c8317w.m38071vf("Convert your Illustrator layers to shape layers.");
        }
        return new C7490y(arrayList3, c8317w, strNextString2, jNextInt, vfVar, jNextInt2, strNextString, arrayList, c7355lM38292vf, iNextInt, iNextInt2, color, fNextDouble4, fNextDouble, fNextDouble2, fNextDouble3, c7350foM38235w, c7361zM38212vf, arrayList5, aVar2, c7348aM38231vf, zNextBoolean, c8444vfM38250vf, c8335foM38313vf);
    }

    /* JADX INFO: renamed from: com.byazt.ii.cp$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 868, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DOWNLOAD_BYTES})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f36799vf;

        static {
            int[] iArr = new int[C7490y.a.values().length];
            f36799vf = iArr;
            try {
                iArr[C7490y.a.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36799vf[C7490y.a.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
