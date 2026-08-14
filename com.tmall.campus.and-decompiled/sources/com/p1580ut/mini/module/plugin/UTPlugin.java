package com.p1580ut.mini.module.plugin;

import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class UTPlugin {
    private boolean mIsOldPlugin = true;
    private boolean mIsSyncMessage = true;
    private List<String> mWritableKeyList = null;
    private List<String> mUtparamCntList = null;

    public abstract int[] getAttentionEventIds();

    public Map<String, String> onEventDispatch(String str, int i, String str2, String str3, String str4) {
        return null;
    }

    public String getPluginName() {
        return "";
    }

    public boolean isSyncMessage() {
        return this.mIsSyncMessage;
    }

    public void setUTPluginParam(boolean z, boolean z2, List<String> list, List<String> list2) {
        this.mIsOldPlugin = z;
        this.mIsSyncMessage = z2;
        if (list == null) {
            this.mWritableKeyList = null;
        } else {
            this.mWritableKeyList = new ArrayList(list);
        }
        if (list2 == null) {
            this.mUtparamCntList = null;
        } else {
            this.mUtparamCntList = new ArrayList(list2);
        }
    }

    public Map<String, String> onEventDispatch(String str, int i, String str2, String str3, String str4, Map<String, String> map) {
        return onEventDispatch(str, i, str2, str3, str4);
    }

    public static boolean isEventIDInRange(int[] iArr, int i) {
        if (iArr != null) {
            if (iArr[0] == -1) {
                return true;
            }
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isWritableKey(String str) {
        if (this.mIsOldPlugin) {
            return true;
        }
        List<String> list = this.mWritableKeyList;
        if (list == null) {
            return false;
        }
        if (list.contains(AtomString.ATOM__star_)) {
            return true;
        }
        return this.mWritableKeyList.contains(str);
    }

    public boolean isWritableUtparamCnt(String str) {
        if (this.mIsOldPlugin) {
            return true;
        }
        List<String> list = this.mUtparamCntList;
        if (list == null) {
            return false;
        }
        if (list.contains(AtomString.ATOM__star_)) {
            return true;
        }
        return this.mUtparamCntList.contains(str);
    }
}
