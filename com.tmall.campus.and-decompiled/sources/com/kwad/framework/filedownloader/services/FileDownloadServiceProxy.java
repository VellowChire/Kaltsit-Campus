package com.kwad.framework.filedownloader.services;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.webkit.WebView;
import androidx.annotation.Keep;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14293e;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.FileDownloadService;
import com.kwad.sdk.p1159l.AbstractC15384a;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.utils.C15575ba;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(FileDownloadService.class)
@Keep
@SuppressLint({"Registered"})
public class FileDownloadServiceProxy extends AbstractC15384a {
    private static final String TAG = "filedownloader";
    public Service context;
    private InterfaceC14327i handler;

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public IBinder onBind(Service service, Intent intent) {
        return this.handler.mo66046Do();
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onCreate(Service service) {
        if (service == null) {
            return;
        }
        this.context = service;
        C14291c.m65871aY(service.getApplicationContext());
        try {
            C14294f.m65918de(C14293e.m65884Dz().aDs);
            C14294f.m65901ai(C14293e.m65884Dz().aDt);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        C14325g c14325g = new C14325g();
        if (C14293e.m65884Dz().aDv) {
            this.handler = new BinderC14323e(new WeakReference(this), c14325g);
        } else {
            this.handler = new BinderC14322d(new WeakReference(this), c14325g);
        }
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onDestroy(Service service) {
        this.handler.onDestroy();
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public int onStartCommand(Service service, Intent intent, int i, int i2) {
        this.handler.mo66045Dn();
        return 2;
    }

    @KsAdSdkDynamicImpl(FileDownloadService.SharedMainProcessService.class)
    @Keep
    public static class SharedMainProcessServiceProxy extends FileDownloadServiceProxy {
        @Override // com.kwad.framework.filedownloader.services.FileDownloadServiceProxy, com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
        public void onCreate(Service service) {
            super.onCreate(service);
        }
    }

    @KsAdSdkDynamicImpl(FileDownloadService.SeparateProcessService.class)
    @Keep
    public static class SeparateProcessServiceProxy extends FileDownloadServiceProxy {
        @Override // com.kwad.framework.filedownloader.services.FileDownloadServiceProxy, com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
        public void onCreate(Service service) {
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    WebView.setDataDirectorySuffix(C15575ba.getProcessName(service.getApplicationContext()));
                } catch (Exception unused) {
                }
            }
            super.onCreate(service);
        }
    }

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(FileDownloadService.SeparateProcessService.class, SeparateProcessServiceProxy.class);
        C15534c.putComponentProxy(FileDownloadService.SharedMainProcessService.class, SharedMainProcessServiceProxy.class);
    }
}
