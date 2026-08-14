package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p401gx.C8085g;
import com.byazt.p448iu.C8434h;
import com.byazt.p626rg.C9753vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ii.xj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 1282})
public class C8362xj implements InterfaceC8344m<C8434h> {

    /* JADX INFO: renamed from: vf */
    public static final C8362xj f36813vf = new C8362xj();

    private C8362xj() {
    }

    @Override // com.byazt.p436ii.InterfaceC8344m
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C8434h mo38245a(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> listM38304vf = null;
        List<PointF> listM38304vf2 = null;
        List<PointF> listM38304vf3 = null;
        boolean zNextBoolean = false;
        while (true) {
            if (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "c":
                        zNextBoolean = jsonReader.nextBoolean();
                        break;
                    case "i":
                        listM38304vf2 = C8358tn.m38304vf(jsonReader, f);
                        break;
                    case "o":
                        listM38304vf3 = C8358tn.m38304vf(jsonReader, f);
                        break;
                    case "v":
                        listM38304vf = C8358tn.m38304vf(jsonReader, f);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else {
                jsonReader.endObject();
                if (jsonReader.peek() == JsonToken.END_ARRAY) {
                    jsonReader.endArray();
                }
                if (listM38304vf == null || listM38304vf2 == null || listM38304vf3 == null) {
                    throw new IllegalArgumentException("Shape data was missing information.");
                }
                if (listM38304vf.isEmpty()) {
                    return new C8434h(new PointF(), false, Collections.emptyList());
                }
                int size = listM38304vf.size();
                PointF pointF = listM38304vf.get(0);
                ArrayList arrayList = new ArrayList(size);
                for (int i = 1; i < size; i++) {
                    PointF pointF2 = listM38304vf.get(i);
                    int i2 = i - 1;
                    arrayList.add(new C9753vf(C8085g.m36291vf(listM38304vf.get(i2), listM38304vf3.get(i2)), C8085g.m36291vf(pointF2, listM38304vf2.get(i)), pointF2));
                }
                if (zNextBoolean) {
                    PointF pointF3 = listM38304vf.get(0);
                    int i3 = size - 1;
                    arrayList.add(new C9753vf(C8085g.m36291vf(listM38304vf.get(i3), listM38304vf3.get(i3)), C8085g.m36291vf(pointF3, listM38304vf2.get(0)), pointF3));
                }
                return new C8434h(pointF, zNextBoolean, arrayList);
            }
        }
    }
}
