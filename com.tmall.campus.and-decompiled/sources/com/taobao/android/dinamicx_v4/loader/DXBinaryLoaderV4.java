package com.taobao.android.dinamicx_v4.loader;

import android.content.Context;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx.widget.DXLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx_v4.loader.header_extension.DXHeaderExtensionLoader;
import com.taobao.android.dxv4common.v4protocol.IDXBinaryLoader;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DXBinaryLoaderV4 implements IDXBinaryLoader {
    DXCodeReader codeReader;
    DXAnimationSectionLoader dxAnimationSectionLoader;
    DXChildTemplateSectionLoader dxChildTemplateSectionLoader;
    DXCommandSectionLoader dxCommandSectionLoader;
    DXConstantSectionLoader dxConstantSectionLoader;
    DXExprSectionLoader dxExprSectionLoader;
    DXExtensionSectionLoader dxExtensionSectionLoader;
    DXHeaderExtensionLoader dxHeaderExtensionLoader;
    DXVariableSectionLoader dxVariableSectionLoader;
    DXUISectionLoader dxuiSectionLoader;
    DXHeaderLoader headerLoader;
    DXIndexSectionLoader indexSectionLoader;

    private void reset() {
        DXHeaderLoader dXHeaderLoader = new DXHeaderLoader();
        this.headerLoader = dXHeaderLoader;
        this.dxHeaderExtensionLoader = new DXHeaderExtensionLoader(dXHeaderLoader);
        DXIndexSectionLoader dXIndexSectionLoader = new DXIndexSectionLoader();
        this.indexSectionLoader = dXIndexSectionLoader;
        this.dxConstantSectionLoader = new DXConstantSectionLoader(dXIndexSectionLoader);
        this.dxExprSectionLoader = new DXExprSectionLoader(this.indexSectionLoader);
        this.dxVariableSectionLoader = new DXVariableSectionLoader(this.indexSectionLoader, this.dxConstantSectionLoader);
        this.dxCommandSectionLoader = new DXCommandSectionLoader(this.indexSectionLoader);
        this.dxChildTemplateSectionLoader = new DXChildTemplateSectionLoader(this.indexSectionLoader, this.dxConstantSectionLoader);
        DXAnimationSectionLoader dXAnimationSectionLoader = new DXAnimationSectionLoader(this.dxConstantSectionLoader);
        this.dxAnimationSectionLoader = dXAnimationSectionLoader;
        DXExtensionSectionLoader dXExtensionSectionLoader = new DXExtensionSectionLoader(this.headerLoader, this.indexSectionLoader, this.dxConstantSectionLoader, dXAnimationSectionLoader, this.dxHeaderExtensionLoader);
        this.dxExtensionSectionLoader = dXExtensionSectionLoader;
        this.dxuiSectionLoader = new DXUISectionLoader(this.indexSectionLoader, this.dxConstantSectionLoader, this.dxExprSectionLoader, this.dxVariableSectionLoader, this.dxCommandSectionLoader, dXExtensionSectionLoader, this.dxAnimationSectionLoader, this.dxHeaderExtensionLoader);
        this.codeReader = new DXCodeReader();
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXBinaryLoader
    public DXWidgetNode loadFromBuffer(byte[] bArr, DXRuntimeContext dXRuntimeContext, Context context, boolean z) {
        boolean zLoadByteContent = loadByteContent(bArr, dXRuntimeContext);
        this.dxChildTemplateSectionLoader.loadChildWidgetTree(dXRuntimeContext, context);
        if (!zLoadByteContent) {
            return null;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        DXWidgetNode dXWidgetNodeCreateTree = this.dxuiSectionLoader.createTree(this.codeReader, dXRuntimeContext, true, atomicBoolean);
        if (atomicBoolean.get()) {
            mountChildTemplate(dXWidgetNodeCreateTree);
        }
        if (dXWidgetNodeCreateTree == null) {
            DXRemoteLog.remoteLoge("loadFromBufferV4 null1 ");
        }
        DXRemoteLog.remoteLoge("loadFromBufferV4 null2 ");
        return dXWidgetNodeCreateTree;
    }

    public void mountChildTemplate(DXWidgetNode dXWidgetNode) {
        processChildTemplate(dXWidgetNode, dXWidgetNode);
    }

    public void processChildTemplate(DXWidgetNode dXWidgetNode, DXWidgetNode dXWidgetNode2) {
        if (dXWidgetNode2 == null) {
            return;
        }
        if (dXWidgetNode2 instanceof DXTemplateWidgetNode) {
            DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode2;
            if (dXTemplateWidgetNode.get__StorageType() == 2) {
                String str = dXTemplateWidgetNode.getName() + SymbolExpUtil.SYMBOL_COLON + dXTemplateWidgetNode.getVersion();
                Map<String, DXWidgetNode> map = this.dxChildTemplateSectionLoader.childWidgetTreeMap;
                if (map == null || map.size() <= 0) {
                    if (DinamicXEngine.isDebug()) {
                        throw new RuntimeException("取不到childTemplate " + str);
                    }
                    DXRemoteLog.remoteLoge("取不到childTemplate " + str);
                    return;
                }
                DXWidgetNode dXWidgetNode3 = this.dxChildTemplateSectionLoader.childWidgetTreeMap.get(str);
                if (dXWidgetNode3 != null) {
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78471d("取到childTemplate:" + str);
                    }
                    if (DXConfigCenter.dinamicEmbadTemplateBugfix()) {
                        if (DXABGlobalManager.isOpenOnBeforeDeepCloneOpt()) {
                            dXTemplateWidgetNode.addChild(dXWidgetNode3.deepCloneForEmbed(dXWidgetNode3.getDXRuntimeContext()), false);
                        } else {
                            dXTemplateWidgetNode.addChild(dXWidgetNode3.deepClone(dXWidgetNode3.getDXRuntimeContext()), false);
                        }
                    } else {
                        dXTemplateWidgetNode.addChild(dXWidgetNode3, false);
                    }
                }
                dXWidgetNode = dXWidgetNode3;
            } else if (dXTemplateWidgetNode.get__StorageType() == 1) {
                if (dXTemplateWidgetNode.getChildrenCount() != 1) {
                    DXRemoteLog.remoteLoge("内联的子模版有问题，其getChildrenCount() != 1");
                } else {
                    DXWidgetNode childAt = dXTemplateWidgetNode.getChildAt(0);
                    childAt.setDxEventChains(dXWidgetNode.getDxEventChains());
                    childAt.setAnimation(dXWidgetNode.getAnimation());
                    childAt.setDxExprBytes(dXWidgetNode.getDxExprBytes());
                    if (childAt.isV4Node() && dXWidgetNode.isV4Node()) {
                        childAt.getDxv4Properties().setVariableNameMap(dXWidgetNode.getDxv4Properties().getVariableNameMap());
                        childAt.getDxv4Properties().setLogicData(dXWidgetNode.getDxv4Properties().getLogicData());
                        childAt.getDxv4Properties().setDxNativeLogicEngine(dXWidgetNode.getDxv4Properties().getDxNativeLogicEngine());
                    }
                    dXWidgetNode = childAt;
                }
            } else {
                dXTemplateWidgetNode.isRemote();
            }
        }
        if ((dXWidgetNode2 instanceof DXLayout) || dXWidgetNode2.getChildrenCount() > 0) {
            for (int i = 0; i < dXWidgetNode2.getChildrenCount(); i++) {
                processChildTemplate(dXWidgetNode, dXWidgetNode2.getChildAt(i));
            }
        }
    }

    private boolean loadByteContent(byte[] bArr, DXRuntimeContext dXRuntimeContext) {
        reset();
        this.codeReader.setCode(bArr);
        this.headerLoader.setSectionStart(0);
        boolean zLoadFromBuffer = this.headerLoader.loadFromBuffer(this.codeReader, dXRuntimeContext) & true & this.dxHeaderExtensionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext);
        this.headerLoader.setSectionLen(this.codeReader.getPos());
        this.indexSectionLoader.setSectionStart(this.codeReader.getPos());
        boolean zLoadFromBuffer2 = zLoadFromBuffer & this.indexSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext);
        this.indexSectionLoader.setSectionLen(this.codeReader.getPos());
        return zLoadFromBuffer2 & this.dxuiSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext) & this.dxExprSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext) & this.dxConstantSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext) & this.dxVariableSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext) & this.dxCommandSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext) & this.dxExtensionSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext) & this.dxChildTemplateSectionLoader.loadFromBuffer(this.codeReader, dXRuntimeContext);
    }

    @Override // com.taobao.android.dxv4common.v4protocol.IDXV4BaseProtocol
    public IDXBinaryLoader<DXBinaryLoaderV4> create() {
        return new DXBinaryLoaderV4();
    }
}
