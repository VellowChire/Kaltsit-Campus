package com.taobao.downloader.request;

import android.text.TextUtils;
import com.taobao.downloader.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadRequest {
    public List<Item> downloadList;
    public Param downloadParam;

    public boolean validate() {
        List<Item> list;
        if (this.downloadParam == null || (list = this.downloadList) == null || list.isEmpty()) {
            LogUtil.warn("downloader", "param is not complete", new Object[0]);
            return false;
        }
        if (TextUtils.isEmpty(this.downloadParam.fileStorePath)) {
            LogUtil.warn("downloader", "lack of store path", new Object[0]);
            return false;
        }
        Iterator<Item> it = this.downloadList.iterator();
        while (it.hasNext()) {
            if (TextUtils.isEmpty(it.next().url)) {
                LogUtil.warn("downloader", "lack of download url", new Object[0]);
                return false;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Item item : this.downloadList) {
            if (!arrayList.contains(item)) {
                arrayList.add(item);
            }
        }
        this.downloadList = arrayList;
        return true;
    }
}
