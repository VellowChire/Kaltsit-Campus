package android.taobao.windvane.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;

/* JADX INFO: loaded from: classes.dex */
public class HandlerProvider {
    public HandlerThread mHandlerThread;
    public boolean mStarted;

    public static class Holder {
        public static final HandlerProvider INSTANCE = new HandlerProvider();
    }

    public static HandlerProvider getInstance() {
        return Holder.INSTANCE;
    }

    public HandlerProvider() {
        this.mStarted = false;
        try {
            HandlerThread handlerThread = new HandlerThread("wvRequestPrefetch");
            this.mHandlerThread = handlerThread;
            handlerThread.start();
            this.mStarted = true;
        } catch (Exception unused) {
        }
    }

    @Nullable
    public Handler getHandler() {
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread == null || !this.mStarted) {
            return null;
        }
        Looper looper = handlerThread.getLooper();
        if (looper != null) {
            return new Handler(looper);
        }
        RVLLog.log(RVLLevel.Error, "Themis/Performance/RequestPrefetch", "looper is null");
        return null;
    }
}
