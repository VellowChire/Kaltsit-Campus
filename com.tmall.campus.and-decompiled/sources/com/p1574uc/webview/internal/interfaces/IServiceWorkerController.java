package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.ServiceWorkerClient;
import com.p1574uc.webview.export.ServiceWorkerWebSettings;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface IServiceWorkerController {
    ServiceWorkerWebSettings getServiceWorkerWebSettings();

    void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient);
}
