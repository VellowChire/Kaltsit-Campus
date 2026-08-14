package com.kwad.sdk.core.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.kwad.sdk.core.videocache.p1129a.C15180b;
import com.kwad.sdk.utils.C15571az;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.OkHttpClient;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.g */
/* JADX INFO: loaded from: classes5.dex */
final class C15198g {
    private final C15189c bad;
    private final AtomicInteger bah = new AtomicInteger(0);
    private volatile C15196e bai;
    private final List<InterfaceC15186b> baj;
    private final InterfaceC15186b bak;
    private final String url;

    public C15198g(String str, C15189c c15189c) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.baj = copyOnWriteArrayList;
        this.url = C15571az.m71064hY(str);
        this.bad = (C15189c) C15571az.checkNotNull(c15189c);
        this.bak = new a(str, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m69397a(C15191d c15191d, Socket socket) {
        m69392Pa();
        try {
            this.bah.incrementAndGet();
            this.bai.m69365a(c15191d, socket);
        } finally {
            m69393Pb();
        }
    }

    /* JADX INFO: renamed from: Pa */
    private synchronized void m69392Pa() {
        try {
            if (this.bad.aZP == 1 && isOkHttpSupported()) {
                this.bai = this.bai == null ? m69395Pd() : this.bai;
            } else {
                this.bai = this.bai == null ? m69394Pc() : this.bai;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static boolean isOkHttpSupported() {
        try {
            int i = OkHttpClient.$r8$clinit;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: Pb */
    private synchronized void m69393Pb() {
        if (this.bah.decrementAndGet() <= 0) {
            this.bai.shutdown();
            this.bai = null;
        }
    }

    public final void shutdown() {
        this.baj.clear();
        C15196e c15196e = this.bai;
        if (c15196e != null) {
            c15196e.m69364a((InterfaceC15186b) null);
            c15196e.shutdown();
        }
        this.bai = null;
        this.bah.set(0);
    }

    /* JADX INFO: renamed from: OX */
    public final int m69396OX() {
        return this.bah.get();
    }

    /* JADX INFO: renamed from: Pc */
    private C15196e m69394Pc() {
        String str = this.url;
        C15189c c15189c = this.bad;
        C15196e c15196e = new C15196e(new C15199h(str, c15189c.aZN, c15189c.aZO), new C15180b(this.bad.m69348fu(this.url), this.bad.aZM));
        c15196e.m69364a(this.bak);
        return c15196e;
    }

    /* JADX INFO: renamed from: Pd */
    private C15196e m69395Pd() {
        String str = this.url;
        C15189c c15189c = this.bad;
        C15196e c15196e = new C15196e(new C15201j(str, c15189c.aZN, c15189c.aZO), new C15180b(this.bad.m69348fu(this.url), this.bad.aZM));
        c15196e.m69364a(this.bak);
        return c15196e;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.videocache.g$a */
    public static final class a extends Handler implements InterfaceC15186b {
        private final List<InterfaceC15186b> baj;
        private final String url;

        public a(String str, List<InterfaceC15186b> list) {
            super(Looper.getMainLooper());
            this.url = str;
            this.baj = list;
        }

        @Override // com.kwad.sdk.core.videocache.InterfaceC15186b
        /* JADX INFO: renamed from: a */
        public final void mo69346a(File file, int i) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Iterator<InterfaceC15186b> it = this.baj.iterator();
            while (it.hasNext()) {
                it.next().mo69346a((File) message.obj, message.arg1);
            }
        }
    }
}
