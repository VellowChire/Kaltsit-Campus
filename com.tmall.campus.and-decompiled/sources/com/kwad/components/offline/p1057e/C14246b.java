package com.kwad.components.offline.p1057e;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c;
import com.kwad.components.offline.api.p1051tk.IOfflineCompoTachikomaContext;
import com.kwad.components.offline.api.p1051tk.ITkOfflineCompo;
import com.kwad.components.offline.api.p1051tk.TKDownloadListener;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.components.offline.p1057e.p1058a.C14245i;
import com.kwad.sdk.components.InterfaceC14529t;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.offline.e.b */
/* JADX INFO: loaded from: classes5.dex */
public class C14246b implements InterfaceC13786c {
    private final ITkOfflineCompo axT;

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    public C14246b(@NonNull ITkOfflineCompo iTkOfflineCompo) {
        this.axT = iTkOfflineCompo;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class<C14246b> getComponentsType() {
        return C14246b.class;
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final int priority() {
        return this.axT.priority();
    }

    @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c
    public final ITkOfflineCompo.TKState getState() {
        return this.axT.getState();
    }

    @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c
    /* JADX INFO: renamed from: a */
    public final InterfaceC14529t mo63977a(Context context, String str, int i, int i2, boolean z) {
        IOfflineCompoTachikomaContext context2 = this.axT.getContext(context, str, i, i2, z);
        if (context2 == null) {
            return null;
        }
        return new C14245i(context2);
    }

    @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c
    public final String getJsBaseDir(Context context, String str) {
        return this.axT.getJsBaseDir(context, str);
    }

    public final void onConfigRefresh(Context context, @NonNull JSONObject jSONObject) {
        this.axT.onConfigRefresh(context, jSONObject);
    }

    @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c
    public final StyleTemplate checkStyleTemplateById(Context context, String str, String str2, String str3, int i) {
        return this.axT.checkStyleTemplateById(context, str, str2, str3, i);
    }

    @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c
    public final void loadTkFileByTemplateId(Context context, String str, String str2, String str3, int i, TKDownloadListener tKDownloadListener) {
        this.axT.loadTkFileByTemplateId(context, str, str2, str3, i, tKDownloadListener);
    }

    @Override // com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c
    public final void onDestroy() {
        this.axT.onDestroy();
    }
}
