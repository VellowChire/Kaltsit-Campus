package com.kwad.sdk.crash.online.monitor.block;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.report.AbstractC15107e;
import com.kwad.sdk.crash.online.monitor.block.BlockEvent;
import com.kwad.sdk.crash.online.monitor.block.report.BlockReportAction;
import com.kwad.sdk.crash.online.monitor.block.report.C15301a;
import com.kwad.sdk.crash.online.monitor.p1144a.C15290a;
import com.kwad.sdk.crash.report.C15309h;
import com.kwad.sdk.crash.report.request.C15311b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15300f {
    @Nullable
    /* JADX INFO: renamed from: b */
    private static String m69755b(String str, long j, long j2, String str2, String str3) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            str = m69758gy(C15296b.m69740gw(str));
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (j2 == 0) {
                j2 = 2000;
            }
        } catch (Exception e) {
            C14994c.m68256w("perfMonitor.Reporter", Log.getStackTraceString(e));
        }
        return m69756c(str, j, j2, str2, str3).toJson().toString();
    }

    /* JADX INFO: renamed from: c */
    private static BlockEvent m69756c(String str, long j, long j2, String str2, String str3) {
        BlockEvent blockEvent = new BlockEvent();
        blockEvent.blockDuration = j2;
        blockEvent.currentActivity = str2;
        blockEvent.processName = str3;
        BlockEvent.C15293a c15293a = new BlockEvent.C15293a();
        c15293a.beZ = str;
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        c15293a.beX = j;
        c15293a.repeatCount = (int) (j2 / blockEvent.blockLoopInterval);
        blockEvent.stackTraceSample.add(c15293a);
        return blockEvent;
    }

    /* JADX INFO: renamed from: gy */
    private static String m69758gy(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            boolean zStartsWith = str.startsWith(" \n");
            C14994c.m68247d("perfMonitor.Reporter", "oldVersion:" + zStartsWith);
            if (zStartsWith) {
                if (str.contains("at ")) {
                    str = str.substring(str.indexOf("at "));
                }
                str = str.replaceAll(SymbolExpUtil.SYMBOL_COLON, "\\.") + "\n";
            }
            String strReplaceAll = str.replaceAll("at ", "").replaceAll(TextNode.PADDING_TEXT, "");
            if (strReplaceAll.contains("\n")) {
                strReplaceAll = strReplaceAll.replaceAll("\n", "\n\tat ");
            }
            return "\n\tat " + (strReplaceAll + "_").replaceAll("\n\tat _", "\n");
        } catch (Exception e) {
            C14994c.m68256w("perfMonitor.Reporter", Log.getStackTraceString(e));
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m69754a(String str, long j, long j2, String str2, String str3, boolean z) {
        try {
            m69760i(m69755b(str, j, j2, str2, str3), false);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m69760i(final String str, final boolean z) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.crash.online.monitor.block.f.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z || C15300f.m69752QA() == 1) {
                    C14994c.m68247d("perfMonitor.Reporter", "report now :" + str);
                    C15309h.m69798ak("perf-block", str);
                    return;
                }
                BlockReportAction blockReportAction = new BlockReportAction(str);
                C14994c.m68247d("perfMonitor.Reporter", "write to db :" + blockReportAction.toJson().toString());
                final Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
                if (context == null) {
                    return;
                }
                C15301a.m69761cx(context).mo68713o(blockReportAction);
                if (C15300f.m69751MQ()) {
                    final List<AbstractC15107e> listM68709MY = C15301a.m69761cx(context).m68709MY();
                    ArrayList arrayList = new ArrayList();
                    Iterator<AbstractC15107e> it = listM68709MY.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((BlockReportAction) it.next()).msg);
                    }
                    C15309h.m69796a("perf-block", arrayList, new C15311b.a() { // from class: com.kwad.sdk.crash.online.monitor.block.f.1.1
                        @Override // com.kwad.sdk.crash.report.request.C15311b.a
                        public final void onSuccess() {
                            C15301a.m69761cx(context).mo68706H(listM68709MY);
                        }

                        @Override // com.kwad.sdk.crash.report.request.C15311b.a
                        public final void onError(int i, String str2) {
                            C14994c.m68256w("perfMonitor.Reporter", "errorCode:" + i + " errorMsg:" + str2);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: QA */
    public static int m69752QA() {
        C15290a c15290aM69747Qy = C15299e.m69747Qy();
        if (c15290aM69747Qy != null) {
            return c15290aM69747Qy.bfu;
        }
        return 20;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: MQ */
    public static boolean m69751MQ() {
        int iM69752QA = m69752QA();
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return false;
        }
        long size = C15301a.m69761cx(context).size();
        C14994c.m68247d("perfMonitor.Reporter", "size:" + size + " limit:" + iM69752QA);
        return size >= ((long) iM69752QA);
    }

    /* JADX INFO: renamed from: gz */
    public static void m69759gz(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C14994c.m68247d("perfMonitor.Reporter", "reportPrinterName:" + str);
        if (C15299e.m69748Qz()) {
            C15298d c15298d = new C15298d();
            c15298d.bff = str;
            c15298d.bfh = C15294a.m69731Qx();
            C14471c.m66821q(c15298d);
        }
    }

    /* JADX INFO: renamed from: gA */
    public static void m69757gA(String str) {
        try {
            C15298d c15298d = new C15298d();
            c15298d.errorMsg = str;
            c15298d.bfh = C15294a.m69731Qx();
            C14471c.m66821q(c15298d);
        } catch (Exception unused) {
        }
        C14994c.m68256w("perfMonitor.Reporter", str);
    }
}
