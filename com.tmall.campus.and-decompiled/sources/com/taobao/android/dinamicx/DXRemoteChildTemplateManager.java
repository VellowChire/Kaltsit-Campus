package com.taobao.android.dinamicx;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.model.DXJSONObjectForVM;
import com.taobao.android.dinamicx.notification.DXNotificationCenter;
import com.taobao.android.dinamicx.notification.DXTemplateUpdateRequest;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class DXRemoteChildTemplateManager {
    private static final String TAG = "DXRemoteChildTemplateManager";
    public static final ThreadLocal<Boolean> needNotifyMap = new ThreadLocal<Boolean>() { // from class: com.taobao.android.dinamicx.DXRemoteChildTemplateManager.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        @Nullable
        public Boolean initialValue() {
            return Boolean.FALSE;
        }
    };

    public boolean loadRemoteTemplate(final DXTemplateItem dXTemplateItem, final DXRuntimeContext dXRuntimeContext, final DXTemplateWidgetNode dXTemplateWidgetNode, final DXTemplateManager dXTemplateManager, final int i) {
        boolean zNeedChildThread = needChildThread();
        if (dXTemplateItem == null) {
            return false;
        }
        if (zNeedChildThread) {
            DXRunnableManager.runOnWorkThread(new Runnable() { // from class: com.taobao.android.dinamicx.DXRemoteChildTemplateManager.2
                @Override // java.lang.Runnable
                public void run() {
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78472d("DXRemoteChildLoadTask", "开始在子线程处理的remote模版" + dXTemplateItem.getIdentifier() + " threadId " + Thread.currentThread().getName());
                    }
                    DXRemoteChildTemplateManager.this.runTask(dXTemplateManager, dXTemplateItem, dXRuntimeContext, dXTemplateWidgetNode, i);
                    DXLog.m78472d("DXRemoteChildLoadTask", "处理完所有的remote模版，准备回调");
                    ThreadLocal<Boolean> threadLocal = DXRemoteChildTemplateManager.needNotifyMap;
                    if (threadLocal.get().booleanValue()) {
                        DXLog.m78471d("通知外层进行刷新");
                        threadLocal.set(Boolean.FALSE);
                        DXRemoteChildTemplateManager.this.postNotify(dXRuntimeContext);
                        return;
                    }
                    DXLog.m78471d("不需要通知外层进行刷新");
                }
            });
            return true;
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78472d("DXRemoteChildLoadTask", "开始在当前线程处理的remote模版" + dXTemplateItem.getIdentifier());
        }
        runTask(dXTemplateManager, dXTemplateItem, dXRuntimeContext, dXTemplateWidgetNode, i);
        return true;
    }

    public boolean downLoadRemoteTemplate(DXTemplateItem dXTemplateItem, DXRuntimeContext dXRuntimeContext, DXTemplateWidgetNode dXTemplateWidgetNode, DXTemplateManager dXTemplateManager) {
        if (dXTemplateManager != null && dXTemplateItem != null) {
            ArrayList arrayList = new ArrayList();
            dXTemplateItem.setTemplateType(1);
            arrayList.add(dXTemplateItem);
            if (DinamicXEngine.isDebug()) {
                DXLog.m78471d("DXRemoteChildTemplateManager 准备下载模版 " + dXTemplateItem.getIdentifier());
            }
            if (dXRuntimeContext != null) {
                dXTemplateManager.downloadTemplates(arrayList, dXRuntimeContext.getBizType());
            } else {
                dXTemplateManager.downloadTemplates(arrayList, "DinamicX");
            }
        }
        return false;
    }

    public DXWidgetNode runTask(final DXTemplateManager dXTemplateManager, DXTemplateItem dXTemplateItem, final DXRuntimeContext dXRuntimeContext, final DXTemplateWidgetNode dXTemplateWidgetNode, final int i) {
        DXTemplateItem dXTemplateItemFetchTemplate = dXTemplateManager.fetchTemplate(dXTemplateItem);
        if (dXTemplateItemFetchTemplate != null && dXTemplateItemFetchTemplate.getIdentifier().equals(dXTemplateItem.getIdentifier())) {
            createAndBindTree(dXTemplateManager, dXTemplateItemFetchTemplate, dXRuntimeContext, dXTemplateWidgetNode, i);
            if (DinamicXEngine.isDebug()) {
                DXLog.m78472d(TAG, "模版" + dXTemplateItemFetchTemplate.getIdentifier() + "已经存在，直接构建构建完成");
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(dXTemplateItem);
        if (DinamicXEngine.isDebug()) {
            DXLog.m78472d(TAG, "模版" + dXTemplateItem.getIdentifier() + "不存在，开始下载");
        }
        dXTemplateManager.downloadTemplates(arrayList, dXRuntimeContext == null ? "DinamicX" : dXRuntimeContext.getBizType(), new IDXDownloadCallback() { // from class: com.taobao.android.dinamicx.DXRemoteChildTemplateManager.3
            @Override // com.taobao.android.dinamicx.IDXDownloadCallback
            public void callback(DXTemplateItem dXTemplateItem2) {
                DXTemplateItem dXTemplateItemFetchTemplate2 = dXTemplateManager.fetchTemplate(dXTemplateItem2);
                if (DinamicXEngine.isDebug()) {
                    DXLog.m78472d(DXRemoteChildTemplateManager.TAG, "模版" + dXTemplateItemFetchTemplate2.getIdentifier() + "下载完成，开始构建  thread " + Thread.currentThread().getName());
                }
                if (dXTemplateItemFetchTemplate2.getIdentifier().equals(dXTemplateItem2.getIdentifier())) {
                    DXRemoteChildTemplateManager.needNotifyMap.set(Boolean.TRUE);
                    DXRemoteChildTemplateManager.this.createAndBindTree(dXTemplateManager, dXTemplateItemFetchTemplate2, dXRuntimeContext, dXTemplateWidgetNode, i);
                }
            }
        }, false);
        return null;
    }

    public DXWidgetNode createExpandWtSync(DXTemplateItem dXTemplateItem, DXRuntimeContext dXRuntimeContext, DXTemplateManager dXTemplateManager, int i) {
        if (dXTemplateManager == null || dXTemplateItem == null || dXRuntimeContext == null) {
            return null;
        }
        DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(null);
        if (dXRuntimeContext.getSubData() instanceof JSONObject) {
            dXRuntimeContextCloneWithWidgetNode.setData((JSONObject) dXRuntimeContext.getSubData());
        } else if (dXRuntimeContext.supportDataProxy() && (dXRuntimeContext.getSubData() instanceof Object)) {
            DXJSONObjectForVM dXJSONObjectForVM = new DXJSONObjectForVM();
            dXJSONObjectForVM.setData(dXRuntimeContext.getSubData());
            dXRuntimeContextCloneWithWidgetNode.setData(dXJSONObjectForVM);
        }
        dXRuntimeContextCloneWithWidgetNode.setDxTemplateItem(dXTemplateItem);
        DXWidgetNode templateWT = dXTemplateManager.getTemplateWT(dXRuntimeContextCloneWithWidgetNode);
        if (templateWT == null) {
            DXRemoteLog.remoteLoge("DXRemoteChildTemplateManager createExpandWtSync manager.getTemplateWT(cloneRtx) == null");
            return null;
        }
        if (templateWT.getDXRuntimeContext() != null && templateWT.getDXRuntimeContext().hasError()) {
            dXRuntimeContextCloneWithWidgetNode.dxError.dxErrorInfoList.addAll(templateWT.getDXRuntimeContext().dxError.dxErrorInfoList);
        }
        DXWidgetNode dXWidgetNodeDeepClone = templateWT.deepClone(dXRuntimeContextCloneWithWidgetNode);
        if (i == 1) {
            bindSourceWt(dXWidgetNodeDeepClone);
        }
        return dXWidgetNodeDeepClone;
    }

    private void bindSourceWt(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode != null) {
            dXWidgetNode.setSourceWidget(dXWidgetNode);
        }
        if (!(dXWidgetNode instanceof DXLayout) || dXWidgetNode.getChildrenCount() <= 0) {
            return;
        }
        if (DXConfigCenter.isOpenDiffRateFix()) {
            if (dXWidgetNode.isV4Node()) {
                if (dXWidgetNode.getDxv4Properties().getDynamicPropertyMap() != null && dXWidgetNode.getDxv4Properties().getDynamicPropertyMap().indexOfKey(4399723831998020670L) > -1) {
                    return;
                }
            } else if (dXWidgetNode.getDataParsersExprNode() != null && dXWidgetNode.getDataParsersExprNode().indexOfKey(4399723831998020670L) > -1) {
                return;
            }
        }
        Iterator<DXWidgetNode> it = ((DXLayout) dXWidgetNode).getChildren().iterator();
        while (it.hasNext()) {
            bindSourceWt(it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean createAndBindTree(DXTemplateManager dXTemplateManager, DXTemplateItem dXTemplateItem, DXRuntimeContext dXRuntimeContext, DXTemplateWidgetNode dXTemplateWidgetNode, int i) {
        DXWidgetNode dXWidgetNodeCreateExpandWtSync = createExpandWtSync(dXTemplateItem, dXRuntimeContext, dXTemplateManager, i);
        if (dXWidgetNodeCreateExpandWtSync != null && dXTemplateWidgetNode != null) {
            dXTemplateWidgetNode.addChild(dXWidgetNodeCreateExpandWtSync, false);
            dXTemplateWidgetNode.setData(dXWidgetNodeCreateExpandWtSync.getDXRuntimeContext().getData());
            new DXWidgetNodeParser().parseWT(dXWidgetNodeCreateExpandWtSync, null);
            return true;
        }
        DXRemoteLog.remoteLoge("createAndBindTree 失败");
        return false;
    }

    public DXTemplateItem fetchTemplateItem(DXTemplateManager dXTemplateManager, DXTemplateItem dXTemplateItem) {
        if (dXTemplateItem == null) {
            return null;
        }
        return dXTemplateManager.fetchTemplate(dXTemplateItem);
    }

    public boolean isTemplateExist(DXTemplateItem dXTemplateItem, DXTemplateItem dXTemplateItem2) {
        return dXTemplateItem != null && dXTemplateItem2 != null && dXTemplateItem.version == dXTemplateItem2.version && dXTemplateItem.name.equals(dXTemplateItem2.name);
    }

    public DXTemplateManager getTemplateManger(DXRuntimeContext dXRuntimeContext) {
        if (dXRuntimeContext == null || dXRuntimeContext.getEngineContext() == null || dXRuntimeContext.getEngineContext().getEngine() == null) {
            return null;
        }
        return dXRuntimeContext.getEngineContext().getEngine().getDxTemplateManager();
    }

    private boolean needChildThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postNotify(DXRuntimeContext dXRuntimeContext) {
        DXNotificationCenter dXNotificationCenter = dXRuntimeContext.getEngineContext().getEngine().dxNotificationCenter;
        if (dXNotificationCenter != null) {
            DXTemplateUpdateRequest dXTemplateUpdateRequest = new DXTemplateUpdateRequest();
            dXTemplateUpdateRequest.item = dXRuntimeContext.getDxTemplateItem();
            dXTemplateUpdateRequest.dxUserContext = dXRuntimeContext.getDxUserContext();
            dXTemplateUpdateRequest.data = dXRuntimeContext.getData();
            dXTemplateUpdateRequest.reason = 1004;
            dXNotificationCenter.postNotification(dXTemplateUpdateRequest);
        }
    }
}
