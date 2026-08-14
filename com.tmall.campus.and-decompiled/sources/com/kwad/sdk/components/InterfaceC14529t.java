package com.kwad.sdk.components;

import android.view.View;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15246g;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.components.t */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14529t {
    /* JADX INFO: renamed from: a */
    InterfaceC14524o mo65535a(String str, Object... objArr);

    /* JADX INFO: renamed from: a */
    void mo65536a(InterfaceC14520k interfaceC14520k);

    /* JADX INFO: renamed from: a */
    void mo65537a(InterfaceC14527r interfaceC14527r);

    /* JADX INFO: renamed from: a */
    void mo65538a(String str, String str2, InterfaceC14528s interfaceC14528s);

    /* JADX INFO: renamed from: b */
    void mo65539b(InterfaceC15246g interfaceC15246g);

    /* JADX INFO: renamed from: c */
    void mo65540c(InterfaceC15240a interfaceC15240a);

    Object execute(String str);

    int getUniqId();

    View getView();

    void onDestroy();

    void setCustomEnv(Map<String, Object> map);
}
