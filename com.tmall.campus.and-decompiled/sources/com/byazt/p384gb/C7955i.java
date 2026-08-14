package com.byazt.p384gb;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.gb.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 988, 73})
public final class C7955i implements Handler.Callback {

    /* JADX INFO: renamed from: vf */
    public volatile Handler f34265vf = new Handler(vf.f34266vf, this);

    /* JADX INFO: renamed from: com.byazt.gb.i$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        long mo35422vf();
    }

    /* JADX INFO: renamed from: com.byazt.gb.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 988, 304})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final Looper f34266vf;

        static {
            HandlerThread handlerThread = new HandlerThread("DownloadWatchDog");
            handlerThread.start();
            f34266vf = handlerThread.getLooper();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Looper m35419vf() {
        return vf.f34266vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m35421vf(a aVar, long j) {
        Handler handler = this.f34265vf;
        if (handler == null) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = aVar;
        handler.sendMessageDelayed(messageObtain, j);
    }

    /* JADX INFO: renamed from: a */
    public void m35420a() {
        Handler handler = this.f34265vf;
        if (handler == null) {
            return;
        }
        this.f34265vf = null;
        handler.removeCallbacksAndMessages(null);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what != 0) {
            return true;
        }
        try {
            a aVar = (a) message.obj;
            long jMo35422vf = aVar.mo35422vf();
            if (jMo35422vf <= 0) {
                return true;
            }
            m35421vf(aVar, jMo35422vf);
            return true;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return true;
        }
    }
}
