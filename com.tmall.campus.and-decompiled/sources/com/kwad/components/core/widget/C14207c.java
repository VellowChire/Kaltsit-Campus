package com.kwad.components.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.HandlerC15610cc;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.widget.c */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class C14207c extends View implements HandlerC15610cc.a {
    private a avE;
    private boolean avF;
    private final int avG;
    private boolean avk;
    private boolean avl;

    /* JADX INFO: renamed from: bZ */
    private View f59531bZ;

    /* JADX INFO: renamed from: ca */
    private final HandlerC15610cc f59532ca;

    /* JADX INFO: renamed from: cb */
    private final AtomicBoolean f59533cb;

    /* JADX INFO: renamed from: com.kwad.components.core.widget.c$a */
    public interface a {
        /* JADX INFO: renamed from: fz */
        void mo60777fz();
    }

    public C14207c(Context context, View view) {
        super(context);
        this.f59532ca = new HandlerC15610cc(this);
        this.f59533cb = new AtomicBoolean(true);
        this.avG = (int) (C14969e.m68178Kd() * 100.0f);
        this.f59531bZ = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    public final void setViewCallback(a aVar) {
        this.avE = aVar;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C14994c.m68247d("EmptyView", "onAttachedToWindow:" + this);
        m65480zL();
        this.avk = false;
        m65481zP();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C14994c.m68247d("EmptyView", "onDetachedFromWindow" + this);
        m65479zK();
        this.avk = true;
        m65482zQ();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C14994c.m68247d("EmptyView", "onFinishTemporaryDetach:" + this.f59531bZ.getParent());
        m65481zP();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C14994c.m68247d("EmptyView", "onStartTemporaryDetach:" + this.f59531bZ.getParent());
        m65482zQ();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C14994c.m68247d("EmptyView", "onWindowFocusChanged hasWindowFocus:" + z);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        C14994c.m68247d("EmptyView", "onWindowVisibilityChanged visibility:" + i);
    }

    /* JADX INFO: renamed from: zP */
    private void m65481zP() {
        this.f59533cb.getAndSet(false);
    }

    /* JADX INFO: renamed from: zQ */
    private void m65482zQ() {
        this.f59533cb.getAndSet(true);
    }

    /* JADX INFO: renamed from: zK */
    private void m65479zK() {
        if (this.avl) {
            this.f59532ca.removeCallbacksAndMessages(null);
            this.avl = false;
        }
    }

    /* JADX INFO: renamed from: zL */
    private void m65480zL() {
        if (!this.avF || this.avl) {
            return;
        }
        this.avl = true;
        this.f59532ca.sendEmptyMessage(1);
    }

    public final void setNeedCheckingShow(boolean z) {
        this.avF = z;
        if (!z && this.avl) {
            m65479zK();
        } else {
            if (!z || this.avl) {
                return;
            }
            m65480zL();
        }
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        a aVar;
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            if (!C15609cb.m71318a(this.f59531bZ, this.avG, false)) {
                if (this.avk) {
                    return;
                }
                setNeedCheckingShow(true);
                return;
            } else {
                if (message.arg1 == 1000 && (aVar = this.avE) != null) {
                    aVar.mo60777fz();
                }
                this.f59532ca.sendEmptyMessageDelayed(2, 500L);
                return;
            }
        }
        C14994c.m68247d("EmptyView", "handleMsg MSG_CHECKING");
        if (this.avl) {
            if (C15609cb.m71318a(this.f59531bZ, this.avG, false)) {
                m65479zK();
                Message messageObtainMessage = this.f59532ca.obtainMessage();
                messageObtainMessage.what = 2;
                messageObtainMessage.arg1 = 1000;
                this.f59532ca.sendMessageDelayed(messageObtainMessage, 1000L);
                return;
            }
            this.f59532ca.sendEmptyMessageDelayed(1, 500L);
        }
    }
}
