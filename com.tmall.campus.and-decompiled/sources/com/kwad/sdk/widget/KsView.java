package com.kwad.sdk.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class KsView extends FrameLayout {
    public KsView(Context context) {
        super(context);
        m71497A(context);
    }

    public KsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m71497A(context);
    }

    public KsView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m71497A(context);
    }

    @RequiresApi(api = 21)
    public KsView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m71497A(context);
    }

    /* JADX INFO: renamed from: A */
    private void m71497A(Context context) {
        if (m71498XK()) {
            C15668m.inflate(context, C14385R.layout.ksad_custom_custom_view, this);
        } else {
            C15668m.inflate(context, C14385R.layout.ksad_only_view, this);
        }
    }

    /* JADX INFO: renamed from: XK */
    private static boolean m71498XK() {
        InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
        boolean zEnableInflaterOptimize = interfaceC15530h != null ? interfaceC15530h.enableInflaterOptimize() : false;
        C14994c.m68247d("KsView", "enableFullName: " + zEnableInflaterOptimize);
        return zEnableInflaterOptimize;
    }
}
