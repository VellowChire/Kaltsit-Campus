package com.byazt.p436ii;

import android.graphics.Rect;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p320dd.C7490y;
import com.byazt.p361fa.C7739dt;
import com.byazt.p401gx.C8084fo;
import com.byazt.p401gx.C8090w;
import com.byazt.p428i.C8209z;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8317w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p626rg.C9749dt;
import com.byazt.p626rg.C9751mj;
import com.byazt.p626rg.C9752t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_ability.modules.WeexZipModule;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ii.p */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 751})
public class C8350p {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: vf */
    public static C8317w m38271vf(JsonReader jsonReader) throws IOException {
        float f;
        byte b;
        float fM36265vf = C8084fo.m36265vf();
        LongSparseArray<C7490y> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArray<C9749dt> sparseArray = new SparseArray<>();
        C8317w.dt dtVar = new C8317w.dt();
        C8317w.a aVar = new C8317w.a();
        C8317w.t tVar = new C8317w.t();
        C8317w.vf vfVar = new C8317w.vf();
        C8317w c8317w = new C8317w();
        jsonReader.beginObject();
        String strNextString = null;
        int iNextInt = 0;
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iNextInt2 = 0;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b2 = -1;
            switch (strNextName.hashCode()) {
                case -1408207997:
                    f = fM36265vf;
                    if (strNextName.equals("assets")) {
                        b2 = 0;
                    }
                    break;
                case -1109732030:
                    f = fM36265vf;
                    if (strNextName.equals("layers")) {
                        b2 = 1;
                    }
                    break;
                case -865448777:
                    f = fM36265vf;
                    if (strNextName.equals("globalEvent")) {
                        b2 = 2;
                    }
                    break;
                case 104:
                    f = fM36265vf;
                    if (strNextName.equals(IAdInterListener.AdReqParam.HEIGHT)) {
                        b = 3;
                        b2 = b;
                    }
                    break;
                case 118:
                    f = fM36265vf;
                    if (strNextName.equals("v")) {
                        b = 4;
                        b2 = b;
                    }
                    break;
                case SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA /* 119 */:
                    f = fM36265vf;
                    if (strNextName.equals("w")) {
                        b = 5;
                        b2 = b;
                    }
                    break;
                case 3208:
                    f = fM36265vf;
                    if (strNextName.equals("dl")) {
                        b = 6;
                        b2 = b;
                    }
                    break;
                case 3276:
                    f = fM36265vf;
                    if (strNextName.equals("fr")) {
                        b = 7;
                        b2 = b;
                    }
                    break;
                case 3292:
                    f = fM36265vf;
                    if (strNextName.equals("gc")) {
                        b = 8;
                        b2 = b;
                    }
                    break;
                case 3367:
                    f = fM36265vf;
                    if (strNextName.equals(TbAuthConstants.f4322IP)) {
                        b = 9;
                        b2 = b;
                    }
                    break;
                case 3553:
                    f = fM36265vf;
                    if (strNextName.equals("op")) {
                        b = 10;
                        b2 = b;
                    }
                    break;
                case 3002509:
                    f = fM36265vf;
                    if (strNextName.equals("area")) {
                        b = 11;
                        b2 = b;
                    }
                    break;
                case 94623709:
                    f = fM36265vf;
                    if (strNextName.equals("chars")) {
                        b = 12;
                        b2 = b;
                    }
                    break;
                case 97615364:
                    f = fM36265vf;
                    if (strNextName.equals("fonts")) {
                        b = 13;
                        b2 = b;
                    }
                    break;
                case 110364485:
                    f = fM36265vf;
                    if (strNextName.equals("timer")) {
                        b = 14;
                        b2 = b;
                    }
                    break;
                case 839250809:
                    f = fM36265vf;
                    if (strNextName.equals("markers")) {
                        b = 15;
                        b2 = b;
                    }
                    break;
                default:
                    f = fM36265vf;
                    break;
            }
            switch (b2) {
                case 0:
                    m38280vf(jsonReader, c8317w, map, map2);
                    break;
                case 1:
                    m38279vf(jsonReader, c8317w, arrayList, longSparseArray);
                    break;
                case 2:
                    m38276vf(jsonReader, tVar);
                    break;
                case 3:
                    iNextInt2 = jsonReader.nextInt();
                    break;
                case 4:
                    String[] strArrSplit = jsonReader.nextString().split("\\.");
                    if (!C8084fo.m36277vf(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c8317w.m38071vf("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 5:
                    iNextInt = jsonReader.nextInt();
                    break;
                case 6:
                    strNextString = jsonReader.nextString();
                    break;
                case 7:
                    fNextDouble3 = (float) jsonReader.nextDouble();
                    break;
                case 8:
                    m38274vf(jsonReader, aVar);
                    break;
                case 9:
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case 10:
                    fNextDouble2 = ((float) jsonReader.nextDouble()) - 0.01f;
                    break;
                case 11:
                    m38277vf(jsonReader, vfVar);
                    break;
                case 12:
                    m38278vf(jsonReader, c8317w, sparseArray);
                    break;
                case 13:
                    m38282vf(jsonReader, map3);
                    break;
                case 14:
                    m38275vf(jsonReader, dtVar);
                    break;
                case 15:
                    m38281vf(jsonReader, arrayList2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            fM36265vf = f;
        }
        float f2 = fM36265vf;
        jsonReader.endObject();
        c8317w.m38070vf(new Rect(0, 0, (int) (iNextInt * f2), (int) (iNextInt2 * f2)), fNextDouble, fNextDouble2, fNextDouble3, arrayList, longSparseArray, map, map2, sparseArray, map3, arrayList2, dtVar, strNextString, aVar, tVar, vfVar);
        return c8317w;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m38277vf(JsonReader jsonReader, C8317w.vf vfVar) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 104) {
                    switch (iHashCode) {
                        case SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA /* 119 */:
                            b = !strNextName.equals("w") ? (byte) -1 : (byte) 2;
                            break;
                        case 120:
                            if (strNextName.equals("x")) {
                                b = 0;
                                break;
                            }
                            break;
                        case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                            if (strNextName.equals("y")) {
                                b = 1;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                } else if (strNextName.equals(IAdInterListener.AdReqParam.HEIGHT)) {
                    b = 3;
                }
                if (b == 0) {
                    vfVar.f36703vf = jsonReader.nextString();
                } else if (b == 1) {
                    vfVar.f36698a = jsonReader.nextString();
                } else if (b == 2) {
                    vfVar.f36702t = jsonReader.nextString();
                } else if (b == 3) {
                    vfVar.f36699dt = jsonReader.nextString();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m38276vf(JsonReader jsonReader, C8317w.t tVar) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != -1291329255) {
                    if (iHashCode != 3239) {
                        if (iHashCode != 107027) {
                            b = (iHashCode == 3237004 && strNextName.equals("inel")) ? (byte) 0 : (byte) -1;
                        } else if (strNextName.equals("lel")) {
                            b = 2;
                        }
                    } else if (strNextName.equals(C13009t.f54753n)) {
                        b = 1;
                    }
                } else if (strNextName.equals("events")) {
                    b = 3;
                }
                if (b == 0) {
                    tVar.f36693a = new int[][]{new int[]{-1, -1}};
                    jsonReader.beginArray();
                    if (jsonReader.hasNext()) {
                        jsonReader.beginArray();
                        for (int i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                tVar.f36693a[0][i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                    }
                    jsonReader.endArray();
                } else if (b == 1) {
                    tVar.f36697vf = jsonReader.nextString();
                } else if (b == 2) {
                    tVar.f36696t = m38268i(jsonReader);
                } else if (b == 3) {
                    tVar.f36695i = m38283w(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m38274vf(JsonReader jsonReader, C8317w.a aVar) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3139) {
                    if (iHashCode != 3232) {
                        if (iHashCode != 3571) {
                            if (iHashCode != 3666) {
                                if (iHashCode != 98713) {
                                    b = (iHashCode == 120609 && strNextName.equals(WeexZipModule.NAME)) ? (byte) 5 : (byte) -1;
                                } else if (strNextName.equals("cpf")) {
                                    b = 4;
                                }
                            } else if (strNextName.equals("se")) {
                                b = 0;
                            }
                        } else if (strNextName.equals(C13009t.f54763x)) {
                            b = 3;
                        }
                    } else if (strNextName.equals("ee")) {
                        b = 2;
                    }
                } else if (strNextName.equals("be")) {
                    b = 1;
                }
                if (b == 0) {
                    aVar.f36677vf = jsonReader.nextInt();
                } else if (b == 1) {
                    aVar.f36672a = m38270t(jsonReader);
                } else if (b == 2) {
                    aVar.f36676t = m38270t(jsonReader);
                } else if (b == 3) {
                    aVar.f36673dt = jsonReader.nextInt();
                } else if (b == 4) {
                    m38266a(jsonReader, aVar);
                } else if (b == 5) {
                    aVar.f36679y = m38265a(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C7739dt m38265a(JsonReader jsonReader) {
        String strNextString;
        String strNextString2;
        String strNextString3;
        String strNextString4;
        byte b;
        try {
            jsonReader.beginObject();
            strNextString = null;
            strNextString2 = null;
            strNextString3 = null;
            strNextString4 = null;
            while (jsonReader.hasNext()) {
                try {
                    String strNextName = jsonReader.nextName();
                    switch (strNextName.hashCode()) {
                        case -332625698:
                            b = !strNextName.equals("baseUrl") ? (byte) -1 : (byte) 1;
                            break;
                        case 107902:
                            if (strNextName.equals("md5")) {
                                b = 2;
                                break;
                            }
                            break;
                        case 116079:
                            if (strNextName.equals("url")) {
                                b = 0;
                                break;
                            }
                            break;
                        case 374523318:
                            if (strNextName.equals("firstImageName")) {
                                b = 3;
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b == 0) {
                        strNextString = jsonReader.nextString();
                    } else if (b == 1) {
                        strNextString2 = jsonReader.nextString();
                    } else if (b == 2) {
                        strNextString3 = jsonReader.nextString();
                    } else if (b == 3) {
                        strNextString4 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                } catch (Exception e) {
                    e = e;
                    C8826qa.m41139vf(e);
                }
            }
            jsonReader.endObject();
        } catch (Exception e2) {
            e = e2;
            strNextString = null;
            strNextString2 = null;
            strNextString3 = null;
            strNextString4 = null;
        }
        if (strNextString == null) {
            return null;
        }
        return new C7739dt(strNextString, strNextString2, strNextString3, strNextString4);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m38266a(JsonReader jsonReader, C8317w.a aVar) {
        byte b;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 3239) {
                    if (iHashCode != 3276) {
                        b = (iHashCode == 107027 && strNextName.equals("lel")) ? (byte) 2 : (byte) -1;
                    } else if (strNextName.equals("fr")) {
                        b = 0;
                    }
                } else if (strNextName.equals(C13009t.f54753n)) {
                    b = 1;
                }
                if (b == 0) {
                    aVar.f36674i = jsonReader.nextInt();
                } else if (b == 1) {
                    aVar.f36678w = jsonReader.nextString();
                } else if (b == 2) {
                    aVar.f36675mj = m38268i(jsonReader);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
        } catch (IOException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: t */
    private static Map<String, Object> m38270t(JsonReader jsonReader) throws IOException {
        HashMap map = new HashMap();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "el":
                    map.put(C13009t.f54753n, jsonReader.nextString());
                    break;
                case "lel":
                    map.put("lel", m38268i(jsonReader));
                    break;
                case "lottie_back":
                    JSONObject jSONObject = new JSONObject();
                    map.put("lottie_back", jSONObject);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.hashCode();
                        if (strNextName2.equals(LiveConfigKey.HIGH)) {
                            try {
                                jSONObject.putOpt(LiveConfigKey.HIGH, Integer.valueOf(jsonReader.nextInt()));
                                jSONObject.putOpt("vid", "lottie_back");
                            } catch (JSONException e) {
                                C8826qa.m41139vf(e);
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        Object objRemove = map.remove("lottie_back");
        if (objRemove instanceof JSONObject) {
            Object obj = map.get("lel");
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(objRemove);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(objRemove);
                map.put("lel", jSONArray);
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a7  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m38275vf(JsonReader jsonReader, C8317w.dt dtVar) {
        int i;
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                switch (jsonReader.nextName()) {
                    case "ke":
                        dtVar.f36689vf = jsonReader.nextInt();
                        break;
                    case "id":
                        dtVar.f36680a = jsonReader.nextString();
                        break;
                    case "tl":
                        dtVar.f36688t = jsonReader.nextString();
                        break;
                    case "at":
                        dtVar.f36681dt = jsonReader.nextString();
                        break;
                    case "inel":
                        dtVar.f36684i = new int[]{-1, -1};
                        jsonReader.beginArray();
                        for (i = 0; i < 2; i++) {
                            if (jsonReader.hasNext()) {
                                dtVar.f36684i[i] = jsonReader.nextInt();
                            }
                        }
                        jsonReader.endArray();
                        break;
                    case "el":
                        dtVar.f36690w = jsonReader.nextString();
                        break;
                    case "lel":
                        dtVar.f36687mj = m38268i(jsonReader);
                        break;
                    case "begin_el":
                        dtVar.f36691y = jsonReader.nextString();
                        break;
                    case "begin_lel":
                        dtVar.f36683g = m38268i(jsonReader);
                        break;
                    case "lo":
                        dtVar.f36682fo = jsonReader.nextInt();
                        break;
                    case "tp":
                        dtVar.f36692z = jsonReader.nextInt();
                        break;
                    case "ids":
                        dtVar.f36686l = m38267dt(jsonReader);
                        break;
                    case "kp":
                        dtVar.f36685ju = jsonReader.nextInt();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: dt */
    private static String[] m38267dt(JsonReader jsonReader) {
        String[] strArr = null;
        try {
            jsonReader.beginArray();
            strArr = new String[3];
            for (int i = 0; i < 3; i++) {
                if (jsonReader.hasNext()) {
                    strArr[i] = jsonReader.nextString();
                }
            }
            jsonReader.endArray();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: vf */
    private static void m38279vf(JsonReader jsonReader, C8317w c8317w, List<C7490y> list, LongSparseArray<C7490y> longSparseArray) throws IOException {
        jsonReader.beginArray();
        int i = 0;
        while (jsonReader.hasNext()) {
            C7490y c7490yM38222vf = C8329cp.m38222vf(jsonReader, c8317w);
            if (c7490yM38222vf.m32037z() == C7490y.vf.IMAGE) {
                i++;
            }
            list.add(c7490yM38222vf);
            longSparseArray.put(c7490yM38222vf.m32022i(), c7490yM38222vf);
            if (i > 4) {
                C8090w.m36330a("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.endArray();
    }

    /* JADX INFO: renamed from: vf */
    private static void m38280vf(JsonReader jsonReader, C8317w c8317w, Map<String, List<C7490y>> map, Map<String, C8304g> map2) throws IOException {
        int i;
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            String strNextString4 = null;
            List<C8304g.t> listM38269mj = null;
            String strNextString5 = null;
            int[][] iArr = null;
            JSONArray jSONArrayM38268i = null;
            String strNextString6 = null;
            String strNextString7 = null;
            C8304g.vf vfVar = null;
            C8304g.a aVar = null;
            String strM38283w = null;
            int iNextInt = 0;
            int iNextInt2 = 0;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "events":
                        strM38283w = m38283w(jsonReader);
                        break;
                    case "layers":
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            C7490y c7490yM38222vf = C8329cp.m38222vf(jsonReader, c8317w);
                            longSparseArray.put(c7490yM38222vf.m32022i(), c7490yM38222vf);
                            arrayList.add(c7490yM38222vf);
                            iNextInt = iNextInt;
                        }
                        i = iNextInt;
                        jsonReader.endArray();
                        iNextInt = i;
                        break;
                    case "rotate":
                        if (jsonReader.peek() == JsonToken.NULL) {
                            jsonReader.nextNull();
                            i = iNextInt;
                            iNextInt = i;
                            break;
                        } else {
                            C8304g.a aVar2 = new C8304g.a();
                            jsonReader.beginObject();
                            m38272vf(jsonReader, aVar2);
                            jsonReader.endObject();
                            aVar = aVar2;
                            break;
                        }
                        break;
                    case "ugen_v":
                        strNextString7 = jsonReader.nextString();
                        break;
                    case "h":
                        iNextInt2 = jsonReader.nextInt();
                        break;
                    case "p":
                        strNextString2 = jsonReader.nextString();
                        break;
                    case "u":
                        strNextString3 = jsonReader.nextString();
                        break;
                    case "w":
                        iNextInt = jsonReader.nextInt();
                        break;
                    case "el":
                        strNextString5 = jsonReader.nextString();
                        break;
                    case "id":
                        strNextString = jsonReader.nextString();
                        break;
                    case "rc":
                        if (jsonReader.peek() == JsonToken.NULL) {
                            jsonReader.nextNull();
                            i = iNextInt;
                            iNextInt = i;
                            break;
                        } else {
                            C8304g.vf vfVar2 = new C8304g.vf();
                            jsonReader.beginObject();
                            m38273vf(jsonReader, vfVar2);
                            jsonReader.endObject();
                            vfVar = vfVar2;
                            break;
                        }
                        break;
                    case "tc":
                        jsonReader.beginArray();
                        listM38269mj = m38269mj(jsonReader);
                        jsonReader.endArray();
                        break;
                    case "lel":
                        jSONArrayM38268i = m38268i(jsonReader);
                        break;
                    case "md5":
                        strNextString6 = jsonReader.nextString();
                        break;
                    case "rel":
                        strNextString4 = jsonReader.nextString();
                        break;
                    case "inel":
                        iArr = new int[][]{new int[]{-1, -1}};
                        jsonReader.beginArray();
                        if (jsonReader.hasNext()) {
                            jsonReader.beginArray();
                            for (int i2 = 0; i2 < 2; i2++) {
                                if (jsonReader.hasNext()) {
                                    iArr[0][i2] = jsonReader.nextInt();
                                }
                            }
                            jsonReader.endArray();
                        }
                        jsonReader.endArray();
                        break;
                    default:
                        jsonReader.skipValue();
                        i = iNextInt;
                        iNextInt = i;
                        break;
                }
            }
            int i3 = iNextInt;
            jsonReader.endObject();
            if (strNextString2 != null) {
                C8304g c8304g = new C8304g(i3, iNextInt2, strNextString, strNextString2, strNextString3, strNextString4, listM38269mj, strNextString5, iArr, jSONArrayM38268i, strNextString6, strNextString7, vfVar, aVar, strM38283w);
                map2.put(c8304g.m37957l(), c8304g);
            } else {
                map.put(strNextString, arrayList);
            }
        }
        jsonReader.endArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static JSONArray m38268i(JsonReader jsonReader) {
        byte b;
        JSONArray jSONArray = new JSONArray();
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 3324) {
                        b = (iHashCode == 116753 && strNextName.equals("vid")) ? (byte) 0 : (byte) -1;
                    } else if (strNextName.equals(LiveConfigKey.HIGH)) {
                        b = 1;
                    }
                    if (b == 0) {
                        try {
                            jSONObject.put("vid", jsonReader.nextString());
                        } catch (JSONException e) {
                            C8826qa.m41139vf(e);
                        }
                    } else if (b == 1) {
                        try {
                            jSONObject.put(LiveConfigKey.HIGH, jsonReader.nextInt());
                        } catch (JSONException e2) {
                            C8826qa.m41139vf(e2);
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        } catch (Exception e3) {
            C8826qa.m41139vf(e3);
        }
        return jSONArray;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m38283w(JsonReader jsonReader) {
        byte b;
        JSONArray jSONArray = new JSONArray();
        try {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                JSONObject jSONObject = new JSONObject();
                jSONArray.put(jSONObject);
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    int iHashCode = strNextName.hashCode();
                    if (iHashCode != 3551) {
                        b = (iHashCode == 2069097 && strNextName.equals("handlers")) ? (byte) 1 : (byte) -1;
                    } else if (strNextName.equals(DAttrConstant.VIEW_EVENT_FLAG)) {
                        b = 0;
                    }
                    if (b == 0) {
                        try {
                            jSONObject.put(DAttrConstant.VIEW_EVENT_FLAG, jsonReader.nextString());
                        } catch (JSONException e) {
                            C8826qa.m41139vf(e);
                        }
                    } else if (b == 1) {
                        try {
                            JSONArray jSONArray2 = new JSONArray();
                            jsonReader.beginArray();
                            while (jsonReader.hasNext()) {
                                jSONArray2.put(jsonReader.nextString());
                            }
                            jsonReader.endArray();
                            jSONObject.put("handlers", jSONArray2);
                        } catch (JSONException e2) {
                            C8826qa.m41139vf(e2);
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            }
            jsonReader.endArray();
        } catch (Exception e3) {
            C8826qa.m41139vf(e3);
        }
        return jSONArray.length() > 0 ? jSONArray.toString() : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m38273vf(JsonReader jsonReader, C8304g.vf vfVar) {
        byte b;
        while (jsonReader.hasNext()) {
            try {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != -2128704353) {
                    b = (iHashCode == 3308 && strNextName.equals("gs")) ? (byte) 1 : (byte) -1;
                } else if (strNextName.equals("is_secondary")) {
                    b = 0;
                }
                if (b == 0) {
                    vfVar.f36569a = jsonReader.nextBoolean();
                } else if (b == 1) {
                    if (jsonReader.peek() == JsonToken.NULL) {
                        jsonReader.nextNull();
                    } else {
                        vfVar.f36570vf = new C8304g.vf.C25993vf();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            if (strNextName2.hashCode() == 114 && strNextName2.equals(C13009t.f54750k)) {
                                vfVar.f36570vf.f36571vf = (float) jsonReader.nextDouble();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                    }
                } else {
                    jsonReader.skipValue();
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m38272vf(JsonReader jsonReader, C8304g.a aVar) {
        byte b;
        while (jsonReader.hasNext()) {
            try {
                String strNextName = jsonReader.nextName();
                switch (strNextName.hashCode()) {
                    case 120:
                        b = !strNextName.equals("x") ? (byte) -1 : (byte) 0;
                        break;
                    case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                        if (strNextName.equals("y")) {
                            b = 1;
                            break;
                        }
                        break;
                    case 122:
                        if (strNextName.equals(C8209z.f35854vf)) {
                            b = 2;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0) {
                    aVar.f36552vf = jsonReader.nextInt();
                } else if (b == 1) {
                    aVar.f36550a = jsonReader.nextInt();
                } else if (b == 2) {
                    aVar.f36551t = jsonReader.nextInt();
                } else {
                    jsonReader.skipValue();
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00ec  */
    /* JADX INFO: renamed from: mj */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<C8304g.t> m38269mj(JsonReader jsonReader) {
        byte b;
        try {
            ArrayList arrayList = new ArrayList();
            while (jsonReader.hasNext()) {
                C8304g.t tVar = new C8304g.t();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    switch (jsonReader.nextName()) {
                        case "l":
                            tVar.f36563vf = jsonReader.nextInt();
                            break;
                        case "le":
                            tVar.f36553a = jsonReader.nextInt();
                            break;
                        case "s":
                            tVar.f36564w = jsonReader.nextInt();
                            break;
                        case "els":
                            tVar.f36561mj = jsonReader.nextString();
                            break;
                        case "c":
                            tVar.f36554dt = jsonReader.nextString();
                            break;
                        case "fcl":
                            tVar.f36562t = jsonReader.nextString();
                            break;
                        case "bold":
                            tVar.f36565y = jsonReader.nextInt();
                            break;
                        case "f":
                            tVar.f36558i = jsonReader.nextString();
                            break;
                        case "bs":
                            tVar.f36556g = jsonReader.nextInt();
                            break;
                        case "ali":
                            tVar.f36555fo = jsonReader.nextString();
                            break;
                        case "ul":
                            tVar.f36566z = m38284y(jsonReader);
                            break;
                        case "st":
                            tVar.f36560l = m38284y(jsonReader);
                            break;
                        case "ml":
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String strNextName = jsonReader.nextName();
                                int iHashCode = strNextName.hashCode();
                                if (iHashCode != 108) {
                                    b = (iHashCode == 109 && strNextName.equals(C13009t.f54752m)) ? (byte) 0 : (byte) -1;
                                } else if (strNextName.equals("l")) {
                                    b = 1;
                                }
                                if (b == 0) {
                                    tVar.f36559ju = jsonReader.nextInt();
                                } else if (b == 1) {
                                    tVar.f36557h = jsonReader.nextInt();
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                arrayList.add(tVar);
            }
            return arrayList;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C8304g.t.vf m38284y(JsonReader jsonReader) {
        byte b;
        try {
            C8304g.t.vf vfVar = new C8304g.t.vf();
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                int iHashCode = strNextName.hashCode();
                if (iHashCode != 99) {
                    b = (iHashCode == 3706 && strNextName.equals("tn")) ? (byte) 0 : (byte) -1;
                } else if (strNextName.equals("c")) {
                    b = 1;
                }
                if (b == 0) {
                    vfVar.f36568vf = jsonReader.nextInt();
                } else if (b == 1) {
                    vfVar.f36567a = jsonReader.nextString();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            return vfVar;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m38282vf(JsonReader jsonReader, Map<String, C9752t> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            if (strNextName.equals("list")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    C9752t c9752tM38248vf = C8338h.m38248vf(jsonReader);
                    map.put(c9752tM38248vf.m46988a(), c9752tM38248vf);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    /* JADX INFO: renamed from: vf */
    private static void m38278vf(JsonReader jsonReader, C8317w c8317w, SparseArray<C9749dt> sparseArray) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            C9749dt c9749dtM38252vf = C8341ju.m38252vf(jsonReader, c8317w);
            sparseArray.put(c9749dtM38252vf.hashCode(), c9749dtM38252vf);
        }
        jsonReader.endArray();
    }

    /* JADX INFO: renamed from: vf */
    private static void m38281vf(JsonReader jsonReader, List<C9751mj> list) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "cm":
                        strNextString = jsonReader.nextString();
                        break;
                    case "dr":
                        fNextDouble2 = (float) jsonReader.nextDouble();
                        break;
                    case "tm":
                        fNextDouble = (float) jsonReader.nextDouble();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            list.add(new C9751mj(strNextString, fNextDouble, fNextDouble2));
        }
        jsonReader.endArray();
    }
}
