package com.kwad.components.core.widget.p1048a;

import android.os.Message;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.sdk.core.p1120j.InterfaceC15065a;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15563ar;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15609cb;
import com.kwad.sdk.utils.HandlerC15610cc;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.core.widget.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14203a implements InterfaceC15065a, HandlerC15610cc.a {
    private Set<InterfaceC15067c> awB;
    private final int awC;
    private final View mRootView;
    private final AtomicBoolean awA = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ca */
    protected final HandlerC15610cc f59527ca = new HandlerC15610cc(this);

    /* JADX INFO: renamed from: ah */
    public abstract boolean mo59205ah();

    public AbstractC14203a(@NonNull View view, int i) {
        this.mRootView = view;
        this.awC = i;
    }

    /* JADX INFO: renamed from: a */
    public void mo59165a(Message message) {
        if (message.what == 666) {
            m65468zZ();
            this.f59527ca.sendEmptyMessageDelayed(TTAdConstant.STYLE_SIZE_RADIO_2_3, 500L);
        }
    }

    /* JADX INFO: renamed from: zZ */
    public final void m65468zZ() {
        if (mo59205ah()) {
            m65461ku();
        } else {
            m65459Ad();
        }
    }

    /* JADX INFO: renamed from: Aa */
    public final void m65462Aa() {
        this.f59527ca.removeMessages(TTAdConstant.STYLE_SIZE_RADIO_2_3);
        this.f59527ca.sendEmptyMessage(TTAdConstant.STYLE_SIZE_RADIO_2_3);
    }

    /* JADX INFO: renamed from: Ab */
    public final void m65463Ab() {
        m65468zZ();
        this.f59527ca.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: Ac */
    public final boolean m65464Ac() {
        return C15609cb.m71318a(this.mRootView, this.awC, false);
    }

    /* JADX INFO: renamed from: ku */
    private void m65461ku() {
        if (this.awA.getAndSet(true)) {
            return;
        }
        m65460br(true);
    }

    /* JADX INFO: renamed from: Ad */
    private void m65459Ad() {
        if (this.awA.getAndSet(false)) {
            m65460br(false);
        }
    }

    /* JADX INFO: renamed from: br */
    private void m65460br(boolean z) {
        Set<InterfaceC15067c> set = this.awB;
        if (set == null) {
            return;
        }
        for (InterfaceC15067c interfaceC15067c : set) {
            if (interfaceC15067c != null) {
                if (z) {
                    interfaceC15067c.mo59300bz();
                } else {
                    interfaceC15067c.mo59299bA();
                }
            }
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15065a
    @MainThread
    /* JADX INFO: renamed from: Ae */
    public final boolean mo65465Ae() {
        return this.awA.get();
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15065a
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo65466a(final InterfaceC15067c interfaceC15067c) {
        C15563ar.checkUiThread();
        if (interfaceC15067c == null) {
            return;
        }
        C15599by.postOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.widget.a.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (AbstractC14203a.this.mo59205ah()) {
                    interfaceC15067c.mo59300bz();
                } else {
                    interfaceC15067c.mo59299bA();
                }
            }
        });
        if (this.awB == null) {
            this.awB = new HashSet();
        }
        this.awB.add(interfaceC15067c);
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15065a
    @MainThread
    /* JADX INFO: renamed from: b */
    public final void mo65467b(InterfaceC15067c interfaceC15067c) {
        Set<InterfaceC15067c> set;
        C15563ar.checkUiThread();
        if (interfaceC15067c == null || (set = this.awB) == null) {
            return;
        }
        set.remove(interfaceC15067c);
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15065a
    @CallSuper
    public void release() {
        m65463Ab();
        Set<InterfaceC15067c> set = this.awB;
        if (set != null) {
            set.clear();
        }
    }
}
