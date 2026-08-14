package com.taobao.android;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.alibaba.analytics.core.config.UTTPKItem;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTPageStatus;
import com.p1580ut.mini.UTTracker;
import com.taobao.statistic.EnumC20870CT;
import com.taobao.statistic.TBS$Adv;
import com.taobao.statistic.TBS$Ext;
import com.taobao.statistic.TBS$Page;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
public class AliUserTrackerImp implements AliUserTrackerInterface {
    private static final AliUserTrackerImp sInstance = new AliUserTrackerImp();
    private final UTTracker mUTTracker = UTAnalytics.getInstance().getDefaultTracker();

    public static AliUserTrackerImp getInstance() {
        return sInstance;
    }

    @Deprecated
    public void adv_keepKvs(String pageKey, String... keys) {
        TBS$Adv.keepKvs(pageKey, keys);
    }

    @Deprecated
    public void adv_unKeepKvs(String pageKey, String... keys) {
        TBS$Adv.unKeepKvs(pageKey, keys);
    }

    @Deprecated
    public void adv_putKvs(String key, Object value) {
        TBS$Adv.putKvs(key, value);
    }

    @Deprecated
    public void adv_destroy(String pageKey, String... kvs) {
        TBS$Adv.destroy(pageKey, kvs);
    }

    @Deprecated
    public void adv_enterWithPageName(String pageKey, String pageName, String... kvs) {
        TBS$Adv.enterWithPageName(pageKey, pageName, kvs);
    }

    @Deprecated
    public void adv_enter(String pageKey, String... kvs) {
        TBS$Adv.enter(pageKey, kvs);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void adv_ctrlClicked(String pageName, AliUserTrackerCT ct, String controlName, String... kvs) {
        TBS$Adv.ctrlClicked(pageName, getCt(ct), controlName, kvs);
    }

    public void adv_ctrlClicked(AliUserTrackerCT ct, String controlName, String... kvs) {
        TBS$Adv.ctrlClicked(getCt(ct), controlName, kvs);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void adv_ctrlClickedOnPage(String pageKey, AliUserTrackerCT ct, String controlName, String... kvs) {
        TBS$Adv.ctrlClickedOnPage(pageKey, getCt(ct), controlName, kvs);
    }

    public void adv_ctrlLongClicked(String pageName, AliUserTrackerCT ct, String controlName, String... kvs) {
        TBS$Adv.ctrlLongClicked(pageName, getCt(ct), controlName, kvs);
    }

    public void adv_ctrlLongClicked(AliUserTrackerCT ct, String controlName, String... kvs) {
        TBS$Adv.ctrlLongClicked(getCt(ct), controlName, kvs);
    }

    public void adv_ctrlLongClickedOnPage(String pageKey, AliUserTrackerCT ct, String controlName, String... kvs) {
        TBS$Adv.ctrlLongClickedOnPage(pageKey, getCt(ct), controlName, kvs);
    }

    public void adv_itemSelected(String pageName, AliUserTrackerCT ct, String controlName, int selectedIndex, String... kvs) {
        TBS$Adv.itemSelected(pageName, getCt(ct), controlName, selectedIndex, kvs);
    }

    public void adv_itemSelected(AliUserTrackerCT ct, String controlName, int selectedIndex, String... kvs) {
        TBS$Adv.itemSelected(getCt(ct), controlName, selectedIndex, kvs);
    }

    public void adv_itemSelectedOnPage(String pageKey, AliUserTrackerCT ct, String controlName, int selectedIndex, String... kvs) {
        TBS$Adv.itemSelectedOnPage(pageKey, getCt(ct), controlName, selectedIndex, kvs);
    }

    public void adv_ctrlClicked(String pageName, AliUserTrackerCT ct, String controlName) {
        TBS$Adv.ctrlClicked(pageName, getCt(ct), controlName);
    }

    public void adv_ctrlClickedOnPage(String pageKey, AliUserTrackerCT ct, String controlName) {
        TBS$Adv.ctrlClickedOnPage(pageKey, getCt(ct), controlName);
    }

    public void adv_ctrlLongClicked(String pageName, AliUserTrackerCT ct, String controlName) {
        TBS$Adv.ctrlLongClicked(pageName, getCt(ct), controlName);
    }

    public void adv_ctrlLongClickedOnPage(String pageKey, AliUserTrackerCT ct, String controlName) {
        TBS$Adv.ctrlLongClickedOnPage(pageKey, getCt(ct), controlName);
    }

    public void adv_itemSelected(String pageName, AliUserTrackerCT ct, String controlName, int selectedIndex) {
        TBS$Adv.itemSelected(pageName, getCt(ct), controlName, selectedIndex);
    }

    public void adv_itemSelectedOnPage(String pageKey, AliUserTrackerCT ct, String controlName, int selectedIndex) {
        TBS$Adv.itemSelectedOnPage(pageKey, getCt(ct), controlName, selectedIndex);
    }

    @Deprecated
    public void adv_easyTraceEnter(String pPageName, boolean isActivity, String... kvs) {
        TBS$Adv.easyTraceEnter(pPageName, isActivity, kvs);
    }

    @Deprecated
    public void adv_easyTraceLeave(String pageName, boolean isActivity, String... kvs) {
        TBS$Adv.easyTraceLeave(pageName, isActivity, kvs);
    }

    @Deprecated
    public void adv_easyTraceInternalCtrlClick(String pageName, String pCtrlName, String... kvs) {
        TBS$Adv.easyTraceInternalCtrlClick(pageName, pCtrlName, kvs);
    }

    @Deprecated
    public void adv_leave(String pageKey, String... kvs) {
        TBS$Adv.leave(pageKey, kvs);
    }

    @Deprecated
    public void adv_turnOffLogFriendly() {
        TBS$Adv.turnOffLogFriendly();
    }

    @Deprecated
    public void adv_onCaughException(Throwable ex) {
        TBS$Adv.onCaughException(ex);
    }

    @Deprecated
    public void enter(String pageKey) {
        TBS$Page.enter(pageKey);
    }

    @Deprecated
    public void leave(String pageKey) {
        TBS$Page.leave(pageKey);
    }

    @Deprecated
    public void destroy(String pageKey) {
        TBS$Page.destroy(pageKey);
    }

    @Deprecated
    public void create(String className, String page) {
        TBS$Page.create(className, page);
    }

    @Deprecated
    public void enterWithPageName(String pageKey, String pageName) {
        TBS$Page.enterWithPageName(pageKey, pageName);
    }

    @Deprecated
    public void updatePageName(String pageKey, String newPageName) {
        TBS$Page.updatePageName(pageKey, newPageName);
    }

    @Deprecated
    public void create(String pageName) {
        TBS$Page.create(pageName);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void ctrlClicked(AliUserTrackerCT ct, String controlName) {
        TBS$Page.ctrlClicked(getCt(ct), controlName);
    }

    private static EnumC20870CT getCt(AliUserTrackerCT ct) {
        return EnumC20870CT.valueOf(ct.toString());
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void buttonClicked(String controlName) {
        TBS$Page.buttonClicked(controlName);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void ctrlLongClicked(AliUserTrackerCT ct, String controlName) {
        TBS$Page.ctrlLongClicked(getCt(ct), controlName);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void itemSelected(AliUserTrackerCT ct, String controlName, int selectedIndex) {
        TBS$Page.itemSelected(getCt(ct), controlName, selectedIndex);
    }

    @Deprecated
    public void goBack() {
        TBS$Page.goBack();
    }

    @Deprecated
    public void updatePageProperties(String pPageKey, Properties properties) {
        TBS$Page.updatePageProperties(pPageKey, properties);
    }

    public void setGlobalProperty(String aKey, String aValue) {
        this.mUTTracker.setGlobalProperty(aKey, aValue);
    }

    public String getGlobalProperty(String aKey) {
        return this.mUTTracker.getGlobalProperty(aKey);
    }

    public void removeGlobalProperty(String aKey) {
        this.mUTTracker.removeGlobalProperty(aKey);
    }

    public void send(Map<String, String> aLogMap) {
        this.mUTTracker.send(aLogMap);
    }

    public void pageAppear(Object aPageObject) {
        this.mUTTracker.pageAppear(aPageObject);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void pageAppear(Object aPageObject, String aCustomPageName) {
        this.mUTTracker.pageAppear(aPageObject, aCustomPageName);
    }

    public void pageAppearDonotSkip(Object aPageObject) {
        this.mUTTracker.pageAppearDonotSkip(aPageObject);
    }

    public void pageAppearDonotSkip(Object aPageObject, String aCustomPageName) {
        this.mUTTracker.pageAppearDonotSkip(aPageObject, aCustomPageName);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void pageDisAppear(Object aPageObject) {
        this.mUTTracker.pageDisAppear(aPageObject);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void updateNextPageProperties(Map<String, String> aProperties) {
        this.mUTTracker.updateNextPageProperties(aProperties);
    }

    public void updateNextPageUtparam(String aPageUtparam) {
        this.mUTTracker.updateNextPageUtparam(aPageUtparam);
    }

    public void setPageStatusCode(Object aPageObject, int aPageStatusCode) {
        this.mUTTracker.setPageStatusCode(aPageObject, aPageStatusCode);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void updatePageName(Object aPageObject, String aPageName) {
        this.mUTTracker.updatePageName(aPageObject, aPageName);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void updatePageProperties(Object aPageObject, Map<String, String> aProperties) {
        this.mUTTracker.updatePageProperties(aPageObject, aProperties);
    }

    public Map<String, String> getPageProperties(Object aPageObject) {
        return this.mUTTracker.getPageProperties(aPageObject);
    }

    public void updatePageUtparam(Object aPageObject, String aPageUtparam) {
        this.mUTTracker.updatePageUtparam(aPageObject, aPageUtparam);
    }

    public void updatePageStatus(Object aPageObject, UTPageStatus aPageStatus) {
        this.mUTTracker.updatePageStatus(aPageObject, aPageStatus);
    }

    public void skipPageBack(Activity aPageObject) {
        this.mUTTracker.skipPageBack(aPageObject);
    }

    public void skipNextPageBack() {
        this.mUTTracker.skipNextPageBack();
    }

    public void skipPageBackForever(Activity aPageObject, boolean aSkip) {
        this.mUTTracker.skipPageBackForever(aPageObject, aSkip);
    }

    public String getPageSpmUrl(Activity aPageObject) {
        return this.mUTTracker.getPageSpmUrl(aPageObject);
    }

    public String getPageSpmPre(Activity aPageObject) {
        return this.mUTTracker.getPageSpmPre(aPageObject);
    }

    public String getPageScmPre(Activity aPageObject) {
        return this.mUTTracker.getPageScmPre(aPageObject);
    }

    public void updatePageUrl(Object aPageObject, Uri aUri) {
        this.mUTTracker.updatePageUrl(aPageObject, aUri);
    }

    public void addTPKItem(UTTPKItem aTPKItem) {
        this.mUTTracker.addTPKItem(aTPKItem);
    }

    public void addTPKCache(String tpkKey, String tpkValue) {
        this.mUTTracker.addTPKCache(tpkKey, tpkValue);
    }

    public void skipPage(Object aPageObject) {
        this.mUTTracker.skipPage(aPageObject);
    }

    public void setExposureTag(View view, String block, String viewId, Map<String, String> args) {
        this.mUTTracker.setExposureTag(view, block, viewId, args);
    }

    public void refreshExposureData() {
        this.mUTTracker.refreshExposureData();
    }

    public void refreshExposureData(String block) {
        this.mUTTracker.refreshExposureData(block);
    }

    public void refreshExposureDataByViewId(String block, String viewId) {
        this.mUTTracker.refreshExposureDataByViewId(block, viewId);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public Map<String, String> getPageAllProperties(Activity activity) {
        return this.mUTTracker.getPageAllProperties(activity);
    }

    public void commitEvent(String eventLable, Properties properties) throws IllegalAccessException, InstantiationException {
        TBS$Ext.commitEvent(eventLable, properties);
    }

    public void commitEventBegin(String eventID, Properties properties) {
        TBS$Ext.commitEventBegin(eventID, properties);
    }

    public void commitEventEnd(String eventID, Properties properties) {
        TBS$Ext.commitEventEnd(eventID, properties);
    }

    public void commitEvent(String pageName, int eventID) {
        TBS$Ext.commitEvent(pageName, eventID);
    }

    public void commitEvent(String pageName, int eventID, Object arg) {
        TBS$Ext.commitEvent(pageName, eventID, arg);
    }

    public void commitEvent(String pageName, int eventID, Object arg1, Object arg2) {
        TBS$Ext.commitEvent(pageName, eventID, arg1, arg2);
    }

    public void commitEvent(String pageName, int eventID, Object arg1, Object arg2, Object arg3) {
        TBS$Ext.commitEvent(pageName, eventID, arg1, arg2, arg3);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void commitEvent(String pageName, int eventID, Object arg1, Object arg2, Object arg3, String... kvs) {
        TBS$Ext.commitEvent(pageName, eventID, arg1, arg2, arg3, kvs);
    }

    public void commitEvent(int eventID) {
        TBS$Ext.commitEvent(eventID);
    }

    public void commitEvent(int eventID, Object arg) {
        TBS$Ext.commitEvent(eventID, arg);
    }

    public void commitEvent(int eventID, Object arg1, Object arg2) {
        TBS$Ext.commitEvent(eventID, arg1, arg2);
    }

    public void commitEvent(int eventID, Object arg1, Object arg2, Object arg3) {
        TBS$Ext.commitEvent(eventID, arg1, arg2, arg3);
    }

    @Override // com.taobao.android.AliUserTrackerInterface
    public void commitEvent(int eventID, Object arg1, Object arg2, Object arg3, String... kvs) {
        TBS$Ext.commitEvent(eventID, arg1, arg2, arg3, kvs);
    }
}
