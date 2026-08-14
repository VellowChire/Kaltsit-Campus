package p007cj.mobile;

import android.os.Handler;
import android.os.Message;
import android.widget.TextView;
import p007cj.mobile._bu;

/* JADX INFO: loaded from: classes.dex */
public final class _bt extends Handler {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ long f410_a = 1000;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _bu.InterfaceC1473_a f411_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _bu f412_c;

    public _bt(_bu _buVar, _nq _nqVar) {
        this.f412_c = _buVar;
        this.f411_b = _nqVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what == 1) {
            _bu _buVar = this.f412_c;
            long j = _buVar.f414_b;
            if (j <= 0) {
                _buVar.f415_c = false;
                _bu.InterfaceC1473_a interfaceC1473_a = this.f411_b;
                if (interfaceC1473_a != null) {
                    ((_nq) interfaceC1473_a).m1008_a();
                    return;
                }
                return;
            }
            long j2 = j - this.f410_a;
            _buVar.f414_b = j2;
            _bu.InterfaceC1473_a interfaceC1473_a2 = this.f411_b;
            if (interfaceC1473_a2 != null) {
                _np _npVar = ((_nq) interfaceC1473_a2).f2157_a;
                _npVar.f2129_b = j2;
                TextView textView = _npVar.f2132_e;
                if (textView != null) {
                    textView.setText(String.valueOf((j2 / 1000) + 1));
                }
            }
            sendEmptyMessageDelayed(1, this.f410_a);
        }
    }
}
