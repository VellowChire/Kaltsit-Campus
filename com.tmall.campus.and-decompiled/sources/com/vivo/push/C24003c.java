package com.vivo.push;

import android.os.Handler;
import android.os.Message;
import com.vivo.push.util.C24077o;

/* JADX INFO: renamed from: com.vivo.push.c */
/* JADX INFO: compiled from: IPCManager.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24003c implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ ServiceConnectionC23976b f75669a;

    public C24003c(ServiceConnectionC23976b serviceConnectionC23976b) {
        this.f75669a = serviceConnectionC23976b;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message == null) {
            C24077o.m83632a("AidlManager", "handleMessage error : msg is null");
            return false;
        }
        int i = message.what;
        if (i == 1) {
            C24077o.m83632a("AidlManager", "In connect, bind core service time out");
            if (this.f75669a.f75618f.get() == 2) {
                this.f75669a.m83387a(1);
            }
        } else if (i == 2) {
            if (this.f75669a.f75618f.get() == 4) {
                this.f75669a.m83394f();
            }
            this.f75669a.m83387a(1);
        } else {
            C24077o.m83639b("AidlManager", "unknow msg what [" + message.what + "]");
        }
        return true;
    }
}
