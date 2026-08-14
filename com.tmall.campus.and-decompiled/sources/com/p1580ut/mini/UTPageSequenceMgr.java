package com.p1580ut.mini;

import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.config.UTClientConfigMgr;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.SpSetting;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
class UTPageSequenceMgr {
    private static final String SPM_SEQ = "spm_seq";
    private static final String TAG = "UTPageSequenceMgr";
    static final String UT_SEQ = "ut_seq";
    private static List<PageNode> mPageSequence = new ArrayList();
    private static int mSpmCount = 0;
    private static List<String> mSpmPageList = null;
    private static String CONFIG = "{\"spm_seq\":{\"count\":4,\"page\":[\"Page_Detail\",\"Page_MyTaobao\"]}}";
    private static String mConfig = null;
    private static boolean bInit = false;

    public static class PageNode {
        int pageId;
        String pageName;
        String spmUrl;

        private PageNode() {
            this.pageName = "";
            this.spmUrl = "-";
        }
    }

    public static void init() {
        if (bInit) {
            return;
        }
        bInit = true;
        Logger.m1865d(TAG, "init");
        TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.UTPageSequenceMgr.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    UTPageSequenceMgr.updateConfig(SpSetting.get(ClientVariables.getInstance().getContext(), UTPageSequenceMgr.UT_SEQ));
                } catch (Exception unused) {
                }
            }
        });
        UTClientConfigMgr.getInstance().registerConfigChangeListener(new UTClientConfigMgr.IConfigChangeListener() { // from class: com.ut.mini.UTPageSequenceMgr.2
            @Override // com.alibaba.analytics.core.config.UTClientConfigMgr.IConfigChangeListener
            public String getKey() {
                return UTPageSequenceMgr.UT_SEQ;
            }

            @Override // com.alibaba.analytics.core.config.UTClientConfigMgr.IConfigChangeListener
            public void onChange(String str) {
                UTPageSequenceMgr.updateConfig(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void updateConfig(String str) {
        Map map;
        if (str != null) {
            try {
                if (!str.equalsIgnoreCase(mConfig)) {
                }
            } catch (Throwable unused) {
                mSpmCount = 0;
                mSpmPageList = null;
            }
        }
        if (str != null || mConfig != null) {
            mConfig = str;
            SpSetting.put(ClientVariables.getInstance().getContext(), UT_SEQ, mConfig);
            String str2 = mConfig;
            if (str2 != null) {
                try {
                    Map map2 = (Map) JSON.parseObject(str2, Map.class);
                    if (map2 != null && map2.size() > 0 && (map = (Map) map2.get(SPM_SEQ)) != null && map.size() > 0) {
                        mSpmCount = ((Integer) map.get(MUSMonitor.MODULE_MEASURE_KEY_COUNT)).intValue();
                        mSpmPageList = (List) map.get(UTDataCollectorNodeColumn.PAGE);
                    }
                } catch (Exception e) {
                    Logger.m1867e(TAG, e, new Object[0]);
                }
            } else {
                mSpmCount = 0;
                mSpmPageList = null;
            }
        }
    }

    public static synchronized void pushNode(Object obj, Map<String, String> map) {
        List<String> list;
        if (obj == null || map == null) {
            return;
        }
        try {
            try {
                int iHashCode = obj.hashCode();
                String str = map.get(LogField.PAGE.toString());
                boolean z = map.containsKey("ut_isbk") || map.containsKey("isbf");
                String str2 = map.get("spm-url");
                if (str2 == null) {
                    str2 = "-";
                }
                if (z) {
                    int iFindNodeIndex = findNodeIndex(iHashCode, str);
                    if (iFindNodeIndex >= 0) {
                        popNode(iFindNodeIndex);
                        PageNode pageNode = mPageSequence.get(iFindNodeIndex);
                        if (pageNode != null) {
                            pageNode.pageName = str;
                            pageNode.spmUrl = str2;
                        }
                    } else {
                        Logger.m1868e(TAG, "Cannot find object", obj, "pageId", Integer.valueOf(iHashCode), "pageName", str);
                        PageNode pageNode2 = new PageNode();
                        pageNode2.pageId = iHashCode;
                        pageNode2.pageName = str;
                        pageNode2.spmUrl = str2;
                        mPageSequence.add(pageNode2);
                    }
                } else {
                    PageNode pageNode3 = new PageNode();
                    pageNode3.pageId = iHashCode;
                    pageNode3.pageName = str;
                    pageNode3.spmUrl = str2;
                    mPageSequence.add(pageNode3);
                }
                if (mSpmCount > 0 && (list = mSpmPageList) != null && list.contains(str)) {
                    HashMap map2 = new HashMap();
                    map2.put(SPM_SEQ, getSpmSeq(mSpmCount));
                    map.put(UT_SEQ, JSON.toJSONString(map2));
                }
            } catch (Exception e) {
                Logger.m1867e(TAG, e, new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void printSpmSeq() {
        ArrayList arrayList = new ArrayList();
        int size = mPageSequence.size();
        for (int i = 0; i < size; i++) {
            PageNode pageNode = mPageSequence.get(i);
            if (pageNode != null) {
                arrayList.add(pageNode.pageName + SymbolExpUtil.SYMBOL_COLON + pageNode.spmUrl);
            } else {
                arrayList.add("");
            }
        }
        Logger.m1865d(TAG, "PageSequence", JSON.toJSONString(arrayList));
    }

    private static List<String> getSpmSeq(int i) {
        ArrayList arrayList = new ArrayList();
        int size = mPageSequence.size();
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (size - 1) - i2;
            if (i3 < 0) {
                break;
            }
            PageNode pageNode = mPageSequence.get(i3);
            if (pageNode != null) {
                arrayList.add(pageNode.spmUrl);
            }
        }
        return arrayList;
    }

    private static void popNode(int i) {
        int size = mPageSequence.size();
        int i2 = size - 1;
        if (i > i2) {
            Logger.m1868e(TAG, "popIndex", Integer.valueOf(i), "maxIndex", Integer.valueOf(i2));
        } else {
            mPageSequence.subList(i + 1, size).clear();
        }
    }

    private static int findNodeIndex(int i, String str) {
        int i2 = -1;
        for (int size = mPageSequence.size() - 1; size >= 0; size--) {
            PageNode pageNode = mPageSequence.get(size);
            if (pageNode != null && i == pageNode.pageId) {
                if (i2 < 0) {
                    i2 = size;
                }
                if (compare(str, pageNode.pageName)) {
                    return size;
                }
            }
        }
        return i2;
    }

    private static boolean compare(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }
}
