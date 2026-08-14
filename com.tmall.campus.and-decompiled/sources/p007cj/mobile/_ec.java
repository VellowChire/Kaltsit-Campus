package p007cj.mobile;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class _ec {

    /* JADX INFO: renamed from: _a */
    public final AtomicInteger f828_a = new AtomicInteger(0);

    /* JADX INFO: renamed from: _b */
    public final String f829_b;

    /* JADX INFO: renamed from: _c */
    public volatile _ea f830_c;

    /* JADX INFO: renamed from: _d */
    public final HandlerC1514_a f831_d;

    /* JADX INFO: renamed from: _e */
    public final _bm f832_e;

    /* JADX INFO: renamed from: cj.mobile._ec$_a */
    public static final class HandlerC1514_a extends Handler implements _b1 {

        /* JADX INFO: renamed from: _a */
        public final List<_b1> f833_a;

        public HandlerC1514_a(String str, CopyOnWriteArrayList copyOnWriteArrayList) {
            super(Looper.getMainLooper());
            this.f833_a = copyOnWriteArrayList;
        }

        @Override // p007cj.mobile._b1
        /* JADX INFO: renamed from: _a */
        public final void mo443_a(File file, int i) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Iterator<_b1> it = this.f833_a.iterator();
            while (it.hasNext()) {
                it.next().mo443_a((File) message.obj, message.arg1);
            }
        }
    }

    public _ec(String str, _bm _bmVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f829_b = (String) _hx.m760_a(str);
        this.f832_e = (_bm) _hx.m760_a(_bmVar);
        this.f831_d = new HandlerC1514_a(str, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: _a */
    public final void m605_a(_dx _dxVar, Socket socket) {
        _ea _eaVar;
        synchronized (this) {
            try {
                if (this.f830_c == null) {
                    String str = this.f829_b;
                    _bm _bmVar = this.f832_e;
                    _ed _edVar = new _ed(str, _bmVar.f393_d, _bmVar.f394_e);
                    _bm _bmVar2 = this.f832_e;
                    String str2 = this.f829_b;
                    _bmVar2.f391_b.getClass();
                    _eaVar = new _ea(_edVar, new _dr(new File(_bmVar2.f390_a, _fw.m692_a(str2)), this.f832_e.f392_c));
                    _eaVar.f817_k = this.f831_d;
                } else {
                    _eaVar = this.f830_c;
                }
                this.f830_c = _eaVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.f828_a.incrementAndGet();
            this.f830_c.m601_a(_dxVar, socket);
            synchronized (this) {
                if (this.f828_a.decrementAndGet() <= 0) {
                    _ea _eaVar2 = this.f830_c;
                    synchronized (_eaVar2.f1332_d) {
                        try {
                            Objects.toString(_eaVar2.f1329_a);
                            _eaVar2.f1335_g = true;
                            if (_eaVar2.f1334_f != null) {
                                _eaVar2.f1334_f.interrupt();
                            }
                            _eaVar2.f1330_b.close();
                        } catch (_i0 e) {
                            boolean z = e instanceof _fh;
                        } finally {
                        }
                    }
                    this.f830_c = null;
                }
            }
        } catch (Throwable th2) {
            synchronized (this) {
                if (this.f828_a.decrementAndGet() <= 0) {
                    _ea _eaVar3 = this.f830_c;
                    synchronized (_eaVar3.f1332_d) {
                        try {
                            Objects.toString(_eaVar3.f1329_a);
                            _eaVar3.f1335_g = true;
                            if (_eaVar3.f1334_f != null) {
                                _eaVar3.f1334_f.interrupt();
                            }
                            _eaVar3.f1330_b.close();
                        } catch (_i0 e2) {
                            boolean z2 = e2 instanceof _fh;
                        } finally {
                        }
                        this.f830_c = null;
                    }
                }
                throw th2;
            }
        }
    }
}
