package com.taobao.android;

import android.app.Activity;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface AliUserTrackerInterface {
    void adv_ctrlClicked(String pageName, AliUserTrackerCT ct, String controlName, String... kvs);

    void adv_ctrlClickedOnPage(String pageKey, AliUserTrackerCT ct, String controlName, String... kvs);

    void buttonClicked(String controlName);

    void commitEvent(int eventID, Object arg1, Object arg2, Object arg3, String... kvs);

    void commitEvent(String pageName, int eventID, Object arg1, Object arg2, Object arg3, String... kvs);

    void ctrlClicked(AliUserTrackerCT ct, String controlName);

    void ctrlLongClicked(AliUserTrackerCT ct, String controlName);

    Map<String, String> getPageAllProperties(Activity activity);

    void itemSelected(AliUserTrackerCT ct, String controlName, int selectedIndex);

    void pageAppear(Object aPageObject, String aCustomPageName);

    void pageDisAppear(Object aPageObject);

    void updateNextPageProperties(Map<String, String> aProperties);

    void updatePageName(Object aPageObject, String aPageName);

    void updatePageProperties(Object aPageObject, Map<String, String> aProperties);
}
