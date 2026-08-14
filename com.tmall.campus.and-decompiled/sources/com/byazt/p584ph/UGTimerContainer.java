package com.byazt.p584ph;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.p277be.C7169vf;
import com.byazt.p422hu.C8164mj;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 610, 1535})
public class UGTimerContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C8164mj f42220a;

    /* JADX INFO: renamed from: vf */
    public C7169vf f42221vf;

    public UGTimerContainer(@NonNull Context context, C8164mj c8164mj) {
        super(context);
        this.f42220a = c8164mj;
    }

    public void setTimerHolder(C7169vf c7169vf) {
        this.f42221vf = c7169vf;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        C7169vf c7169vf = this.f42221vf;
        if (c7169vf != null) {
            if (i == 0) {
                c7169vf.m29357vf();
            } else {
                c7169vf.m29356a();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        C8164mj c8164mj = this.f42220a;
        if (c8164mj != null) {
            c8164mj.m36981vf(this, motionEvent, zDispatchTouchEvent);
        }
        return zDispatchTouchEvent;
    }
}
