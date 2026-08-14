package com.taobao.monitor.impl.data;

import android.view.View;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.Logger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsWebView implements IWebView {
    public long progressEndTime;
    public long startTime;
    public int progress = 0;
    public int hashCode = 0;

    public abstract int getProgress(View view);

    @Override // com.taobao.monitor.impl.data.IWebView
    public int webViewProgress(final View view) {
        if (view.hashCode() != this.hashCode) {
            this.hashCode = view.hashCode();
            this.progress = 0;
            this.startTime = TimeUtils.currentTimeMillis();
            this.progressEndTime = 0L;
            return this.progress;
        }
        if (this.progress != 100) {
            Global.instance().mainHandler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.AbsWebView.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AbsWebView absWebView = AbsWebView.this;
                        absWebView.progress = absWebView.getProgress(view);
                        if (AbsWebView.this.progress == 100) {
                            AbsWebView.this.progressEndTime = TimeUtils.currentTimeMillis();
                        }
                    } catch (Exception e) {
                        Logger.throwException(e);
                        AbsWebView.this.progress = 0;
                    }
                }
            });
        }
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        if (this.progressEndTime != 0) {
            float fMin = ((10 - Math.min(10L, r4 - this.startTime)) * 1.5f) / 10.0f;
            long j = this.progressEndTime;
            if (jCurrentTimeMillis - j > fMin * (j - this.startTime)) {
                return this.progress;
            }
        }
        return this.progress - 1;
    }
}
