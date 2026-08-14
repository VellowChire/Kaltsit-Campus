package com.kwad.components.core.webview.tachikoma;

import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.j */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14178j {
    /* JADX INFO: renamed from: a */
    void mo59197a(C14027a.a aVar);

    /* JADX INFO: renamed from: a */
    void mo59187a(C14038ae.a aVar);

    /* JADX INFO: renamed from: a */
    void mo59188a(C14059az c14059az);

    /* JADX INFO: renamed from: a */
    void mo59189a(TKRenderFailReason tKRenderFailReason);

    /* JADX INFO: renamed from: a */
    void mo59190a(C14119o c14119o);

    /* JADX INFO: renamed from: a */
    void mo59198a(C14120p c14120p);

    /* JADX INFO: renamed from: a */
    void mo59199a(C14144n c14144n);

    /* JADX INFO: renamed from: a */
    void mo59200a(C14151u c14151u);

    /* JADX INFO: renamed from: a */
    void mo59191a(WebCloseStatus webCloseStatus);

    /* JADX INFO: renamed from: a */
    void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b);

    /* JADX INFO: renamed from: a */
    void mo59201a(@Nullable C15252a c15252a);

    @MainThread
    /* JADX INFO: renamed from: aE */
    void mo59193aE();

    /* JADX INFO: renamed from: aF */
    void mo59202aF();

    /* JADX INFO: renamed from: aG */
    void mo59203aG();

    /* JADX INFO: renamed from: g */
    void mo59204g(AdTemplate adTemplate);

    String getRegisterViewKey();

    FrameLayout getTKContainer();

    String getTKReaderScene();

    String getTkTemplateId();

    InterfaceC15648g getTouchCoordsView();
}
