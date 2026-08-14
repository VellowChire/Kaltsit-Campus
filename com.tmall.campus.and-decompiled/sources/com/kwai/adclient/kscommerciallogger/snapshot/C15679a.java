package com.kwai.adclient.kscommerciallogger.snapshot;

import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.snapshot.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15679a extends C15681c {
    public C15679a(String str) {
        super(str, 0);
    }

    @Override // com.kwai.adclient.kscommerciallogger.snapshot.C15681c
    /* JADX INFO: renamed from: iM */
    public final synchronized C15682d mo71637iM(String str) {
        return new C15680b(DXRecyclerLayout.LOAD_MORE_EMPTY);
    }

    @Override // com.kwai.adclient.kscommerciallogger.snapshot.C15681c
    /* JADX INFO: renamed from: iN */
    public final JSONObject mo71638iN(String str) {
        return new JSONObject();
    }
}
