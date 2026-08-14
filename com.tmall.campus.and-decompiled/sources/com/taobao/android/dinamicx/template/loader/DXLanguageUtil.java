package com.taobao.android.dinamicx.template.loader;

import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.template.download.DXPriorityExecutor;
import com.taobao.android.dinamicx.template.download.DXPriorityRunnable;
import com.taobao.android.dinamicx.template.download.DXThreadFactory;
import com.taobao.android.dinamicx.template.download.DXThreadFactoryConstant;
import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class DXLanguageUtil {
    private static final Comparator FIFO;
    private static DXPriorityExecutor languageExecutor;
    private static DXPriorityExecutor languageExecutorNew;
    private static DXPriorityExecutor languageExecutorOpt;

    static {
        Comparator comparator = new Comparator() { // from class: com.taobao.android.dinamicx.template.loader.DXLanguageUtil.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                if (!(obj instanceof DXPriorityRunnable) || !(obj2 instanceof DXPriorityRunnable)) {
                    return 0;
                }
                DXPriorityRunnable dXPriorityRunnable = (DXPriorityRunnable) obj;
                DXPriorityRunnable dXPriorityRunnable2 = (DXPriorityRunnable) obj2;
                int i = dXPriorityRunnable.priority - dXPriorityRunnable2.priority;
                return i == 0 ? (int) (dXPriorityRunnable.SEQ - dXPriorityRunnable2.SEQ) : i;
            }
        };
        FIFO = comparator;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        languageExecutor = new DXPriorityExecutor(1, 1, 3L, timeUnit, new PriorityBlockingQueue(20480, comparator), new DXThreadFactory(DXThreadFactoryConstant.DX_LANGUAGE_PATCH, true));
        languageExecutorNew = new DXPriorityExecutor(1, 1, 3L, timeUnit, new PriorityBlockingQueue(20480, comparator), new DXThreadFactory(DXThreadFactoryConstant.DX_LANGUAGE_NEW, true));
        languageExecutorOpt = new DXPriorityExecutor(1, 1, 3L, timeUnit, new PriorityBlockingQueue(20480, comparator), new DXThreadFactory(DXThreadFactoryConstant.DX_LANGUAGE_OPT, true));
    }

    public static void runForLanguage(Runnable runnable) {
        if (runnable != null) {
            if (DXConfigCenter.isDinamicLanguageBugfix()) {
                DXLog.releaseLog(" DXLanguageUtil runForLanguage bugfix new");
                languageExecutorNew.execute(runnable);
            } else if (DXConfigCenter.isDinamicOptLanguagePerfOpt()) {
                DXLog.releaseLog(" DXLanguageUtil runForLanguage perf opt new");
                languageExecutorOpt.execute(runnable);
            } else {
                DXLog.releaseLog(" DXLanguageUtil runForLanguage new");
                languageExecutor.execute(runnable);
            }
        }
    }
}
