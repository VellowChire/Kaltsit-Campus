package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTGlobalPropConfigListener implements SystemConfigMgr.IKVChangeListener {
    public static UTGlobalPropConfigListener mInstance;
    public Map<String, UTGlobalPropItem> mUTGlobalPropItemMap = new HashMap();
    public List<String> mBlackEventIdList = new ArrayList();
    public List<String> mOtherBlackGlobalPropList = new ArrayList();
    public Map<String, List<String>> mBlackGlobalPropItemMap = new HashMap();

    public static UTGlobalPropConfigListener getInstance() {
        if (mInstance == null) {
            mInstance = new UTGlobalPropConfigListener();
        }
        return mInstance;
    }

    @Override // com.alibaba.analytics.core.config.SystemConfigMgr.IKVChangeListener
    public void onChange(String str, String str2) {
        try {
            parseConfig(str2);
        } catch (Exception unused) {
        }
    }

    private synchronized void parseConfig(String str) {
        Logger.m1865d("UTGlobalPropConfigListener", "parseConfig", str);
        this.mUTGlobalPropItemMap.clear();
        this.mOtherBlackGlobalPropList.clear();
        this.mBlackGlobalPropItemMap.clear();
        this.mBlackEventIdList.clear();
        if (!TextUtils.isEmpty(str)) {
            try {
                for (Map.Entry entry : ((HashMap) JSON.parseObject(str, Map.class)).entrySet()) {
                    String str2 = (String) entry.getKey();
                    if (!StringUtils.isEmpty(str2) && !checkLogField(str2)) {
                        Map map = (Map) entry.getValue();
                        if (map != null) {
                            UTGlobalPropItem uTGlobalPropItem = new UTGlobalPropItem();
                            try {
                                List<String> list = (List) map.get("eidin");
                                uTGlobalPropItem.eidin = list;
                                if (list != null) {
                                    for (String str3 : list) {
                                        if (!AtomString.ATOM__star_.equalsIgnoreCase(str3) && !this.mBlackEventIdList.contains(str3)) {
                                            this.mBlackEventIdList.add(str3);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                                uTGlobalPropItem.eidin = null;
                            }
                            try {
                                List<String> list2 = (List) map.get("eidnin");
                                uTGlobalPropItem.eidnin = list2;
                                if (list2 != null) {
                                    for (String str4 : list2) {
                                        if (!AtomString.ATOM__star_.equalsIgnoreCase(str4) && !this.mBlackEventIdList.contains(str4)) {
                                            this.mBlackEventIdList.add(str4);
                                        }
                                    }
                                }
                            } catch (Exception unused2) {
                                uTGlobalPropItem.eidnin = null;
                            }
                            List<String> list3 = uTGlobalPropItem.eidin;
                            if (list3 != null && list3.size() > 0) {
                                if (!uTGlobalPropItem.eidin.contains(AtomString.ATOM__star_)) {
                                    this.mOtherBlackGlobalPropList.add(str2);
                                }
                            } else {
                                List<String> list4 = uTGlobalPropItem.eidnin;
                                if (list4 != null && list4.size() > 0 && uTGlobalPropItem.eidnin.contains(AtomString.ATOM__star_)) {
                                    this.mOtherBlackGlobalPropList.add(str2);
                                }
                            }
                            if (uTGlobalPropItem.eidin != null || uTGlobalPropItem.eidnin != null) {
                                this.mUTGlobalPropItemMap.put(str2, uTGlobalPropItem);
                                Logger.m1865d("UTGlobalPropConfigListener", "key", str2, "globalPropItem.eidin", uTGlobalPropItem.eidin, "globalPropItem.eidnin", uTGlobalPropItem.eidnin);
                            }
                        }
                    }
                    return;
                }
            } catch (Exception e) {
                Logger.m1867e("UTGlobalPropConfigListener", e, new Object[0]);
            }
            initBlackGlobalPropItemMap();
            return;
        }
        initBlackGlobalPropItemMap();
        return;
    }

    public final void initBlackGlobalPropItemMap() {
        Map<String, UTGlobalPropItem> map = this.mUTGlobalPropItemMap;
        if (map == null || map.size() < 1) {
            Logger.m1865d("UTGlobalPropConfigListener", "mBlackGlobalPropItemMap is null");
            return;
        }
        for (String str : this.mBlackEventIdList) {
            ArrayList arrayList = new ArrayList();
            Iterator<Map.Entry<String, UTGlobalPropItem>> it = this.mUTGlobalPropItemMap.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (StringUtils.isEmpty(key) || checkLogField(key)) {
                    return;
                }
                if (!check(key, str)) {
                    arrayList.add(key);
                }
            }
            this.mBlackGlobalPropItemMap.put(str, arrayList);
        }
        this.mBlackGlobalPropItemMap.put("other", this.mOtherBlackGlobalPropList);
        Logger.m1865d("UTGlobalPropConfigListener", "mBlackGlobalPropItemMap", this.mBlackGlobalPropItemMap);
    }

    public synchronized List<String> getBlackGlobalPropList(String str) {
        if ("65501".equalsIgnoreCase(str) || "65502".equalsIgnoreCase(str) || "65503".equalsIgnoreCase(str)) {
            return null;
        }
        try {
            if (this.mBlackEventIdList.contains(str)) {
                return this.mBlackGlobalPropItemMap.get(str);
            }
            return this.mBlackGlobalPropItemMap.get("other");
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean check(String str, String str2) {
        UTGlobalPropItem uTGlobalPropItem;
        Map<String, UTGlobalPropItem> map = this.mUTGlobalPropItemMap;
        if (map == null) {
            return true;
        }
        try {
            if (!map.containsKey(str) || (uTGlobalPropItem = this.mUTGlobalPropItemMap.get(str)) == null) {
                return true;
            }
            return uTGlobalPropItem.check(str2);
        } catch (Exception unused) {
        }
        return true;
    }

    public final boolean checkLogField(String str) {
        for (LogField logField : LogField.values()) {
            if (logField.toString().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static class UTGlobalPropItem {
        public List<String> eidin;
        public List<String> eidnin;

        public UTGlobalPropItem() {
            this.eidnin = null;
            this.eidin = null;
        }

        public boolean check(String str) {
            return !checkEidnin(str) && checkEidin(str);
        }

        public final boolean checkEidnin(String str) {
            List<String> list = this.eidnin;
            if (list != null) {
                return list.contains(AtomString.ATOM__star_) || this.eidnin.contains(str);
            }
            return false;
        }

        public final boolean checkEidin(String str) {
            List<String> list = this.eidin;
            return list == null || list.contains(AtomString.ATOM__star_) || this.eidin.contains(str);
        }
    }
}
