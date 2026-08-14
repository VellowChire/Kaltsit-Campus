package com.byazt.p436ii;

import android.util.JsonReader;
import android.util.JsonToken;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.C10679g;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.ww */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 30})
public class C8361ww {
    /* JADX INFO: renamed from: vf */
    public static C10679g m38308vf(JsonReader jsonReader, C8317w c8317w) throws IOException {
        return new C10679g(c8317w, C8328c.m38218vf(jsonReader, c8317w, C8084fo.m36265vf(), C8357td.f36811vf, jsonReader.peek() == JsonToken.BEGIN_OBJECT, false));
    }
}
