package android.taobao.windvane.embed;

import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;

/* JADX INFO: loaded from: classes.dex */
public class WVEmbedInitializer {
    public static boolean sInitialized = false;

    public static void init() {
        synchronized (WVEmbedInitializer.class) {
            try {
                if (sInitialized) {
                    return;
                }
                sInitialized = true;
                try {
                    WVEVManager.registerEmbedView(DXMsgConstant.DX_MSG_WIDGET, Class.forName("com.alibaba.triver.cannal_engine.scene.TRWidgetWVEmbedView"), true);
                    WVEVManager.registerEmbedView("demo", EmbedViewDemo.class, true);
                    WVEVManager.registerEmbedView(DXRecyclerLayout.LOAD_MORE_EMPTY, Empty.class, true);
                } catch (Exception e) {
                    RVLLog.log(RVLLevel.Error, "WindVane/WVEmbedInitializer", "failed to register widget component. " + e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
