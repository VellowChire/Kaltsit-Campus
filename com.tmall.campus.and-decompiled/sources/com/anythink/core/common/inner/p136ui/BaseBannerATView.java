package com.anythink.core.common.inner.p136ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.inner.p127e.InterfaceC4701a;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseBannerATView extends BaseATView {
    public final String TAG;

    /* JADX INFO: renamed from: a */
    protected InterfaceC4701a f14092a;

    /* JADX INFO: renamed from: b */
    protected CloseImageView f14093b;

    /* JADX INFO: renamed from: c */
    protected C4787a f14094c;

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11047a(C4705e c4705e) {
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11048a(boolean z) {
    }

    public BaseBannerATView(Context context) {
        super(context);
        this.TAG = getClass().getSimpleName();
    }

    public BaseBannerATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, InterfaceC4701a interfaceC4701a) {
        super(context, c4682x, abstractC4681w);
        this.TAG = getClass().getSimpleName();
        this.f14092a = interfaceC4701a;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: b */
    public final void m11051b() {
        CloseImageView closeImageView = this.f14093b;
        if (closeImageView != null) {
            closeImageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.anythink.core.common.inner.ui.BaseBannerATView.1
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    InterfaceC4701a interfaceC4701a;
                    if (motionEvent.getAction() != 0 || (interfaceC4701a = BaseBannerATView.this.f14092a) == null) {
                        return true;
                    }
                    interfaceC4701a.mo10887b();
                    return true;
                }
            });
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: e */
    public final void mo11050e() {
        if (this.f14092a != null) {
            new C4705e();
        }
    }
}
