package com.alibaba.android.ultron.vfw.template;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.ultron.vfw.convert.TemplateEntityConvert;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.event.ViewRenderErrorListener;
import com.alibaba.android.ultron.vfw.util.ConfigUtils;
import com.alibaba.android.ultron.vfw.util.UMLLUtil;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.taobao.android.dinamicx.DinamicXEngineRouter;
import com.taobao.android.dinamicx.notification.DXNotificationResult;
import com.taobao.android.dinamicx.notification.DXTemplateUpdateRequest;
import com.taobao.android.dinamicx.notification.IDXNotificationListener;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.utils.UnifyLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DinamicXTemplateProvider implements ITemplateProvider {
    public TemplateDownloadListener mDownloadListener;
    public DinamicXEngineRouter mDxEngineRouter;
    public IDXNotificationListener mNotificationListener = new IDXNotificationListener() { // from class: com.alibaba.android.ultron.vfw.template.DinamicXTemplateProvider.1
        @Override // com.taobao.android.dinamicx.notification.IDXNotificationListener
        public void onNotificationListener(DXNotificationResult dXNotificationResult) {
            int i;
            if (dXNotificationResult == null) {
                return;
            }
            try {
                List<DXTemplateUpdateRequest> list = dXNotificationResult.templateUpdateRequestList;
                if (list != null) {
                    for (DXTemplateUpdateRequest dXTemplateUpdateRequest : list) {
                        if (dXTemplateUpdateRequest != null && (i = dXTemplateUpdateRequest.reason) == 1000) {
                            DinamicXTemplateProvider dinamicXTemplateProvider = DinamicXTemplateProvider.this;
                            DXTemplateItem dXTemplateItem = dXTemplateUpdateRequest.item;
                            dinamicXTemplateProvider.componentRenderError(dXTemplateItem != null ? dXTemplateItem.name : "", "componentRenderError", String.valueOf(i));
                        }
                    }
                }
            } catch (Throwable th) {
                UnifyLog.m78505e("DinamicXTemplateProvider", "之前的注册", th.getMessage());
            }
            List<DXTemplateItem> list2 = dXNotificationResult.finishedTemplateItems;
            List<DXTemplateItem> list3 = dXNotificationResult.failedTemplateItems;
            List<DXTemplateUpdateRequest> list4 = dXNotificationResult.templateUpdateRequestList;
            if (DinamicXTemplateProvider.this.mDownloadListener != null) {
                TemplateDownloadResult templateDownloadResult = new TemplateDownloadResult();
                templateDownloadResult.finishedTemplates = TemplateEntityConvert.convertToDynamicTemplateList(list2);
                templateDownloadResult.failedTemplates = TemplateEntityConvert.convertToDynamicTemplateList(list3);
                DinamicXTemplateProvider.this.mDownloadListener.onFinished(templateDownloadResult);
            }
            if (list2 != null && list2.size() > 0 && DinamicXTemplateProvider.this.mViewEngine.getContainerRefreshType() == 2) {
                DinamicXTemplateProvider.this.updateFinishedTemplateMap(list2);
                DinamicXTemplateProvider.this.mViewEngine.rebuild(31);
            }
            if (!ConfigUtils.dxDowngrade2Preset(DinamicXTemplateProvider.this.mViewEngine.getContext()) || list4 == null || list4.size() <= 0 || !DinamicXTemplateProvider.this.updateTemplateMap(list4)) {
                return;
            }
            DinamicXTemplateProvider.this.mViewEngine.rebuild(31);
        }
    };
    public Map<String, DXTemplateItem> mTemplateMap = new HashMap();
    public ViewEngine mViewEngine;

    public DinamicXTemplateProvider(ViewEngine viewEngine) {
        this.mViewEngine = viewEngine;
        DinamicXEngineRouter dxEngine = viewEngine.getDinamicXEngineManager().getDxEngine();
        this.mDxEngineRouter = dxEngine;
        dxEngine.registerNotificationListener(this.mNotificationListener);
    }

    public final void componentRenderError(String str, String str2, String str3) {
        UnifyLog.m78505e("DinamicXTemplateProvider", "componenet render error, name: ", str, "reason", str3);
        ViewRenderErrorListener viewRenderErrorListener = (ViewRenderErrorListener) this.mViewEngine.getService(ViewRenderErrorListener.class);
        if (viewRenderErrorListener == null) {
            return;
        }
        viewRenderErrorListener.onError(str, str2, str3);
        UmbrellaTracker.commitFailureStability("componentRender", "renderError", "1.0", this.mViewEngine.getBizName(), null, null, "renderError$" + str, str2 + "_" + str3);
    }

    @Override // com.alibaba.android.ultron.vfw.template.ITemplateProvider
    public void downloadTemplates(List<DynamicTemplate> list, TemplateDownloadListener templateDownloadListener) {
        if (list == null) {
            return;
        }
        this.mDownloadListener = templateDownloadListener;
        ArrayList arrayList = new ArrayList();
        Iterator<DynamicTemplate> it = list.iterator();
        while (it.hasNext()) {
            DXTemplateItem dXTemplateItemConvertToDXTemplateItem = TemplateEntityConvert.convertToDXTemplateItem(it.next());
            if (dXTemplateItemConvertToDXTemplateItem.version > 0) {
                DXTemplateItem dXTemplateItemFetchTemplate = this.mDxEngineRouter.fetchTemplate(dXTemplateItemConvertToDXTemplateItem);
                if (dXTemplateItemFetchTemplate == null) {
                    arrayList.add(dXTemplateItemConvertToDXTemplateItem);
                } else {
                    if (dXTemplateItemConvertToDXTemplateItem.version != dXTemplateItemFetchTemplate.version) {
                        arrayList.add(dXTemplateItemConvertToDXTemplateItem);
                    }
                    synchronized (this) {
                        try {
                            if (!this.mTemplateMap.containsKey(dXTemplateItemFetchTemplate.name)) {
                                this.mTemplateMap.put(dXTemplateItemFetchTemplate.name, dXTemplateItemFetchTemplate);
                            }
                        } finally {
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            this.mDxEngineRouter.downLoadTemplates(arrayList);
        }
    }

    @Nullable
    public DXTemplateItem getDinamicTemplate(@NonNull String str) {
        return this.mTemplateMap.get(str);
    }

    public final void updateFinishedTemplateMap(List<DXTemplateItem> list) {
        UnifyLog.m78505e("DinamicXTemplateProvider", "更新下载完成模板信息");
        for (DXTemplateItem dXTemplateItem : list) {
            if (dXTemplateItem != null) {
                UnifyLog.m78505e("DinamicXTemplateProvider", "updata: name " + dXTemplateItem.name + ", version " + dXTemplateItem.version);
                this.mTemplateMap.put(dXTemplateItem.name, dXTemplateItem);
            }
        }
    }

    public final boolean updateTemplateMap(List<DXTemplateUpdateRequest> list) {
        DXTemplateItem dXTemplateItemFetchTemplate;
        UnifyLog.m78505e("DinamicXTemplateProvider", "更新需要更新的模板");
        boolean z = false;
        for (DXTemplateUpdateRequest dXTemplateUpdateRequest : list) {
            if (dXTemplateUpdateRequest != null && dXTemplateUpdateRequest.item != null) {
                UnifyLog.m78505e("DinamicXTemplateProvider", "DXTemplateUpdateRequest: " + dXTemplateUpdateRequest.toString());
                if (dXTemplateUpdateRequest.reason == 1000 && (dXTemplateItemFetchTemplate = this.mDxEngineRouter.fetchTemplate(dXTemplateUpdateRequest.item)) != null) {
                    UnifyLog.m78505e("DinamicXTemplateProvider", "重新fetch，DXTemplateItem: " + dXTemplateItemFetchTemplate.toString());
                    if (!dXTemplateItemFetchTemplate.equals(this.mTemplateMap.get(dXTemplateItemFetchTemplate.name))) {
                        this.mTemplateMap.put(dXTemplateItemFetchTemplate.name, dXTemplateItemFetchTemplate);
                        UMLLUtil.logErrorUltronTemplateDowngrade(this.mViewEngine.getBizName(), null, dXTemplateItemFetchTemplate);
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public Map<String, DXTemplateItem> getTemplateMap() {
        return this.mTemplateMap;
    }
}
