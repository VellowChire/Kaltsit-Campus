package com.kwad.sdk.core.download.p1112b;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import com.kwad.sdk.api.core.IProgressRemoteView;
import com.kwad.sdk.api.core.RemoteViewBuilder;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;

/* JADX INFO: renamed from: com.kwad.sdk.core.download.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15010c {
    private IProgressRemoteView aSz;

    @Nullable
    /* JADX INFO: renamed from: a */
    public static C15010c m68437a(Context context, int i, boolean z) {
        C15010c c15010c;
        if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersionCode() >= 3031000) {
            try {
                c15010c = new C15010c(RemoteViewBuilder.createProgressView(context, i, z));
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
                c15010c = null;
            }
        } else {
            try {
                c15010c = new C15010c(RemoteViewBuilder.createProgressView(context));
            } catch (Throwable th2) {
                C14994c.printStackTraceOnly(th2);
                c15010c = null;
            }
        }
        if (c15010c != null) {
            return c15010c;
        }
        try {
            return new C15010c(RemoteViewBuilder.createProgressView(context));
        } catch (Throwable th3) {
            C14994c.printStackTraceOnly(th3);
            return c15010c;
        }
    }

    private C15010c(IProgressRemoteView iProgressRemoteView) {
        this.aSz = iProgressRemoteView;
    }

    public final void setIcon(Bitmap bitmap) {
        IProgressRemoteView iProgressRemoteView = this.aSz;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setIcon(bitmap);
        }
    }

    public final void setName(String str) {
        IProgressRemoteView iProgressRemoteView = this.aSz;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setName(str);
        }
    }

    public final void setStatus(String str) {
        IProgressRemoteView iProgressRemoteView = this.aSz;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setStatus(str);
        }
    }

    public final void setProgress(int i, int i2, boolean z) {
        IProgressRemoteView iProgressRemoteView = this.aSz;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setProgress(100, i2, false);
        }
    }

    public final void setSize(String str) {
        IProgressRemoteView iProgressRemoteView = this.aSz;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setSize(str);
        }
    }

    public final void setPercentNum(String str) {
        IProgressRemoteView iProgressRemoteView = this.aSz;
        if (iProgressRemoteView != null) {
            iProgressRemoteView.setPercentNum(str);
        }
    }

    public final void setControlBtnPaused(boolean z) {
        try {
            IProgressRemoteView iProgressRemoteView = this.aSz;
            if (iProgressRemoteView != null) {
                iProgressRemoteView.setControlBtnPaused(z);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    public final RemoteViews build() {
        IProgressRemoteView iProgressRemoteView = this.aSz;
        if (iProgressRemoteView != null) {
            return iProgressRemoteView.build();
        }
        return null;
    }
}
