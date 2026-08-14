package com.kwad.sdk.collector;

import android.content.Context;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.collector.model.InterfaceC14463d;
import com.kwad.sdk.collector.model.InterfaceC14464e;
import com.kwad.sdk.collector.model.jni.UploadEntryNative;
import com.kwad.sdk.collector.p1086a.C14449b;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.utils.C15548ac;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.collector.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C14459j {
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m66709a(Context context, AppStatusRules appStatusRules) {
        long jObtainUploadConfigFileMaxSize = appStatusRules.obtainUploadConfigFileMaxSize();
        List<InterfaceC14463d> uploadTargets = appStatusRules.getUploadTargets();
        if (uploadTargets == null) {
            return;
        }
        List<InterfaceC14464e> listMo66669a = C14450b.m66671HX().mo66669a(uploadTargets, jObtainUploadConfigFileMaxSize, new File(Environment.getExternalStorageDirectory(), "/Android/data/").getAbsolutePath() + "/");
        List<UploadEntryNative> listM66710bH = m66710bH(context);
        if (listM66710bH != null) {
            listMo66669a.addAll(listM66710bH);
            HashSet hashSet = new HashSet(listMo66669a);
            listMo66669a.clear();
            listMo66669a.addAll(hashSet);
        }
        m66712d(context, listMo66669a);
    }

    @RequiresApi(api = 19)
    /* JADX INFO: renamed from: d */
    private static void m66712d(final Context context, final List<InterfaceC14464e> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        new AbstractC15096l<C14449b, CollectResponse>() { // from class: com.kwad.sdk.collector.j.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean enableMonitorReport() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m66714dn(str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: Ic, reason: merged with bridge method [inline-methods] */
            public C14449b createRequest() {
                return new C14449b(list);
            }

            @NonNull
            /* JADX INFO: renamed from: dn */
            private static CollectResponse m66714dn(String str) {
                CollectResponse collectResponse = new CollectResponse();
                collectResponse.parseJson(new JSONObject(str));
                return collectResponse;
            }
        }.request(new AbstractC15099o<C14449b, CollectResponse>() { // from class: com.kwad.sdk.collector.j.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onStartRequest(@NonNull C14449b c14449b) {
                super.onStartRequest(c14449b);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C14449b c14449b, @NonNull CollectResponse collectResponse) {
                super.onSuccess(c14449b, collectResponse);
                m66715Id();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C14449b c14449b, int i, String str) {
                super.onError(c14449b, i, str);
            }

            /* JADX INFO: renamed from: Id */
            private synchronized void m66715Id() {
                C14459j.m66711bI(context);
            }
        });
    }

    /* JADX INFO: renamed from: bH */
    private static List<UploadEntryNative> m66710bH(Context context) {
        File file = new File(context.getApplicationInfo().dataDir, "LOCAL_TEMP_UPLOAD_FAILURE_JSON");
        if (!file.exists()) {
            return null;
        }
        try {
            return C15548ac.m70820hL(C15326h.m69870J(file));
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: bI */
    public static void m66711bI(Context context) {
        try {
            File file = new File(context.getApplicationInfo().dataDir, "LOCAL_TEMP_UPLOAD_FAILURE_JSON");
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }
}
