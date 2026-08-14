package com.ubixnow.ooooo;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: SpCompatCallback.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0OO00OO implements Handler.Callback {
    private static final int OooO00o = 115;
    private static final int OooO0O0 = 116;
    private static final int OooO0OO = 137;
    private static final int OooO0Oo = 103;
    private static final int OooO0o = 101;
    private static final int OooO0o0 = 104;
    private static final int OooO0oO = 102;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 115) {
            o0OO00o0.OooO00o("SERVICE_ARGS");
            return false;
        }
        if (i == 116) {
            o0OO00o0.OooO00o("STOP_SERVICE");
            return false;
        }
        if (i == 137) {
            o0OO00o0.OooO00o("SLEEPING");
            return false;
        }
        switch (i) {
            case 101:
                o0OO00o0.OooO00o("PAUSE_ACTIVITY");
                break;
            case 102:
                o0OO00o0.OooO00o("PAUSE_ACTIVITY_FINISHING");
                break;
            case 103:
                o0OO00o0.OooO00o("STOP_ACTIVITY_SHOW");
                break;
            case 104:
                o0OO00o0.OooO00o("STOP_ACTIVITY_HIDE");
                break;
        }
        return false;
    }
}
