package com.taobao.monitor.impl.data.firstframe;

import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackCollector;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.procedure.IPage;
import com.taobao.monitor.procedure.ProcedureManagerProxy;

/* JADX INFO: loaded from: classes6.dex */
public class WindowFocusChangedCollector implements WindowCallbackProxy.WindowFocusChangedListener {
    public WindowCallbackCollector callbackCollector;
    public IPage page;

    public void start(WindowCallbackCollector windowCallbackCollector, IPage iPage) {
        this.callbackCollector = windowCallbackCollector;
        this.page = iPage;
        if (windowCallbackCollector != null) {
            windowCallbackCollector.addUiThreadWindowFocusListener(this);
        }
    }

    @Override // com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.WindowFocusChangedListener
    public void onWindowFocusChanged(boolean z) {
        IPage iPage = this.page;
        if (iPage != null) {
            ProcedureManagerProxy.PROXY.getProcedure(iPage.getPageSession()).stageIfAbsent("windowFirstFocus", TimeUtils.currentTimeMillis());
            DataLoggerUtils.logEvent("WindowFirstFocus", this.page.getPageSession(), this.page.getPageName());
        }
        Global.instance().mainHandler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.firstframe.WindowFocusChangedCollector.1
            @Override // java.lang.Runnable
            public void run() {
                if (WindowFocusChangedCollector.this.callbackCollector != null) {
                    WindowFocusChangedCollector.this.callbackCollector.removeUiThreadWindowFocusListener(WindowFocusChangedCollector.this);
                }
            }
        });
    }
}
