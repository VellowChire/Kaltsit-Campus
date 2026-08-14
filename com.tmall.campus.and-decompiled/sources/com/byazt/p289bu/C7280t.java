package com.byazt.p289bu;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.byazt.p505ln.C8811fo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.bu.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1130, 15})
public class C7280t implements Handler.Callback {

    /* JADX INFO: renamed from: vf */
    public Handler f30580vf;

    /* JADX INFO: renamed from: com.byazt.bu.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1130, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C7280t f30581vf = new C7280t();
    }

    /* JADX INFO: renamed from: vf */
    public static C7280t m30256vf() {
        return vf.f30581vf;
    }

    private C7280t() {
        this.f30580vf = new Handler(C8811fo.m41000vf().getLooper(), this);
    }

    /* JADX INFO: renamed from: vf */
    public void m30257vf(Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = runnable;
        this.f30580vf.sendMessage(messageObtain);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        ((Runnable) message.obj).run();
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public void m30258vf(Runnable runnable, long j) {
        this.f30580vf.postDelayed(runnable, j);
    }
}
