package com.taobao.tao.log.logger;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;
import com.taobao.tao.log.TLogNative;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class PageLogger extends ILogger implements Serializable {
    public static final int PAGE_STATUS_APPEAR = 2;
    public static final int PAGE_STATUS_DISAPPEAR = 3;
    public static final int PAGE_STATUS_ENTER = 1;
    public static final int PAGE_STATUS_LEAVE = 4;
    public static final int PAGE_TYPE_ACTIVITY = 1;
    public static final int PAGE_TYPE_FRAGMENT = 2;
    public static final int PAGE_TYPE_UNKNOWN = 0;
    private static final String TAG = "PageLog";

    @JSONField(name = "id")
    private String pageID;

    @JSONField(name = "status")
    private int pageStatus;

    @JSONField(name = "name")
    private String pageName = null;

    @JSONField(name = "type")
    private int pageType = 0;

    @JSONField(name = "url")
    private String pageUrl = null;

    public static PageLogger builder(int pageStatus, String pageID) {
        return new PageLogger(pageStatus, pageID);
    }

    private PageLogger(int pageStatus, String pageID) {
        this.pageStatus = pageStatus;
        this.pageID = pageID;
    }

    public PageLogger setPageName(String pageName) {
        this.pageName = pageName;
        return this;
    }

    public PageLogger setPageID(String pageID) {
        this.pageID = pageID;
        return this;
    }

    public PageLogger setPageType(int pageType) {
        this.pageType = pageType;
        return this;
    }

    public PageLogger setPageUrl(String pageUrl) {
        if (TextUtils.isEmpty(pageUrl)) {
            this.pageUrl = null;
        } else if (pageUrl.length() > 20480) {
            this.pageUrl = pageUrl.substring(0, 20480);
        }
        this.pageUrl = pageUrl;
        return this;
    }

    public PageLogger setData(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            if (this.data == null) {
                this.data = new HashMap();
            }
            this.data.putAll(map);
        }
        return this;
    }

    public PageLogger setData(String key, String value) {
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(key, value);
        return this;
    }

    public PageLogger setData(Map.Entry<String, String> entry) {
        if (this.data == null) {
            this.data = new HashMap();
        }
        this.data.put(entry.getKey(), entry.getValue());
        return this;
    }

    @Override // com.taobao.tao.log.logger.ILogger
    public void log() {
        TLogNative.writeLog(LogCategory.PageLog, LogLevel.I, TAG, "", toString());
    }

    public String getPageID() {
        return this.pageID;
    }

    public String getPageName() {
        return this.pageName;
    }

    public int getPageStatus() {
        return this.pageStatus;
    }

    public int getPageType() {
        return this.pageType;
    }

    public String getPageUrl() {
        return this.pageUrl;
    }
}
