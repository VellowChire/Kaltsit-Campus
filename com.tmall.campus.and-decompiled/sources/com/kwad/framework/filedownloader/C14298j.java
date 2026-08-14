package com.kwad.framework.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.kwad.framework.filedownloader.p1068f.C14290b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C14298j {
    static int azO = 10;
    static int azP = 5;
    private final Executor azK;
    private final LinkedBlockingQueue<InterfaceC14328t> azL;
    private final Object azM;
    private final ArrayList<InterfaceC14328t> azN;
    private final Handler handler;

    public /* synthetic */ C14298j(byte b2) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.j$a */
    public static final class a {
        private static final C14298j azS = new C14298j(0);
    }

    /* JADX INFO: renamed from: Bp */
    public static C14298j m65933Bp() {
        return a.azS;
    }

    private C14298j() {
        this.azK = C14290b.m65866w(5, "BlockCompleted");
        this.azM = new Object();
        this.azN = new ArrayList<>();
        this.handler = new Handler(Looper.getMainLooper(), new b((byte) 0));
        this.azL = new LinkedBlockingQueue<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m65939a(InterfaceC14328t interfaceC14328t) {
        m65936a(interfaceC14328t, false);
    }

    /* JADX INFO: renamed from: a */
    private void m65936a(final InterfaceC14328t interfaceC14328t, boolean z) {
        if (interfaceC14328t.mo65948Bu()) {
            interfaceC14328t.mo65947Bt();
            return;
        }
        if (interfaceC14328t.mo65949Bv()) {
            this.azK.execute(new Runnable() { // from class: com.kwad.framework.filedownloader.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC14328t.mo65947Bt();
                }
            });
            return;
        }
        if (!m65934Bq() && !this.azL.isEmpty()) {
            synchronized (this.azM) {
                try {
                    if (!this.azL.isEmpty()) {
                        Iterator<InterfaceC14328t> it = this.azL.iterator();
                        while (it.hasNext()) {
                            m65937b(it.next());
                        }
                    }
                    this.azL.clear();
                } finally {
                }
            }
        }
        if (!m65934Bq()) {
            m65937b(interfaceC14328t);
        } else {
            m65938c(interfaceC14328t);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65937b(InterfaceC14328t interfaceC14328t) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(1, interfaceC14328t));
    }

    /* JADX INFO: renamed from: c */
    private void m65938c(InterfaceC14328t interfaceC14328t) {
        synchronized (this.azM) {
            this.azL.offer(interfaceC14328t);
        }
        push();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void push() {
        synchronized (this.azM) {
            try {
                if (this.azN.isEmpty()) {
                    if (this.azL.isEmpty()) {
                        return;
                    }
                    int i = 0;
                    if (!m65934Bq()) {
                        this.azL.drainTo(this.azN);
                    } else {
                        int i2 = azO;
                        int iMin = Math.min(this.azL.size(), azP);
                        while (i < iMin) {
                            this.azN.add(this.azL.remove());
                            i++;
                        }
                        i = i2;
                    }
                    Handler handler = this.handler;
                    handler.sendMessageDelayed(handler.obtainMessage(2, this.azN), i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.j$b */
    public static class b implements Handler.Callback {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                ((InterfaceC14328t) message.obj).mo65947Bt();
            } else if (i == 2) {
                m65941a((ArrayList) message.obj);
                C14298j.m65933Bp().push();
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        private static void m65941a(ArrayList<InterfaceC14328t> arrayList) {
            for (InterfaceC14328t interfaceC14328t : arrayList) {
                if (interfaceC14328t != null) {
                    interfaceC14328t.mo65947Bt();
                }
            }
            arrayList.clear();
        }
    }

    /* JADX INFO: renamed from: Bq */
    private static boolean m65934Bq() {
        return azO > 0;
    }
}
