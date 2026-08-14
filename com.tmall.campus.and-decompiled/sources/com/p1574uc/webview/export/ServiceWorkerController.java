package com.p1574uc.webview.export;

import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.internal.C23763b;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.IServiceWorkerController;
import java.util.HashMap;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class ServiceWorkerController {
    private static HashMap<Integer, ServiceWorkerController> sInstances;
    private IServiceWorkerController mServiceWorkerController;

    private ServiceWorkerController(IServiceWorkerController iServiceWorkerController) {
        this.mServiceWorkerController = iServiceWorkerController;
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("doesn't implement Cloneable");
    }

    public static ServiceWorkerController getInstance() {
        return getInstance(C23766e.m81795a());
    }

    public static ServiceWorkerController getInstance(WebView webView) {
        return getInstance(webView.getCurrentViewCoreType());
    }

    private static synchronized ServiceWorkerController getInstance(int i) throws RuntimeException {
        ServiceWorkerController serviceWorkerController;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            serviceWorkerController = sInstances.get(Integer.valueOf(i));
            if (serviceWorkerController == null) {
                serviceWorkerController = new ServiceWorkerController(C23763b.m81780b(i));
                sInstances.put(Integer.valueOf(i), serviceWorkerController);
            }
        } catch (Throwable th) {
            throw th;
        }
        return serviceWorkerController;
    }

    public ServiceWorkerWebSettings getServiceWorkerWebSettings() {
        return this.mServiceWorkerController.getServiceWorkerWebSettings();
    }

    public void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient) {
        this.mServiceWorkerController.setServiceWorkerClient(serviceWorkerClient);
    }
}
