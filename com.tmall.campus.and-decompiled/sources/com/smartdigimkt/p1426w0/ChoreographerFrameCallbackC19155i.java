package com.smartdigimkt.p1426w0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: renamed from: com.smartdigimkt.w0.i */
/* JADX INFO: loaded from: classes6.dex */
public final class ChoreographerFrameCallbackC19155i implements Choreographer.FrameCallback, Handler.Callback {

    /* JADX INFO: renamed from: e */
    public static final ChoreographerFrameCallbackC19155i f70560e = new ChoreographerFrameCallbackC19155i();

    /* JADX INFO: renamed from: a */
    public volatile long f70561a = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    public final Handler f70562b;

    /* JADX INFO: renamed from: c */
    public Choreographer f70563c;

    /* JADX INFO: renamed from: d */
    public int f70564d;

    public ChoreographerFrameCallbackC19155i() {
        HandlerThread handlerThread = new HandlerThread("ChoreographerOwner:Handler");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f70562b = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.f70563c != null) {
            this.f70561a = j;
            this.f70563c.postFrameCallbackDelayed(this, 500L);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            try {
                this.f70563c = Choreographer.getInstance();
            } catch (Throwable unused) {
            }
            return true;
        }
        if (i == 1) {
            Choreographer choreographer = this.f70563c;
            if (choreographer != null) {
                int i2 = this.f70564d + 1;
                this.f70564d = i2;
                if (i2 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        Choreographer choreographer2 = this.f70563c;
        if (choreographer2 != null) {
            int i3 = this.f70564d - 1;
            this.f70564d = i3;
            if (i3 == 0) {
                choreographer2.removeFrameCallback(this);
                this.f70561a = -9223372036854775807L;
            }
        }
        return true;
    }
}
