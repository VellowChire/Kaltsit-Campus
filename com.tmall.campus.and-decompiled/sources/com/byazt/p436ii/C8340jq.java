package com.byazt.p436ii;

import android.util.JsonReader;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.ii.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 868, 181})
public class C8340jq implements InterfaceC8344m<Integer> {

    /* JADX INFO: renamed from: vf */
    public static final C8340jq f36806vf = new C8340jq();

    private C8340jq() {
    }

    @Override // com.byazt.p436ii.InterfaceC8344m
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public Integer mo38245a(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(C8358tn.m38298a(jsonReader) * f));
    }
}
