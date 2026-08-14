package com.byazt.p352eo;

import android.os.Bundle;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.InterfaceC9403lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p746wm.C10473a;
import com.byazt.p747wn.AbstractC10479vf;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.eo.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 732, 71})
public class BinderC7661dt extends InterfaceC9403lg.vf {

    /* JADX INFO: renamed from: vf */
    public final C10473a f32649vf;

    public BinderC7661dt(C10473a c10473a) {
        this.f32649vf = c10473a;
    }

    @Override // com.byazt.p575oy.InterfaceC9403lg
    /* JADX INFO: renamed from: vf */
    public Bundle mo33252vf(int i) {
        C10473a c10473a = this.f32649vf;
        final Bundle bundle = new Bundle();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (c10473a != null) {
            c10473a.m51077vf(i, new AbstractC10479vf() { // from class: com.byazt.eo.dt.1
                @Override // com.byazt.p747wn.AbstractC10479vf
                public void onConditionReturn(Bundle bundle2) {
                    bundle.putAll(bundle2);
                    countDownLatch.countDown();
                }
            });
        }
        try {
            countDownLatch.await(10L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            C8826qa.m41139vf(e);
        }
        return bundle;
    }
}
