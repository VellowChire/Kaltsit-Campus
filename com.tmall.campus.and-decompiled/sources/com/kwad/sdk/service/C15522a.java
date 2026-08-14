package com.kwad.sdk.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.AbstractC14386a;
import com.kwad.sdk.C14444c;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.api.proxy.app.DownloadService;
import com.kwad.sdk.p1159l.AbstractC15384a;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.sdk.service.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15522a extends AbstractC15384a {
    private C14444c bnQ;
    private Service bnS;
    private final Map<String, Integer> bnR = new ConcurrentHashMap();
    private final a bnT = new a(this);

    /* JADX INFO: renamed from: h */
    private void m70657h(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            int intExtra = intent.getIntExtra("download_service_type_tag", 0);
            String stringExtra = intent.getStringExtra("download_service_id_tag");
            DownloadTask.DownloadRequest downloadRequest = (DownloadTask.DownloadRequest) intent.getSerializableExtra("download_service_args_tag");
            Integer num = TextUtils.isEmpty(stringExtra) ? null : this.bnR.get(stringExtra);
            int iIntValue = num != null ? num.intValue() : 0;
            if (intExtra == 1) {
                this.bnR.put(stringExtra, Integer.valueOf(this.bnQ.m66623a(downloadRequest, (AbstractC14386a) null)));
                return;
            }
            if (intExtra == 2) {
                this.bnQ.pause(iIntValue);
                return;
            }
            if (intExtra == 3) {
                this.bnQ.resume(iIntValue);
                return;
            }
            if (intExtra != 4) {
                return;
            }
            if (iIntValue != 0) {
                this.bnQ.cancel(iIntValue);
                return;
            }
            String stringExtra2 = intent.getStringExtra("download_service_path");
            if (stringExtra2 != null) {
                C14444c.m66617cL(stringExtra2);
            }
        } catch (Exception unused) {
        }
    }

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(DownloadService.class, C15522a.class);
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onCreate(Service service) {
        if (service == null) {
            return;
        }
        this.bnS = service;
        this.bnQ = C14444c.m66614Ey();
        this.bnT.sendEmptyMessageDelayed(1, 30000L);
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public int onStartCommand(Service service, Intent intent, int i, int i2) {
        m70657h(intent);
        return super.onStartCommand(service, intent, i, i2);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.service.a$a */
    public static class a extends Handler {
        final WeakReference<C15522a> bnU;

        public a(C15522a c15522a) {
            this.bnU = new WeakReference<>(c15522a);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C15522a c15522a = this.bnU.get();
            if (c15522a != null && message.what == 1) {
                if (c15522a.bnQ != null && c15522a.bnQ.m66621EE()) {
                    c15522a.bnS.stopSelf();
                } else {
                    sendEmptyMessageDelayed(1, 30000L);
                }
            }
        }
    }
}
