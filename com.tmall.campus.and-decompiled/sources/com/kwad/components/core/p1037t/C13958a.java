package com.kwad.components.core.p1037t;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.utils.C15622j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.t.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13958a {
    private static volatile C13958a alm;
    private C15622j ali;
    private List<WeakReference<OfflineOnAudioConflictListener>> alj = new ArrayList();
    private boolean alk = false;
    private boolean all = false;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m64674a(C13958a c13958a, boolean z) {
        c13958a.all = true;
        return true;
    }

    private C13958a(@NonNull Context context) {
        init(context);
    }

    /* JADX INFO: renamed from: aO */
    public static C13958a m64675aO(@NonNull Context context) {
        if (alm == null) {
            synchronized (C13958a.class) {
                try {
                    if (alm == null) {
                        alm = new C13958a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return alm;
    }

    private void init(Context context) {
        this.alk = false;
        C15622j c15622j = new C15622j(context);
        this.ali = c15622j;
        c15622j.m71380c(new C15622j.a() { // from class: com.kwad.components.core.t.a.1
            @Override // com.kwad.sdk.utils.C15622j.a
            public final void onAudioBeOccupied() {
                Iterator it = C13958a.this.alj.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference == null) {
                        it.remove();
                    } else {
                        OfflineOnAudioConflictListener offlineOnAudioConflictListener = (OfflineOnAudioConflictListener) weakReference.get();
                        if (offlineOnAudioConflictListener != null) {
                            offlineOnAudioConflictListener.onAudioBeOccupied();
                        } else {
                            it.remove();
                        }
                    }
                }
                C13958a.m64674a(C13958a.this, true);
            }

            @Override // com.kwad.sdk.utils.C15622j.a
            public final void onAudioBeReleased() {
                Iterator it = C13958a.this.alj.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference == null) {
                        it.remove();
                    } else {
                        OfflineOnAudioConflictListener offlineOnAudioConflictListener = (OfflineOnAudioConflictListener) weakReference.get();
                        if (offlineOnAudioConflictListener != null) {
                            offlineOnAudioConflictListener.onAudioBeReleased();
                        } else {
                            it.remove();
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m64676a(OfflineOnAudioConflictListener offlineOnAudioConflictListener) {
        this.alj.add(new WeakReference<>(offlineOnAudioConflictListener));
    }

    /* JADX INFO: renamed from: b */
    public final void m64677b(OfflineOnAudioConflictListener offlineOnAudioConflictListener) {
        Iterator<WeakReference<OfflineOnAudioConflictListener>> it = this.alj.iterator();
        while (it.hasNext()) {
            WeakReference<OfflineOnAudioConflictListener> next = it.next();
            if (next == null || next.get() == offlineOnAudioConflictListener) {
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: bd */
    public final boolean m64678bd(boolean z) {
        C15622j c15622j = this.ali;
        if (c15622j == null) {
            return false;
        }
        if (!z && this.alk) {
            return false;
        }
        this.alk = true;
        this.all = false;
        return c15622j.m71379Ut();
    }

    /* JADX INFO: renamed from: wD */
    public final boolean m64679wD() {
        return this.all;
    }

    /* JADX INFO: renamed from: wE */
    public final boolean m64680wE() {
        return this.alk;
    }
}
