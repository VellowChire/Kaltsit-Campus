package com.kwad.components.core.emotion;

import android.app.Application;
import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.network.InterfaceC15087g;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.emotion.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13619a {
    /* JADX INFO: renamed from: a */
    public static void m63366a(final Application application) {
        new AbstractC15096l<C13620b, EmotionPackageResponse>() { // from class: com.kwad.components.core.emotion.a.1
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            public final /* synthetic */ InterfaceC15086f createRequest() {
                return m63368qO();
            }

            @NonNull
            /* JADX INFO: renamed from: qO */
            private static C13620b m63368qO() {
                return new C13620b();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            /* JADX INFO: renamed from: at, reason: merged with bridge method [inline-methods] */
            public EmotionPackageResponse parseData(String str) {
                EmotionPackageResponse emotionPackageResponse = new EmotionPackageResponse();
                emotionPackageResponse.parseJson(new JSONObject(str));
                C13637f.m63460b(application, emotionPackageResponse.getFullJson());
                return emotionPackageResponse;
            }
        }.request(new InterfaceC15087g<C13620b, EmotionPackageResponse>() { // from class: com.kwad.components.core.emotion.a.2
            @Override // com.kwad.sdk.core.network.InterfaceC15087g
            public final /* bridge */ /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
            }

            @Override // com.kwad.sdk.core.network.InterfaceC15087g
            public final /* bridge */ /* synthetic */ void onStartRequest(@NonNull InterfaceC15086f interfaceC15086f) {
            }

            @Override // com.kwad.sdk.core.network.InterfaceC15087g
            public final /* bridge */ /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
            }
        });
    }
}
