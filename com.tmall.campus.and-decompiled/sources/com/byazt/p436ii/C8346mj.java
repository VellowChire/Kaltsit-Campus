package com.byazt.p436ii;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 120})
public class C8346mj implements InterfaceC8344m<Integer> {

    /* JADX INFO: renamed from: vf */
    public static final C8346mj f36809vf = new C8346mj();

    private C8346mj() {
    }

    @Override // com.byazt.p436ii.InterfaceC8344m
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public Integer mo38245a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        double dNextDouble = jsonReader.nextDouble();
        double dNextDouble2 = jsonReader.nextDouble();
        double dNextDouble3 = jsonReader.nextDouble();
        double dNextDouble4 = jsonReader.peek() == JsonToken.NUMBER ? jsonReader.nextDouble() : 1.0d;
        if (z) {
            jsonReader.endArray();
        }
        if (dNextDouble <= 1.0d && dNextDouble2 <= 1.0d && dNextDouble3 <= 1.0d) {
            dNextDouble *= 255.0d;
            dNextDouble2 *= 255.0d;
            dNextDouble3 *= 255.0d;
            if (dNextDouble4 <= 1.0d) {
                dNextDouble4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dNextDouble4, (int) dNextDouble, (int) dNextDouble2, (int) dNextDouble3));
    }
}
