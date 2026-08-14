package com.taobao.update.datasource.emas;

import android.os.Handler;
import com.alibaba.emas.publish.EmasPublishCallback;
import com.taobao.update.datasource.IUpdater;
import com.taobao.update.datasource.data.UpdateDataListener;
import com.taobao.update.datasource.logger.Log;
import com.taobao.update.datasource.logger.LoggerWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class EmasPublishUpdater implements IUpdater {
    public Handler handler;
    public Log log = LoggerWrapper.getLog(EmasPublishUpdater.class, (Log) null);
    public List<UpdateDataListener> mListeners = new ArrayList();

    public EmasPublishUpdater(Handler handler) {
        this.handler = handler;
    }

    public void registerDataListener(UpdateDataListener updateDataListener) {
        synchronized (this.mListeners) {
            this.mListeners.add(updateDataListener);
        }
    }

    public class PublishCallback implements EmasPublishCallback {
        public PublishCallback() {
        }
    }
}
