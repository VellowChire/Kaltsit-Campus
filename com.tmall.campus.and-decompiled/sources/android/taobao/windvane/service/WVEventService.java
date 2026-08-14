package android.taobao.windvane.service;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IWVWebView;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WVEventService {
    public static volatile WVEventService EventManager = null;
    public static int WV_BACKWARD_EVENT = -1;
    public static int WV_EVENT = 0;
    public static int WV_FORWARD_EVENT = 1;
    public List<WVEventListener> mBackwardList;
    public List<WVEventListener> mForwardList;
    public List<WVEventListener> mList;
    public final boolean useNewOnEvent;

    public WVEventService() {
        boolean z = WVCommonConfig.commonConfig.enableUseNewOnEvent;
        this.useNewOnEvent = z;
        RVLLog.log(RVLLevel.Error, "WVEventService", "WVEventService useNewOnEvent=" + z);
        if (z) {
            this.mForwardList = new CopyOnWriteArrayList();
            this.mList = new CopyOnWriteArrayList();
            this.mBackwardList = new CopyOnWriteArrayList();
        } else {
            this.mForwardList = new ArrayList();
            this.mList = new ArrayList();
            this.mBackwardList = new ArrayList();
        }
    }

    public static WVEventService getInstance() {
        if (EventManager == null) {
            synchronized (WVEventService.class) {
                try {
                    if (EventManager == null) {
                        EventManager = new WVEventService();
                    }
                } finally {
                }
            }
        }
        return EventManager;
    }

    public synchronized void addEventListener(WVEventListener wVEventListener, int i) {
        try {
            TaoLog.m24v("WVEventService", "addEventListener " + wVEventListener);
            if (wVEventListener != null) {
                if (i == WV_FORWARD_EVENT) {
                    if (!this.mForwardList.contains(wVEventListener)) {
                        this.mForwardList.add(wVEventListener);
                    }
                } else if (i == WV_EVENT) {
                    this.mList.add(wVEventListener);
                } else if (i == WV_BACKWARD_EVENT) {
                    this.mBackwardList.add(wVEventListener);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void addEventListener(WVEventListener wVEventListener) {
        addEventListener(wVEventListener, WV_EVENT);
    }

    public synchronized void removeEventListener(WVEventListener wVEventListener) {
        try {
            TaoLog.m24v("WVEventService", "removeEventListener " + wVEventListener);
            if (wVEventListener != null) {
                int iIndexOf = this.mList.indexOf(wVEventListener);
                if (-1 != iIndexOf) {
                    this.mList.remove(iIndexOf);
                }
                int iIndexOf2 = this.mForwardList.indexOf(wVEventListener);
                if (-1 != iIndexOf2) {
                    this.mForwardList.remove(iIndexOf2);
                }
                int iIndexOf3 = this.mBackwardList.indexOf(wVEventListener);
                if (-1 != this.mBackwardList.indexOf(wVEventListener)) {
                    this.mBackwardList.remove(iIndexOf3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public WVEventResult onEvent(int i, IWVWebView iWVWebView, String str, Object... objArr) {
        WVEventResult wVEventResultOnEventWithoutLock;
        if (this.useNewOnEvent) {
            return OnEventWithoutLock(i, iWVWebView, str, objArr);
        }
        synchronized (this) {
            wVEventResultOnEventWithoutLock = OnEventWithoutLock(i, iWVWebView, str, objArr);
        }
        return wVEventResultOnEventWithoutLock;
    }

    public WVEventResult OnEventWithoutLock(int i, IWVWebView iWVWebView, String str, Object... objArr) {
        WVEventContext wVEventContext = new WVEventContext(iWVWebView, str);
        WVEventResult wVEventResultTriggerOnEvent = triggerOnEvent(this.mForwardList, i, wVEventContext, objArr);
        if (wVEventResultTriggerOnEvent != null) {
            return wVEventResultTriggerOnEvent;
        }
        WVEventResult wVEventResultTriggerOnEvent2 = triggerOnEvent(this.mList, i, wVEventContext, objArr);
        if (wVEventResultTriggerOnEvent2 != null) {
            return wVEventResultTriggerOnEvent2;
        }
        WVEventResult wVEventResultTriggerOnEvent3 = triggerOnEvent(this.mBackwardList, i, wVEventContext, objArr);
        return wVEventResultTriggerOnEvent3 != null ? wVEventResultTriggerOnEvent3 : new WVEventResult(false);
    }

    public static WVEventResult triggerOnEvent(List<WVEventListener> list, int i, WVEventContext wVEventContext, Object... objArr) {
        WVEventResult wVEventResultOnEvent;
        if (list == null) {
            return null;
        }
        for (WVEventListener wVEventListener : list) {
            if (wVEventListener != null && (wVEventResultOnEvent = wVEventListener.onEvent(i, wVEventContext, objArr)) != null && wVEventResultOnEvent.isSuccess) {
                return wVEventResultOnEvent;
            }
        }
        return null;
    }

    public WVEventResult onEvent(int i) {
        return onEvent(i, null, null, new Object[0]);
    }

    public WVEventResult onEvent(int i, Object... objArr) {
        return onEvent(i, null, null, objArr);
    }
}
