package com.byazt.p436ii;

import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p297cd.C7331dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.p1574uc.crashsdk.export.LogType;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.s */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, LogType.UNEXP_OTHER})
public class C8355s implements InterfaceC8344m<C7331dt> {

    /* JADX INFO: renamed from: vf */
    public static final C8355s f36810vf = new C8355s();

    private C8355s() {
    }

    @Override // com.byazt.p436ii.InterfaceC8344m
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C7331dt mo38245a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float fNextDouble = (float) jsonReader.nextDouble();
        float fNextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new C7331dt((fNextDouble / 100.0f) * f, (fNextDouble2 / 100.0f) * f);
    }
}
