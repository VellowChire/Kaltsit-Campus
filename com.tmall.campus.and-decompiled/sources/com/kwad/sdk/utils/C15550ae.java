package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ae */
/* JADX INFO: loaded from: classes5.dex */
public final class C15550ae {

    /* JADX INFO: renamed from: jk */
    private static Handler f59710jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: NK */
    private static volatile boolean f59709NK = false;

    public static /* synthetic */ boolean access$002(boolean z) {
        f59709NK = false;
        return false;
    }

    /* JADX INFO: renamed from: U */
    public static void m70824U(Context context, String str) {
        m70828b(context, str, C14385R.layout.ksad_toast_success);
    }

    /* JADX INFO: renamed from: V */
    public static void m70825V(Context context, String str) {
        m70828b(context, str, C14385R.layout.ksad_content_alliance_toast_2);
    }

    /* JADX INFO: renamed from: c */
    public static void m70830c(Context context, String str, long j) {
        m70827a(context, str, C14385R.layout.ksad_content_alliance_toast_2, 0L);
    }

    /* JADX INFO: renamed from: d */
    public static void m70831d(Context context, String str, long j) {
        m70827a(context, str, C14385R.layout.ksad_toast_corner, 0L);
    }

    /* JADX INFO: renamed from: b */
    private static void m70828b(Context context, String str, int i) {
        m70827a(context, str, i, 800L);
    }

    /* JADX INFO: renamed from: a */
    private static void m70827a(Context context, String str, int i, long j) {
        if (C14250a.ayO.booleanValue() && !f59709NK) {
            f59709NK = true;
            View viewInflate = C15668m.inflate(context, i, null);
            ((TextView) viewInflate.findViewById(C14385R.id.ksad_message_toast_txt)).setText(str);
            Toast toast = new Toast(context.getApplicationContext());
            toast.setGravity(17, 0, 0);
            toast.setDuration(0);
            toast.setView(viewInflate);
            toast.show();
            f59710jk.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.ae.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C15550ae.access$002(false);
                }
            }, j);
        }
    }

    /* JADX INFO: renamed from: W */
    public static void m70826W(Context context, String str) {
        m70830c(context, str, 0L);
    }

    /* JADX INFO: renamed from: c */
    public static void m70829c(Context context, String str, int i) {
        if (C14250a.ayO.booleanValue()) {
            Context applicationContext = context.getApplicationContext();
            View viewInflate = LayoutInflater.from(applicationContext).inflate(C14385R.layout.ksad_content_alliance_toast, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(C14385R.id.ksad_message_toast_txt)).setText(str);
            Toast toast = new Toast(applicationContext);
            toast.setGravity(17, 0, 0);
            toast.setDuration(0);
            toast.setView(viewInflate);
            toast.show();
        }
    }
}
