package com.kwad.components.core.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.core.widget.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14210f extends FrameLayout {
    private boolean awy;

    /* JADX INFO: renamed from: lM */
    protected boolean f59534lM;

    /* JADX INFO: renamed from: lt */
    protected InterfaceC14211g f59535lt;

    @NonNull
    protected Context mContext;

    public C14210f(@NonNull Context context) {
        super(context);
        this.mContext = context;
        this.f59534lM = C15564as.m71004VM();
    }

    public final void setOrientationChangeListener(InterfaceC14211g interfaceC14211g) {
        this.f59535lt = interfaceC14211g;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.awy = i == 0;
        m65484zY();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m65484zY();
    }

    /* JADX INFO: renamed from: zY */
    private void m65484zY() {
        boolean zM71004VM = C15564as.m71004VM();
        if (!this.awy || zM71004VM == this.f59534lM) {
            return;
        }
        this.f59534lM = zM71004VM;
        InterfaceC14211g interfaceC14211g = this.f59535lt;
        if (interfaceC14211g != null) {
            interfaceC14211g.mo60232k(!zM71004VM);
        }
    }
}
