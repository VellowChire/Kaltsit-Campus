package com.taobao.android.dinamicx.template;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.p1454db.DXDataBaseHelper;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplateDBManager {
    private static final String DEFAULT_BIZ_TYPE = "DinamicX_db";
    private String bizType;
    private volatile DXDataBaseHelper dXDataBaseHelper;

    private DXTemplateDBManager() {
        this.bizType = DEFAULT_BIZ_TYPE;
    }

    public static DXTemplateDBManager getInstance() {
        return DXTemplateDBManagerHolder.instance;
    }

    public synchronized void init(Context context, String str, String str2) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                this.bizType = str2;
                if (this.dXDataBaseHelper == null) {
                    this.dXDataBaseHelper = new DXDataBaseHelper(context, str, str2);
                }
            }
        }
    }

    private boolean reinitialization() {
        if (this.dXDataBaseHelper == null) {
            init(DinamicXEngine.getApplicationContext(), "dinamicx", this.bizType);
        }
        if (this.dXDataBaseHelper != null) {
            return true;
        }
        trackError(DXMonitorConstant.DX_MONITOR_DB_OPEN, DXError.DX_DB_NULL, "dXDataBaseHelper == null");
        return false;
    }

    public void dropTable() {
        if (reinitialization()) {
            this.dXDataBaseHelper.dropTable();
        }
    }

    public int getDbSize() {
        if (reinitialization()) {
            return this.dXDataBaseHelper.getDbSize();
        }
        return 0;
    }

    public void insertTemplateItem(String str, DXTemplateItem dXTemplateItem) {
        long jNanoTime = System.nanoTime();
        if (reinitialization()) {
            this.dXDataBaseHelper.store(str, dXTemplateItem);
        }
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_STORE, str, dXTemplateItem, System.nanoTime() - jNanoTime);
    }

    public void insertTemplateItems(String str, List<DXTemplateItem> list) {
        long jNanoTime = System.nanoTime();
        if (reinitialization()) {
            this.dXDataBaseHelper.store(str, list);
        }
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_STORE, str, null, System.nanoTime() - jNanoTime);
    }

    public void closeDatabase() {
        if (reinitialization()) {
            this.dXDataBaseHelper.closeDatabase();
        }
    }

    public void release() {
        this.dXDataBaseHelper = null;
    }

    public void deleteTemplateItem(String str, DXTemplateItem dXTemplateItem) {
        long jNanoTime = System.nanoTime();
        if (reinitialization()) {
            this.dXDataBaseHelper.delete(str, dXTemplateItem);
        }
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_DELETE, str, dXTemplateItem, System.nanoTime() - jNanoTime);
    }

    public boolean deleteTemplateItems(String str, List<DXTemplateItem> list) {
        long jNanoTime = System.nanoTime();
        boolean zDelete = reinitialization() ? this.dXDataBaseHelper.delete(str, list) : false;
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_DELETE, str, null, System.nanoTime() - jNanoTime);
        return zDelete;
    }

    public void deleteAll() {
        long jNanoTime = System.nanoTime();
        if (reinitialization()) {
            this.dXDataBaseHelper.deleteAll();
        }
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_DELETE_ALL, DEFAULT_BIZ_TYPE, null, System.nanoTime() - jNanoTime);
    }

    public LinkedList<DXTemplateItem> queryTemplates(String str, DXTemplateItem dXTemplateItem) {
        long jNanoTime = System.nanoTime();
        if (reinitialization()) {
            return this.dXDataBaseHelper.query(str, dXTemplateItem);
        }
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_QUERY, str, dXTemplateItem, System.nanoTime() - jNanoTime);
        return null;
    }

    public boolean queryTemplatesExist(String str, DXTemplateItem dXTemplateItem) {
        if (reinitialization()) {
            return this.dXDataBaseHelper.queryTemplateExist(str, dXTemplateItem);
        }
        return false;
    }

    public LinkedList<DXTemplateItem> queryWithDirtyColumn(String str, DXTemplateItem dXTemplateItem) {
        long jNanoTime = System.nanoTime();
        if (reinitialization()) {
            return this.dXDataBaseHelper.queryWithDirtyColumn(str, dXTemplateItem);
        }
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_QUERY, str, dXTemplateItem, System.nanoTime() - jNanoTime);
        return null;
    }

    public boolean updateTemplatesDirty(String str, List<DXTemplateItem> list) {
        long jNanoTime = System.nanoTime();
        boolean zUpdateTemplatesDirty = reinitialization() ? this.dXDataBaseHelper.updateTemplatesDirty(str, list) : false;
        trackerPerform(DXMonitorConstant.DX_MONITOR_DB_UPDATE, str, null, System.nanoTime() - jNanoTime);
        return zUpdateTemplatesDirty;
    }

    public static class DXTemplateDBManagerHolder {
        private static final DXTemplateDBManager instance = new DXTemplateDBManager();

        private DXTemplateDBManagerHolder() {
        }
    }

    private void trackerPerform(String str, String str2, DXTemplateItem dXTemplateItem, long j) {
        DXAppMonitor.trackerPerform(2, str2, DXMonitorConstant.DX_MONITOR_DB, str, dXTemplateItem, null, j, true);
    }

    private void trackError(String str, int i, String str2) {
        DXError dXError = new DXError(this.bizType);
        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_DB, str, i);
        dXErrorInfo.reason = str2;
        ArrayList arrayList = new ArrayList();
        dXError.dxErrorInfoList = arrayList;
        arrayList.add(dXErrorInfo);
        DXAppMonitor.trackerError(dXError);
    }
}
