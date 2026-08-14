package com.kwad.components.core.offline.p1008a.p1014f;

import android.content.Context;
import com.kwad.components.offline.api.p1051tk.ITkOfflineCompo;
import com.kwad.components.offline.api.p1051tk.TKDownloadListener;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.components.InterfaceC14511b;
import com.kwad.sdk.components.InterfaceC14529t;

/* JADX INFO: renamed from: com.kwad.components.core.offline.a.f.c */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC13786c extends InterfaceC14511b {
    /* JADX INFO: renamed from: a */
    InterfaceC14529t mo63977a(Context context, String str, int i, int i2, boolean z);

    StyleTemplate checkStyleTemplateById(Context context, String str, String str2, String str3, int i);

    String getJsBaseDir(Context context, String str);

    ITkOfflineCompo.TKState getState();

    void loadTkFileByTemplateId(Context context, String str, String str2, String str3, int i, TKDownloadListener tKDownloadListener);

    void onDestroy();
}
