package com.taobao.android.dinamicx_v4.loader;

import android.content.Context;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.loader.DXPackageManager;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXChildTemplateSectionLoader implements ISectionLoader {
    private static final String LOGIC = "logic";
    private static final String MAIN_DX = "main.dx";
    private static final int MAIN_DX_LENGTH = 7;
    private static final String SUB_TEMPLATES = "subTemplates";
    Map<String, DXWidgetNode> childWidgetTreeMap;
    private DXConstantSectionLoader constantSectionLoader;
    private List<DXChildTemplateInfo> dxChildTemplateInfoList = new ArrayList();
    private DXIndexSectionLoader indexSectionLoader;

    public List<DXChildTemplateInfo> getDxChildTemplateInfoList() {
        return this.dxChildTemplateInfoList;
    }

    public DXChildTemplateSectionLoader(DXIndexSectionLoader dXIndexSectionLoader, DXConstantSectionLoader dXConstantSectionLoader) {
        this.indexSectionLoader = dXIndexSectionLoader;
        this.constantSectionLoader = dXConstantSectionLoader;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        dXCodeReader.seek(this.indexSectionLoader.getChildStart());
        int i = dXCodeReader.readInt();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                DXChildTemplateInfo dXChildTemplateInfo = dXCodeReader.readByte() != 1 ? null : new DXChildTemplateInfo(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()), dXCodeReader.readLong());
                if (dXChildTemplateInfo != null) {
                    this.dxChildTemplateInfoList.add(dXChildTemplateInfo);
                }
            }
        }
        return true;
    }

    public void loadChildWidgetTree(DXRuntimeContext dXRuntimeContext, Context context) {
        List<DXChildTemplateInfo> list = this.dxChildTemplateInfoList;
        if (list == null || list.size() == 0) {
            return;
        }
        this.childWidgetTreeMap = new HashMap();
        String[] strArrSplit = dXRuntimeContext.getDxTemplateItem().packageInfo.mainFilePath.split("/subTemplates/");
        String str = strArrSplit.length > 1 ? strArrSplit[0] + "/" + SUB_TEMPLATES + "/" : dXRuntimeContext.getDxTemplateItem().packageInfo.mainFilePath.substring(0, dXRuntimeContext.getDxTemplateItem().packageInfo.mainFilePath.length() - 7) + SUB_TEMPLATES + "/";
        for (DXChildTemplateInfo dXChildTemplateInfo : this.dxChildTemplateInfoList) {
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            dXTemplateItem.name = dXChildTemplateInfo.templateName;
            dXTemplateItem.version = dXChildTemplateInfo.templateVersion;
            DXTemplatePackageInfo dXTemplatePackageInfo = new DXTemplatePackageInfo();
            dXTemplatePackageInfo.mainFilePath = str + dXTemplateItem.name + "/" + dXTemplateItem.version + "/main.dx";
            dXTemplatePackageInfo.initSubFilePathDict();
            dXTemplatePackageInfo.subFilePathDict.put(LOGIC, str + dXTemplateItem.name + "/" + dXTemplateItem.version + "/" + LOGIC);
            dXTemplateItem.packageInfo = dXTemplatePackageInfo;
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(null);
            dXRuntimeContextCloneWithWidgetNode.setDxTemplateItem(dXTemplateItem);
            DXWidgetNode dXWidgetNodeLoad = new DXPackageManager(dXRuntimeContext.getConfig().isEnableSmoothButter()).load(dXTemplateItem, dXRuntimeContextCloneWithWidgetNode, context);
            if (dXWidgetNodeLoad != null) {
                this.childWidgetTreeMap.put(getKey(dXTemplateItem), dXWidgetNodeLoad);
            } else {
                DXRemoteLog.remoteLoge("load 子模版失败" + getKey(dXTemplateItem));
                if (DinamicXEngine.isDebug()) {
                    throw new DXLoaderException("load 子模版失败" + getKey(dXTemplateItem));
                }
            }
        }
    }

    public String getKey(DXTemplateItem dXTemplateItem) {
        return dXTemplateItem.name + SymbolExpUtil.SYMBOL_COLON + dXTemplateItem.version;
    }

    public static class DXChildTemplateInfo {
        private String templateName;
        private long templateVersion;

        public DXChildTemplateInfo(String str, long j) {
            this.templateName = str;
            this.templateVersion = j;
        }
    }
}
