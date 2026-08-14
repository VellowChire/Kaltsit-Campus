package com.taobao.android.dinamicx.template.loader;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXGlobalCenter;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.DXTemplateInfoManager;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx_smooth_butter.load.DXButterBinaryLoader;
import com.taobao.android.dxv4common.v4protocol.IDXBinaryLoader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXPackageManager {
    private IDXBinaryLoader binaryLoader;
    private IDXBinaryLoader binaryLoaderV4;
    private IDXBinaryLoader butterBinaryLoader;
    private Map<String, ILoader> loaders = new HashMap();

    public DXPackageManager(boolean z) {
        try {
            this.binaryLoaderV4 = DXGlobalCenter.getIdxv4Protocol().getIdxBinaryLoader().create();
        } catch (Exception unused) {
        }
        if (z) {
            this.butterBinaryLoader = new DXButterBinaryLoader();
        }
        this.binaryLoader = new DXBinaryLoader();
    }

    private void registerLoader(String str, ILoader iLoader) {
        if (this.loaders.containsKey(str)) {
            return;
        }
        this.loaders.put(str, iLoader);
    }

    private DXWidgetNode loadNew(DXTemplateItem dXTemplateItem, DXRuntimeContext dXRuntimeContext, Context context) {
        DXTraceUtil.beginSection("loadBytes");
        byte[] bArrLoadBytes = loadBytes(dXTemplateItem, dXRuntimeContext);
        if (bArrLoadBytes == null) {
            DXRemoteLog.remoteLoge(" loadNew bytes == null");
            return null;
        }
        DXTraceUtil.endSection();
        DXTraceUtil.beginSection("createTree");
        DXWidgetNode dXWidgetNodeCreateTree = createTree(bArrLoadBytes, dXRuntimeContext, dXTemplateItem, context);
        DXTraceUtil.endSection();
        return dXWidgetNodeCreateTree;
    }

    private DXWidgetNode load(DXTemplateItem dXTemplateItem, String str, Map<String, String> map, DXRuntimeContext dXRuntimeContext, Context context) {
        List<DXError.DXErrorInfo> list;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        byte[] bArrLoad = DXFileManager.getInstance().load(str, dXRuntimeContext);
        if (bArrLoad == null || bArrLoad.length == 0) {
            if (dXRuntimeContext != null && dXRuntimeContext.getDxError() != null && (list = dXRuntimeContext.getDxError().dxErrorInfoList) != null) {
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_TEMPLATE, DXMonitorConstant.DX_MONITOR_TEMPLATE_READ, DXError.DX_TEMPLATE_LOAD_ERROR);
                if (bArrLoad == null) {
                    dXErrorInfo.reason = "DXPackageManager load  bytes == null";
                } else {
                    dXErrorInfo.reason = "DXPackageManager load  bytes.len == 0";
                }
                list.add(dXErrorInfo);
            }
            DXTemplateInfoManager.getInstance().removeTemplate(dXRuntimeContext.getBizType(), dXTemplateItem);
            return null;
        }
        DXWidgetNode dXWidgetNodeLoadFromBuffer = this.binaryLoader.loadFromBuffer(bArrLoad, dXRuntimeContext, context, true);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (this.loaders.containsKey(entry.getKey())) {
                    this.loaders.get(entry.getKey()).load(dXTemplateItem, DXFileManager.getInstance(), entry.getValue());
                }
            }
        }
        return dXWidgetNodeLoadFromBuffer;
    }

    public byte[] loadBytes(DXTemplateItem dXTemplateItem, DXRuntimeContext dXRuntimeContext) {
        List<DXError.DXErrorInfo> list;
        String str = dXTemplateItem.packageInfo.mainFilePath;
        if (TextUtils.isEmpty(str)) {
            DXRemoteLog.remoteLoge("loadBytes TextUtils.isEmpty(mainBinaryPath)");
            return null;
        }
        byte[] bArrLoad = DXFileManager.getInstance().load(str, dXRuntimeContext);
        if (bArrLoad != null && bArrLoad.length != 0) {
            return bArrLoad;
        }
        if (dXRuntimeContext != null && dXRuntimeContext.getDxError() != null && (list = dXRuntimeContext.getDxError().dxErrorInfoList) != null) {
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_TEMPLATE, DXMonitorConstant.DX_MONITOR_TEMPLATE_READ, DXError.DX_TEMPLATE_LOAD_ERROR);
            if (bArrLoad == null) {
                dXErrorInfo.reason = "DXPackageManager load  bytes == null " + str;
            } else {
                dXErrorInfo.reason = "DXPackageManager load  bytes.len == 0 " + str;
            }
            list.add(dXErrorInfo);
            DXRemoteLog.remoteLoge(dXErrorInfo.reason);
        }
        DXTemplateInfoManager.getInstance().removeTemplate(dXRuntimeContext.getBizType(), dXTemplateItem);
        DXRemoteLog.remoteLoge("removeTemplate " + dXTemplateItem.getIdentifier());
        return null;
    }

    public DXWidgetNode createTree(byte[] bArr, DXRuntimeContext dXRuntimeContext, DXTemplateItem dXTemplateItem, Context context) {
        DXWidgetNode dXWidgetNodeLoadFromBuffer;
        if (bArr == null || bArr.length == 0) {
            DXRemoteLog.remoteLoge(" createTree  bytes == null || bytes.length == 0");
            return null;
        }
        Map<String, String> map = dXTemplateItem.packageInfo.subFilePathDict;
        boolean z = false;
        if (DXConfigCenter.removeWhenFileIsInvalid()) {
            if (bArr.length < 5) {
                DXTemplateInfoManager.removeWhenFileIsInvalid(dXRuntimeContext.getBizType(), dXTemplateItem, "createTree  bytes.length < 5");
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70045));
                return null;
            }
            if (!"ALIDX".equals(new String(bArr, 0, 5))) {
                DXTemplateInfoManager.removeWhenFileIsInvalid(dXRuntimeContext.getBizType(), dXTemplateItem, "createTree  !FILE_START_TAG.equals(tag)");
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_ERROR_70046));
                return null;
            }
        }
        byte b = bArr[5];
        if (b == 3) {
            if (dXRuntimeContext != null && dXRuntimeContext.isEnableButter(dXRuntimeContext.getBizType())) {
                dXWidgetNodeLoadFromBuffer = this.butterBinaryLoader.loadFromBuffer(bArr, dXRuntimeContext, context, true);
            } else {
                dXWidgetNodeLoadFromBuffer = this.binaryLoader.loadFromBuffer(bArr, dXRuntimeContext, context, true);
            }
        } else {
            dXWidgetNodeLoadFromBuffer = b == 4 ? this.binaryLoaderV4.loadFromBuffer(bArr, dXRuntimeContext, context, true) : null;
        }
        if (dXWidgetNodeLoadFromBuffer == null) {
            DXRemoteLog.remoteLoge("createTree widgetTree == null!");
            return null;
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().contains("language")) {
                    z = true;
                }
                if (this.loaders.containsKey(entry.getKey())) {
                    this.loaders.get(entry.getKey()).load(dXTemplateItem, DXFileManager.getInstance(), entry.getValue());
                }
            }
            if (z) {
                DXLanguageLoader.asyncLoadData(dXWidgetNodeLoadFromBuffer);
            }
        }
        return dXWidgetNodeLoadFromBuffer;
    }

    public DXWidgetNode load(DXTemplateItem dXTemplateItem, DXRuntimeContext dXRuntimeContext, Context context) {
        return loadNew(dXTemplateItem, dXRuntimeContext, context);
    }
}
