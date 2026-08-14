package com.tmall.campus.home.seckill.timer;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamicx.DXMsgConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CustomCountDownTimer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0003\u0010\fR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/timer/CustomCountDownTimer;", "", "", "start", "()V", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "", "millisUntilFinished", "onTick", "(J)V", DAttrConstant.VIEW_EVENT_FINISH, "millisInFuture", "(J)Lcom/tmall/campus/home/seckill/timer/CustomCountDownTimer;", "J", "mMillisInFuture", "mCountdownInterval", "mStopTimeInFuture", "", "isStop", "Z", "isPause", "Landroid/os/Handler;", "mHandler", "Landroid/os/Handler;", "countDownInterval", "<init>", "(JJ)V", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class CustomCountDownTimer {
    public boolean isPause;
    public boolean isStop;
    public long mCountdownInterval;

    @NotNull
    public final Handler mHandler;
    public long mMillisInFuture;
    public long mStopTimeInFuture;
    public long millisInFuture;

    public abstract void onFinish();

    public abstract void onTick(long millisUntilFinished);

    public CustomCountDownTimer(long j, long j2) {
        this.millisInFuture = j;
        if (j2 > 1000) {
            this.millisInFuture = j + ((long) 15);
        }
        this.mMillisInFuture = this.millisInFuture;
        this.mCountdownInterval = j2;
        final Looper mainLooper = Looper.getMainLooper();
        this.mHandler = new Handler(mainLooper) { // from class: com.tmall.campus.home.seckill.timer.CustomCountDownTimer$mHandler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                CustomCountDownTimer customCountDownTimer = this.this$0;
                synchronized (customCountDownTimer) {
                    try {
                        if (!customCountDownTimer.isStop && !customCountDownTimer.isPause) {
                            long jElapsedRealtime = customCountDownTimer.mStopTimeInFuture - SystemClock.elapsedRealtime();
                            if (jElapsedRealtime <= 0) {
                                customCountDownTimer.onFinish();
                                Unit unit = Unit.INSTANCE;
                            } else {
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                customCountDownTimer.onTick(jElapsedRealtime);
                                long jElapsedRealtime3 = (jElapsedRealtime2 + customCountDownTimer.mCountdownInterval) - SystemClock.elapsedRealtime();
                                while (jElapsedRealtime3 < 0) {
                                    jElapsedRealtime3 += customCountDownTimer.mCountdownInterval;
                                }
                                sendMessageDelayed(obtainMessage(1), jElapsedRealtime3);
                            }
                        }
                    } finally {
                    }
                }
            }
        };
    }

    public final synchronized CustomCountDownTimer start(long millisInFuture) {
        this.isStop = false;
        if (millisInFuture <= 0) {
            onFinish();
            return this;
        }
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + millisInFuture;
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public final synchronized void start() {
        start(this.mMillisInFuture);
    }

    public final synchronized void stop() {
        this.isStop = true;
        this.mHandler.removeMessages(1);
    }
}
