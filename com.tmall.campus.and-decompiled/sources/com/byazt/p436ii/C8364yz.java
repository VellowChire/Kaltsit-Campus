package com.byazt.p436ii;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.yz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 434})
public class C8364yz implements InterfaceC8344m<PointF> {

    /* JADX INFO: renamed from: vf */
    public static final C8364yz f36814vf = new C8364yz();

    private C8364yz() {
    }

    @Override // com.byazt.p436ii.InterfaceC8344m
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public PointF mo38245a(JsonReader jsonReader, float f) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
            return C8358tn.m38299a(jsonReader, f);
        }
        if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
            return C8358tn.m38299a(jsonReader, f);
        }
        if (jsonTokenPeek == JsonToken.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(jsonTokenPeek)));
    }
}
