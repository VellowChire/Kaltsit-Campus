package com.kwad.sdk.service.p1169a;

import android.content.Context;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.helper.InterfaceC15138g;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.service.a.f */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15528f {
    /* JADX INFO: renamed from: Ai */
    InterfaceC15138g mo70108Ai();

    /* JADX INFO: renamed from: FA */
    List<AdTemplate> mo70109FA();

    /* JADX INFO: renamed from: FB */
    String mo70110FB();

    /* JADX INFO: renamed from: FC */
    JSONObject mo70111FC();

    /* JADX INFO: renamed from: FD */
    JSONObject mo70112FD();

    /* JADX INFO: renamed from: FE */
    Map<String, String> mo70113FE();

    /* JADX INFO: renamed from: Fu */
    boolean mo70114Fu();

    /* JADX INFO: renamed from: Fv */
    boolean mo70115Fv();

    /* JADX INFO: renamed from: Fw */
    boolean mo70116Fw();

    /* JADX INFO: renamed from: Fx */
    boolean mo70117Fx();

    /* JADX INFO: renamed from: Fy */
    String mo70118Fy();

    /* JADX INFO: renamed from: Fz */
    InterfaceC14555b mo70119Fz();

    /* JADX INFO: renamed from: a */
    void mo70120a(String str, Map<String, String> map, String str2);

    /* JADX INFO: renamed from: ax */
    String mo70121ax(String str);

    /* JADX INFO: renamed from: bn */
    boolean mo70122bn(AdTemplate adTemplate);

    String getApiVersion();

    int getApiVersionCode();

    String getAppId();

    String getAppName();

    Context getContext();

    String getSDKVersion();

    /* JADX INFO: renamed from: tr */
    boolean mo70123tr();

    /* JADX INFO: renamed from: tt */
    boolean mo70124tt();

    /* JADX INFO: renamed from: tu */
    boolean mo70125tu();
}
