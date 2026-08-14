package com.kwad.components.core.p1037t;

import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.t.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13967j {
    private static long alA;
    private boolean alB;
    private long alC;
    private long alz;

    public C13967j() {
        this(false);
    }

    public C13967j(boolean z) {
        this(z, 1000L);
    }

    private C13967j(boolean z, long j) {
        this.alB = z;
        this.alC = 1000L;
    }

    /* JADX INFO: renamed from: a */
    public final void m64702a(View view, @NonNull View.OnClickListener onClickListener) {
        C14994c.m68247d("click", "cur:" + SystemClock.elapsedRealtime() + " pre:" + this.alz + " global:" + this.alB + " gt:" + alA);
        if (SystemClock.elapsedRealtime() - (this.alB ? alA : this.alz) > this.alC) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.alz = jElapsedRealtime;
            alA = jElapsedRealtime;
            onClickListener.onClick(view);
        }
    }
}
