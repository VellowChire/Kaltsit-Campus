package com.byazt.p557nz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p505ln.C8826qa;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 1565})
public class RewardDrawRecyclerView extends RecyclerView {
    @Override // com.byazt.p664sv.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public RewardDrawRecyclerView(Context context) {
        super(context);
    }

    @Override // com.byazt.p664sv.RecyclerView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C8826qa.m41125dt("lfz", motionEvent.toString());
        return false;
    }
}
