package com.meishu.sdk.platform.p1179ms.paster;

import android.view.MotionEvent;
import android.view.View;
import com.meishu.sdk.platform.p1179ms.paster.C16483d;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.paster.b */
/* JADX INFO: compiled from: MeishuPasterAdWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class ViewOnTouchListenerC16481b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16483d.a f61204a;

    public ViewOnTouchListenerC16481b(C16483d.a aVar) {
        this.f61204a = aVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            C16483d.this.f61216k = System.currentTimeMillis();
            C16483d.this.f61212g = (int) motionEvent.getX();
            C16483d.this.f61213h = (int) motionEvent.getY();
            return false;
        }
        if (motionEvent.getAction() != 1) {
            return false;
        }
        C16483d c16483d = C16483d.this;
        System.currentTimeMillis();
        c16483d.getClass();
        C16483d.this.f61214i = (int) motionEvent.getX();
        C16483d.this.f61215j = (int) motionEvent.getY();
        return false;
    }
}
