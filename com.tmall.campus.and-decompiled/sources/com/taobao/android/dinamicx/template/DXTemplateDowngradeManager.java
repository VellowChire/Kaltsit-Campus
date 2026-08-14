package com.taobao.android.dinamicx.template;

import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplateDowngradeManager {
    private int downgradeMaxCount;
    private Map<String, Integer> downgradeTimesMap = new HashMap();

    public DXTemplateDowngradeManager(int i) {
        this.downgradeMaxCount = i;
    }

    public void setUpMaxDowngradeCount(int i) {
        this.downgradeMaxCount = i;
    }

    public DXTemplateItem fetchTemplate(String str, long j, DXTemplateItem dXTemplateItem) {
        if (this.downgradeMaxCount == 1) {
            return DXTemplateInfoManager.getInstance().getSelfOrPresetTemplate(str, j, dXTemplateItem);
        }
        Integer num = this.downgradeTimesMap.get(dXTemplateItem.name);
        if ((num == null ? 0 : num.intValue()) >= this.downgradeMaxCount) {
            return DXTemplateInfoManager.getInstance().getSelfOrPresetTemplate(str, j, dXTemplateItem);
        }
        return DXTemplateInfoManager.getInstance().getAvailableTemplate(str, j, dXTemplateItem);
    }

    public DXTemplateItem fetchPresetTemplate(String str, long j, DXTemplateItem dXTemplateItem) {
        return DXTemplateInfoManager.getInstance().getPresetTemplate(str, j, dXTemplateItem);
    }

    public void startStrategy(String str, long j, DXTemplateItem dXTemplateItem) {
        Integer num = this.downgradeTimesMap.get(dXTemplateItem.name);
        int iIntValue = num == null ? 0 : num.intValue();
        int iDowngradeTemplate = DXTemplateInfoManager.getInstance().downgradeTemplate(str, j, dXTemplateItem);
        if (iDowngradeTemplate == 1) {
            this.downgradeTimesMap.put(dXTemplateItem.name, Integer.valueOf(iIntValue + 1));
        } else {
            if (iDowngradeTemplate != 2) {
                return;
            }
            this.downgradeTimesMap.put(dXTemplateItem.name, Integer.valueOf(this.downgradeMaxCount));
        }
    }

    public void resetDowngradeCount(long j) {
        this.downgradeTimesMap.clear();
        DXTemplateInfoManager.getInstance().clearTemplateInfoCache(j);
    }
}
