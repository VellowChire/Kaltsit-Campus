package com.kwad.sdk.core.video.p1127a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.C15109g;
import com.kwad.sdk.core.report.C15116n;
import com.kwad.sdk.service.C15535d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15569ax;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15173e {
    private static AtomicBoolean aZt = null;
    private static int aZu = -1;
    private static final AtomicBoolean aZv = new AtomicBoolean(false);
    private static final AtomicBoolean aZw = new AtomicBoolean(false);
    private static int aZx = 0;
    private static boolean amw = false;

    /* JADX INFO: renamed from: OK */
    public static int m69292OK() {
        return aZx;
    }

    /* JADX INFO: renamed from: OL */
    public static boolean m69293OL() {
        AtomicBoolean atomicBoolean = aZt;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
        aZt = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* JADX INFO: renamed from: HZ */
    public static boolean m69291HZ() {
        return aZw.get() || C14250a.f59540OB.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15171c m69294a(@NonNull Context context, boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        InterfaceC15171c interfaceC15171c;
        InterfaceC15171c interfaceC15171c2;
        try {
            if (!m69291HZ() || !z2 || !m69293OL()) {
                C14994c.m68254i("MediaPlayerImpl", "constructPlayer AndroidMediaPlayer");
                C15170b c15170b = new C15170b();
                aZx = 1;
                interfaceC15171c2 = c15170b;
            } else {
                C14994c.m68254i("MediaPlayerImpl", "constructPlayer KwaiMediaPlayer");
                C15172d c15172d = new C15172d(i);
                aZx = 2;
                c15172d.m69289bK(z);
                interfaceC15171c2 = c15172d;
            }
            z4 = false;
            interfaceC15171c = interfaceC15171c2;
        } catch (Throwable th) {
            C14994c.m68250e("MediaPlayerImpl", "constructPlayer exception, using AndroidMediaPlayer", th);
            if (!amw) {
                amw = true;
                C15535d.gatherException(th);
            }
            C15170b c15170b2 = new C15170b();
            aZx = 1;
            z4 = true;
            interfaceC15171c = c15170b2;
        }
        int iM71057a = C15569ax.m71057a(m69291HZ(), ServiceProvider.get(InterfaceC15528f.class) != null && ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu(), z2, m69293OL(), z4, z3, interfaceC15171c.getMediaPlayerType());
        C14994c.m68243W("KwaiPlayHelper", "player v=" + Integer.toBinaryString(iM71057a));
        if (aZu != iM71057a) {
            aZu = iM71057a;
            m69295eL(iM71057a);
        }
        return interfaceC15171c;
    }

    /* JADX INFO: renamed from: eL */
    private static void m69295eL(int i) {
        C15116n c15116n = new C15116n(10212L);
        c15116n.aVZ = i;
        C15109g.m68717a(c15116n);
    }
}
