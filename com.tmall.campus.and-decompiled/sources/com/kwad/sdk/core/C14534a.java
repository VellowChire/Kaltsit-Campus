package com.kwad.sdk.core;

import android.text.TextUtils;
import com.kwad.sdk.core.download.DownloadParams;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14534a {
    private ConcurrentHashMap<String, DownloadParams> aKL;
    private ConcurrentHashMap<String, AdTemplate> aKM;

    public /* synthetic */ C14534a(byte b) {
        this();
    }

    private C14534a() {
        this.aKL = new ConcurrentHashMap<>();
        this.aKM = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: IH */
    public static C14534a m67025IH() {
        return a.aKN;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.a$a */
    public static final class a {
        private static final C14534a aKN = new C14534a(0);
    }

    /* JADX INFO: renamed from: dS */
    public final DownloadParams m67027dS(String str) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return null;
        }
        DownloadParams downloadParams = this.aKL.get(str);
        if (downloadParams != null) {
            return downloadParams;
        }
        String string = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext().getSharedPreferences("ksadsdk_notification_download_complete", 0).getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            DownloadParams downloadParams2 = new DownloadParams();
            try {
                downloadParams2.parseJson(new JSONObject(string));
                return downloadParams2;
            } catch (JSONException e) {
                C14994c.printStackTrace(e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: dT */
    public final void m67028dT(String str) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return;
        }
        this.aKL.remove(str);
        ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext().getSharedPreferences("ksadsdk_notification_download_complete", 0).edit().remove(str).apply();
    }

    /* JADX INFO: renamed from: a */
    public final void m67026a(String str, DownloadParams downloadParams) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return;
        }
        this.aKL.put(str, downloadParams);
        ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext().getSharedPreferences("ksadsdk_notification_download_complete", 0).edit().putString(str, downloadParams.toJson().toString()).apply();
    }

    /* JADX INFO: renamed from: dU */
    public final AdTemplate m67029dU(String str) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return null;
        }
        AdTemplate adTemplate = this.aKM.get(str);
        if (adTemplate != null) {
            return adTemplate;
        }
        String string = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext().getSharedPreferences("ksadsdk_notification_download_complete", 0).getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            AdTemplate adTemplate2 = new AdTemplate();
            try {
                adTemplate2.parseJson(new JSONObject(string));
                return adTemplate2;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: dV */
    public final void m67030dV(String str) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return;
        }
        this.aKM.remove(str);
        ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext().getSharedPreferences("ksadsdk_notification_download_complete", 0).edit().remove(str).apply();
    }

    /* JADX INFO: renamed from: e */
    public final void m67031e(String str, AdTemplate adTemplate) {
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext() == null) {
            return;
        }
        this.aKM.put(str, adTemplate);
        ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext().getSharedPreferences("ksadsdk_notification_download_complete", 0).edit().putString(str, adTemplate.toJson().toString()).apply();
    }
}
