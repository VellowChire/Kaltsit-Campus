package mtopsdk.mtop.xcommand;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import mtopsdk.common.util.StringUtils;

/* JADX INFO: loaded from: classes8.dex */
public class XcmdEventMgr {
    private static final String TAG = "mtopsdk.XcmdEventMgr";
    static Set<NewXcmdListener> oxcmdListeners = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: xm */
    private static XcmdEventMgr f78464xm;

    public static XcmdEventMgr getInstance() {
        if (f78464xm == null) {
            synchronized (XcmdEventMgr.class) {
                try {
                    if (f78464xm == null) {
                        f78464xm = new XcmdEventMgr();
                    }
                } finally {
                }
            }
        }
        return f78464xm;
    }

    public void addOrangeXcmdListener(NewXcmdListener newXcmdListener) {
        oxcmdListeners.add(newXcmdListener);
    }

    public void removeOrangeXcmdListener(NewXcmdListener newXcmdListener) {
        oxcmdListeners.remove(newXcmdListener);
    }

    public void onOrangeEvent(String str) {
        if (StringUtils.isBlank(str)) {
            return;
        }
        NewXcmdEvent newXcmdEvent = new NewXcmdEvent(str);
        Iterator<NewXcmdListener> it = oxcmdListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEvent(newXcmdEvent);
            } catch (Throwable unused) {
            }
        }
    }
}
