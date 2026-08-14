package com.taobao.monitor.impl.trace;

import android.os.Bundle;
import android.os.Message;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class FPSDispatcher extends AbsDispatcher<FPSListener> implements ThreadSwitcher.ThreadConversion {

    public interface FPSListener {
        void blockFps(int i);

        void frameDataPerSecond(String str, int i, int i2, int i3, int i4, int i5, int i6);

        void scrollHitchRate(int i);
    }

    public FPSDispatcher() {
        ThreadSwitcher.instance().setConversion(this);
    }

    public void frameDataPerSecond(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 120;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putString("dataType", str);
        bundleObtainBundle.putInt("fps", i);
        bundleObtainBundle.putInt("jankCount", i2);
        bundleObtainBundle.putInt("movieJankCount", i3);
        bundleObtainBundle.putInt("movieBigJankCount", i4);
        bundleObtainBundle.putInt("frozenFrameCount", i5);
        bundleObtainBundle.putInt("slowFrameCount", i6);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    public void blockFps(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putInt("fps", i);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    public void scrollHitchRate(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 122;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putInt("scrollHitchRate", i);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
    }

    @Override // com.taobao.monitor.impl.common.ThreadSwitcher.ThreadConversion
    public int[] whats() {
        return new int[]{120, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH, 122};
    }

    @Override // com.taobao.monitor.impl.common.ThreadSwitcher.ThreadConversion
    public void onThreadChanged(int i, Message message) {
        switch (i) {
            case 120:
                Bundle data = message.getData();
                if (data != null) {
                    Iterator it = this.listeners.iterator();
                    while (it.hasNext()) {
                        ((FPSListener) it.next()).frameDataPerSecond(data.getString("dataType"), data.getInt("fps"), data.getInt("jankCount"), data.getInt("movieJankCount"), data.getInt("movieBigJankCount"), data.getInt("frozenFrameCount"), data.getInt("slowFrameCount"));
                    }
                    ThreadSwitcher.instance().recycleBundle(data);
                    break;
                }
                break;
            case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                Bundle data2 = message.getData();
                if (data2 != null) {
                    Iterator it2 = this.listeners.iterator();
                    while (it2.hasNext()) {
                        ((FPSListener) it2.next()).blockFps(data2.getInt("fps"));
                    }
                    ThreadSwitcher.instance().recycleBundle(data2);
                    break;
                }
                break;
            case 122:
                Bundle data3 = message.getData();
                if (data3 != null) {
                    Iterator it3 = this.listeners.iterator();
                    while (it3.hasNext()) {
                        ((FPSListener) it3.next()).scrollHitchRate(data3.getInt("scrollHitchRate"));
                    }
                    break;
                }
                break;
        }
    }
}
