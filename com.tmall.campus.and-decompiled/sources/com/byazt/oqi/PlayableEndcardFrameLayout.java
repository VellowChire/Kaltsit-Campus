package com.byazt.oqi;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 445, 479})
public class PlayableEndcardFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public int f41479a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9351vf f41480vf;

    /* JADX INFO: renamed from: com.byazt.oqi.PlayableEndcardFrameLayout$vf */
    public interface InterfaceC9351vf {
        /* JADX INFO: renamed from: vf */
        void mo40242vf();
    }

    public PlayableEndcardFrameLayout(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m44212vf(InterfaceC9351vf interfaceC9351vf) {
        this.f41480vf = interfaceC9351vf;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2 && Math.abs(this.f41479a - y) > 100) {
                m44211vf();
                this.f41479a = y;
            }
        } else {
            this.f41479a = y;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private void m44211vf() {
        InterfaceC9351vf interfaceC9351vf = this.f41480vf;
        if (interfaceC9351vf != null) {
            interfaceC9351vf.mo40242vf();
        }
    }
}
