package com.kwad.sdk.crash.report;

import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15260a;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.report.request.C15311b;
import com.kwad.sdk.crash.report.request.C15312c;
import com.kwad.sdk.crash.utils.C15321c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15304c implements InterfaceC15306e {
    private ArrayList<a> bfD = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m69773a(ExceptionMessage exceptionMessage, int i, @Nullable CountDownLatch countDownLatch) {
        try {
            m69769QG();
            m69771b(exceptionMessage, i, countDownLatch);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            this.bfD.add(new a(exceptionMessage, i));
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    /* JADX INFO: renamed from: QG */
    private void m69769QG() {
        if (this.bfD.isEmpty()) {
            return;
        }
        try {
            Iterator<a> it = this.bfD.iterator();
            while (it.hasNext()) {
                a next = it.next();
                m69771b(next.bfE, next.bfF, null);
                it.remove();
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m69771b(ExceptionMessage exceptionMessage, int i, @Nullable CountDownLatch countDownLatch) {
        if (exceptionMessage == null || !m69772c(exceptionMessage)) {
            return;
        }
        if (i == 3) {
            C15302a.m69763b(exceptionMessage);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(C15312c.m69806d(exceptionMessage));
        C15311b.m69800a(arrayList, countDownLatch);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.crash.report.c$a */
    public static class a {
        private ExceptionMessage bfE;
        private int bfF;

        public a(ExceptionMessage exceptionMessage, int i) {
            this.bfE = exceptionMessage;
            this.bfF = i;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m69772c(ExceptionMessage exceptionMessage) {
        try {
            C15267e c15267eM69696Qd = C15267e.m69696Qd();
            if (c15267eM69696Qd.m69701Qi() != null && c15267eM69696Qd.m69700Qh() != 2) {
                List<C15260a> list = c15267eM69696Qd.m69701Qi().bdU;
                double d = c15267eM69696Qd.m69701Qi().bdv;
                String appId = c15267eM69696Qd.getAppId();
                String sdkVersion = c15267eM69696Qd.getSdkVersion();
                for (C15260a c15260a : list) {
                    if (c15260a != null && (C15321c.m69821b(c15260a.bds) || c15260a.bds.contains(appId))) {
                        if (C15321c.m69821b(c15260a.bdt) || c15260a.bdt.contains(sdkVersion)) {
                            if (C15321c.m69821b(c15260a.bdu) || m69770a(exceptionMessage.mCrashDetail, c15260a.bdu)) {
                                d = c15260a.bdv;
                            }
                        }
                    }
                }
                return Math.random() < d;
            }
            return true;
        } catch (Exception e) {
            C14994c.m68256w("BaseExceptionUploader", Log.getStackTraceString(e));
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m69770a(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }
}
