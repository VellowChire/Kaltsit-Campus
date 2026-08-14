package com.p1580ut.mini;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.config.UTClientConfigMgr;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
class RepeatExposurePageMgr {
    private static final String PAGE_ALL = "a";
    private static final String PAGE_BLACK = "b";
    private static final String PAGE_WHITE = "w";
    private static final String PAGE_WHITE_HTTP_HEAD = "http";
    private static final String REPEAT_EXPOSURE_KEY = "repeatExposure";
    private static final String SP_REPEAT_EXPOSURE_KEY = "repeatExposure";
    private static final String SP_REPEAT_EXPOSURE_NAME = "ut_repeatExposure";
    private static final String TAG = "RepeatExposurePageMgr";
    private static RepeatExposurePageMgr mInstance;
    private List<String> mRepeatExposurePageBlackList;
    private List<String> mRepeatExposurePageWhiteList;
    private boolean mAllBlack = false;
    private boolean mInit = false;
    private boolean mGetConfigFromServer = false;

    private RepeatExposurePageMgr() {
    }

    public void init() {
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.RepeatExposurePageMgr.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (RepeatExposurePageMgr.this) {
                    try {
                        if (RepeatExposurePageMgr.this.mGetConfigFromServer) {
                            return;
                        }
                        String configFromSp = RepeatExposurePageMgr.this.getConfigFromSp();
                        Logger.m1865d(RepeatExposurePageMgr.TAG, "getConfigFromSp", configFromSp);
                        RepeatExposurePageMgr.this.changeConfig(configFromSp);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        UTClientConfigMgr.getInstance().registerConfigChangeListener(new UTClientConfigMgr.IConfigChangeListener() { // from class: com.ut.mini.RepeatExposurePageMgr.2
            @Override // com.alibaba.analytics.core.config.UTClientConfigMgr.IConfigChangeListener
            public String getKey() {
                return "repeatExposure";
            }

            @Override // com.alibaba.analytics.core.config.UTClientConfigMgr.IConfigChangeListener
            public void onChange(String str) {
                synchronized (RepeatExposurePageMgr.this) {
                    RepeatExposurePageMgr.this.mGetConfigFromServer = true;
                    Logger.m1865d(RepeatExposurePageMgr.TAG, "getConfigFromServer", str);
                    RepeatExposurePageMgr.this.changeConfig(str);
                    RepeatExposurePageMgr.this.putConfigToSp(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeConfig(String str) {
        int size;
        HashMap map;
        int i = 0;
        try {
            reset();
            map = (HashMap) JSON.parseObject(str, Map.class);
            List<String> list = (List) map.get("b");
            this.mRepeatExposurePageBlackList = list;
            size = list != null ? list.size() : 0;
        } catch (Exception unused) {
        }
        try {
            this.mRepeatExposurePageWhiteList = (List) map.get("w");
            List list2 = (List) map.get("a");
            if (list2 != null && list2.size() == 1 && "b".equalsIgnoreCase((String) list2.get(0))) {
                this.mAllBlack = true;
            } else {
                this.mAllBlack = false;
            }
        } catch (Exception unused2) {
            i = size;
            reset();
            size = i;
        }
        if (size < 1 && !this.mAllBlack) {
            RepeatExposureQueueMgr.getInstance().stop();
        } else {
            RepeatExposureQueueMgr.getInstance().start();
        }
    }

    private void reset() {
        try {
            List<String> list = this.mRepeatExposurePageBlackList;
            if (list != null) {
                list.clear();
            }
            List<String> list2 = this.mRepeatExposurePageWhiteList;
            if (list2 != null) {
                list2.clear();
            }
        } catch (Exception unused) {
        }
        this.mAllBlack = false;
    }

    public static RepeatExposurePageMgr getInstance() {
        if (mInstance == null) {
            synchronized (RepeatExposurePageMgr.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new RepeatExposurePageMgr();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public boolean isRepeatExposurePage(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("http")) {
            try {
                List<String> list = this.mRepeatExposurePageBlackList;
                if (list != null && list.contains(str)) {
                    return true;
                }
                List<String> list2 = this.mRepeatExposurePageWhiteList;
                if (list2 != null) {
                    if (list2.contains(str)) {
                        return false;
                    }
                }
                return this.mAllBlack;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getConfigFromSp() {
        Context context = ClientVariables.getInstance().getContext();
        if (context == null) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SP_REPEAT_EXPOSURE_NAME, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString("repeatExposure", null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void putConfigToSp(String str) {
        SharedPreferences.Editor editorEdit;
        Context context = ClientVariables.getInstance().getContext();
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(SP_REPEAT_EXPOSURE_NAME, 0);
            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                return;
            }
            editorEdit.putString("repeatExposure", str);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }
}
