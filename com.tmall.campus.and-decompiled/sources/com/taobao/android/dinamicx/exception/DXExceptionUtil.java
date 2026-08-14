package com.taobao.android.dinamicx.exception;

import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dxcommon.expression.DXExprException;

/* JADX INFO: loaded from: classes6.dex */
public class DXExceptionUtil {
    private static boolean needCrash = false;

    /* JADX WARN: Unreachable blocks removed: 9, instructions: 10 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x0041
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.lang.String getStackTrace(java.lang.Throwable r3) {
        /*
            if (r3 != 0) goto L5
            java.lang.String r3 = ""
            return r3
        L5:
            r0 = 0
            java.io.StringWriter r1 = new java.io.StringWriter     // Catch: java.lang.Throwable -> L25
            r1.<init>()     // Catch: java.lang.Throwable -> L25
            java.io.PrintWriter r2 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L26
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L26
            r3.printStackTrace(r2)     // Catch: java.lang.Throwable -> L23
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L23
            r2.close()     // Catch: java.io.IOException -> L1e
            r1.close()     // Catch: java.io.IOException -> L1e
            goto L22
        L1e:
            r0 = move-exception
            printStack(r0)
        L22:
            return r3
        L23:
            r0 = r2
            goto L26
        L25:
            r1 = r0
        L26:
            java.lang.String r3 = "DXExceptionUtil getStackTrace Exception"
            if (r0 == 0) goto L30
            r0.close()     // Catch: java.io.IOException -> L2e
            goto L30
        L2e:
            r0 = move-exception
            goto L36
        L30:
            if (r1 == 0) goto L39
            r1.close()     // Catch: java.io.IOException -> L2e
            goto L39
        L36:
            printStack(r0)
        L39:
            return r3
        L3a:
            r3 = move-exception
            if (r0 == 0) goto L43
            r0.close()     // Catch: java.io.IOException -> L41
            goto L43
        L41:
            r0 = move-exception
            goto L49
        L43:
            if (r1 == 0) goto L4c
            r1.close()     // Catch: java.io.IOException -> L41
            goto L4c
        L49:
            printStack(r0)
        L4c:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.android.dinamicx.exception.DXExceptionUtil.getStackTrace(java.lang.Throwable):java.lang.String");
    }

    public static void printStack(Throwable th) {
        printStack(th, true);
    }

    public static void printStackV4(Throwable th) {
        printStack(th, true);
    }

    public static void printStack(Throwable th, boolean z) {
        if (!DinamicXEngine.isDebug() || th == null || DXABGlobalManager.closeDebugException()) {
            return;
        }
        DXLog.m78473e(getStackTrace(th));
        if (z && DXConfigCenter.isNeedThrowException()) {
            throw new RuntimeException(th);
        }
        if (th instanceof DXExprException) {
            throw ((DXExprException) th);
        }
    }

    public static void printStackDebug(Throwable th) {
        if (!DinamicXEngine.isDebug() || DXABGlobalManager.closeDebugException()) {
            return;
        }
        th.printStackTrace();
        throw new RuntimeException(th);
    }
}
