package com.kwad.sdk.crash.report.upload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15637y;
import com.taobao.android.weex_ability.modules.WeexZipModule;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.upload.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15316d {
    /* JADX INFO: renamed from: a */
    public static void m69814a(@NonNull final File file, boolean z, @Nullable final CountDownLatch countDownLatch) {
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "upload()" + Thread.currentThread());
        final C15318f c15318f = new C15318f();
        c15318f.bgh = C15580bf.getDeviceId();
        HashMap map = new HashMap();
        map.put("mLogUUID", C15325g.m69863gI(file.getName()));
        c15318f.bgj = new JSONObject((Map<?, ?>) map).toString();
        c15318f.bgk = C15637y.getExtension(file.getName());
        c15318f.bgm = file;
        final boolean z2 = true;
        new AbstractC15096l<C15315c, GetUploadTokenResult>() { // from class: com.kwad.sdk.crash.report.upload.d.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean isPostByJson() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m69816gH(str);
            }

            @NonNull
            /* JADX INFO: renamed from: gH */
            private static GetUploadTokenResult m69816gH(String str) {
                JSONObject jSONObject = new JSONObject(str);
                GetUploadTokenResult getUploadTokenResult = new GetUploadTokenResult();
                getUploadTokenResult.parseJson(jSONObject);
                return getUploadTokenResult;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: QL, reason: merged with bridge method [inline-methods] */
            public C15315c createRequest() {
                return new C15315c(C15580bf.getDeviceId(), c15318f.bgg, WeexZipModule.NAME);
            }
        }.request(new AbstractC15099o<C15315c, GetUploadTokenResult>() { // from class: com.kwad.sdk.crash.report.upload.d.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m69817a((C15315c) interfaceC15086f, i, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C15315c c15315c, @NonNull GetUploadTokenResult getUploadTokenResult) throws Throwable {
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", "onSuccess url=" + c15315c.getUrl() + " ---{" + getUploadTokenResult.uploadToken);
                if (getUploadTokenResult.isResultOk()) {
                    C15318f c15318f2 = c15318f;
                    c15318f2.bgl = getUploadTokenResult.uploadToken;
                    C15314b.m69811a(file, c15318f2, new InterfaceC15313a() { // from class: com.kwad.sdk.crash.report.upload.d.2.1
                        @Override // com.kwad.sdk.crash.report.upload.InterfaceC15313a
                        /* JADX INFO: renamed from: QJ */
                        public final void mo69808QJ() {
                            CountDownLatch countDownLatch2 = countDownLatch;
                            if (countDownLatch2 != null) {
                                countDownLatch2.countDown();
                            }
                        }

                        @Override // com.kwad.sdk.crash.report.upload.InterfaceC15313a
                        /* JADX INFO: renamed from: QK */
                        public final void mo69809QK() {
                            C14994c.m68247d("AnrAndNativeAdExceptionCollector", "uploadLogFile onSuccess " + Thread.currentThread() + " delete file:" + file.getPath());
                            CountDownLatch countDownLatch2 = countDownLatch;
                            if (countDownLatch2 != null) {
                                countDownLatch2.countDown();
                            }
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            if (z2) {
                                C15637y.delete(file.getPath());
                            }
                        }
                    });
                }
            }

            /* JADX INFO: renamed from: a */
            private static void m69817a(@NonNull C15315c c15315c, int i, String str) {
                C14994c.m68247d("AnrAndNativeAdExceptionCollector", "onError errorCode=" + i + "errorMsg=" + str + "url=" + c15315c.getUrl());
            }
        });
    }
}
