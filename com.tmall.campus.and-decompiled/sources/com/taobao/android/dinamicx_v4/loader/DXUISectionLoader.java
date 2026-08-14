package com.taobao.android.dinamicx_v4.loader;

import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.model.DXReadWriteLongSparseArray;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dinamicx_v4.loader.header_extension.DXHeaderExtensionLoader;
import com.taobao.android.dxv4common.logic.dex.DXNativeLogicLoadTask;
import com.taobao.android.dxv4common.logic.p1455js.DXJSLogicBytesTask;
import com.taobao.android.dxv4common.model.node.DXDynamicProperty;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.node.IDXDynamicProperty;
import com.taobao.android.dxv4common.model.node.IDXEventProperty;
import com.taobao.android.dxv4common.model.node.event.DXJSEventProperty;
import com.taobao.android.dxv4common.model.node.event.DXNativeEventExprProperty;
import com.taobao.android.dxv4common.model.node.event.DXNativeEventProperty;
import com.taobao.android.dxv4common.model.node.event.DXNativeLogicEventProperty;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class DXUISectionLoader implements ISectionLoader {
    private static final int DEFAULT_AUTO_ID = 1000;
    private static final byte END_TAG = 0;
    private static final byte START_TAG = 0;
    private DXAnimationSectionLoader animationSectionLoader;
    private int autoId = 1000;
    private DXCommandSectionLoader commandSectionLoader;
    private DXConstantSectionLoader constantSectionLoader;
    private DXHeaderExtensionLoader dxHeaderExtensionLoader;
    private DXExprSectionLoader exprSectionLoader;
    private DXExtensionSectionLoader extensionSectionLoader;
    private DXIndexSectionLoader indexSectionLoader;
    private DXVariableSectionLoader variableSectionLoader;

    public DXUISectionLoader(DXIndexSectionLoader dXIndexSectionLoader, DXConstantSectionLoader dXConstantSectionLoader, DXExprSectionLoader dXExprSectionLoader, DXVariableSectionLoader dXVariableSectionLoader, DXCommandSectionLoader dXCommandSectionLoader, DXExtensionSectionLoader dXExtensionSectionLoader, DXAnimationSectionLoader dXAnimationSectionLoader, DXHeaderExtensionLoader dXHeaderExtensionLoader) {
        this.indexSectionLoader = dXIndexSectionLoader;
        this.constantSectionLoader = dXConstantSectionLoader;
        this.exprSectionLoader = dXExprSectionLoader;
        this.variableSectionLoader = dXVariableSectionLoader;
        this.commandSectionLoader = dXCommandSectionLoader;
        this.extensionSectionLoader = dXExtensionSectionLoader;
        this.animationSectionLoader = dXAnimationSectionLoader;
        this.dxHeaderExtensionLoader = dXHeaderExtensionLoader;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        dXCodeReader.seek(this.indexSectionLoader.getUiStart());
        return true;
    }

    public DXWidgetNode createTree(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext, boolean z, AtomicBoolean atomicBoolean) {
        dXCodeReader.seek(this.indexSectionLoader.getUiStart());
        DXWidgetNode node = readNode(dXCodeReader, null, dXRuntimeContext, atomicBoolean);
        node.getDxv4Properties().setVariableNameMap(this.variableSectionLoader.getVariableNameMap());
        node.getDxv4Properties().setEffectBaseListMap(this.extensionSectionLoader.getDxEffectListMap());
        node.getDxv4Properties().setAnimationModels(this.animationSectionLoader.getDxAnimationModelList());
        if (this.dxHeaderExtensionLoader.getLogicProductCategory() == 2) {
            DXNativeLogicLoadTask.asyncLoadData(node);
        } else if (this.dxHeaderExtensionLoader.getLogicProductCategory() == 0) {
            DXJSLogicBytesTask.asyncLoadData(node);
        }
        return node;
    }

    public DXWidgetNode readNode(DXCodeReader dXCodeReader, DXWidgetNode dXWidgetNode, DXRuntimeContext dXRuntimeContext, AtomicBoolean atomicBoolean) {
        DXWidgetNode dXWidgetNodeBuild;
        DXLongSparseArray<IDXDynamicProperty> dXLongSparseArray;
        short s;
        DXDynamicProperty dXDynamicProperty;
        DXReadWriteLongSparseArray<IDXEventProperty> dXReadWriteLongSparseArray = null;
        if (this.indexSectionLoader.getUiLen() <= 0) {
            return null;
        }
        long j = dXCodeReader.readLong();
        if (dXRuntimeContext.getWidgetNodeMap() == null) {
            return null;
        }
        IDXBuilderWidgetNode iDXBuilderWidgetNode = dXRuntimeContext.getWidgetNodeMap().get(j);
        int i = 1;
        if (iDXBuilderWidgetNode != null) {
            try {
                dXWidgetNodeBuild = iDXBuilderWidgetNode.build(dXRuntimeContext.getContext());
            } catch (Exception e) {
                e = e;
                dXWidgetNodeBuild = null;
            }
            try {
                if (dXWidgetNodeBuild instanceof DXTemplateWidgetNode) {
                    atomicBoolean.set(true);
                }
                int i2 = this.autoId;
                this.autoId = i2 + 1;
                dXWidgetNodeBuild.setAutoId(i2);
                dXWidgetNodeBuild.setDXRuntimeContext(dXRuntimeContext);
                dXWidgetNodeBuild.initOriginInfo(dXWidgetNodeBuild);
            } catch (Exception e2) {
                e = e2;
                DXExceptionUtil.printStackDebug(e);
            }
        } else {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_CREATE_WT_CREATE_NODE_WIDGET_NOT_FOUND, "创建原型树找不到注册的widgetNode nodeId" + j));
            DinamicXEngine.isDebug();
            dXWidgetNodeBuild = null;
        }
        short s2 = dXCodeReader.readShort();
        short s3 = 4;
        short s4 = 2;
        if (s2 > 0) {
            int i3 = 0;
            while (i3 < s2) {
                short s5 = dXCodeReader.readShort();
                long j2 = dXCodeReader.readLong();
                if (s5 == 1) {
                    int i4 = dXCodeReader.readInt();
                    if (dXWidgetNodeBuild != null) {
                        dXWidgetNodeBuild.setIntAttribute(j2, i4);
                    }
                } else if (s5 == s4) {
                    long j3 = dXCodeReader.readLong();
                    if (dXWidgetNodeBuild != null) {
                        dXWidgetNodeBuild.setLongAttribute(j2, j3);
                    }
                } else if (s5 == s3) {
                    double d = dXCodeReader.readDouble();
                    if (dXWidgetNodeBuild != null) {
                        dXWidgetNodeBuild.setDoubleAttribute(j2, d);
                    }
                } else if (s5 == 8) {
                    String stringByIndex = this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt());
                    if (dXWidgetNodeBuild != null) {
                        dXWidgetNodeBuild.setStringAttribute(j2, stringByIndex);
                    }
                } else if (s5 == 16) {
                    int i5 = dXCodeReader.readInt();
                    if (dXWidgetNodeBuild != null) {
                        dXWidgetNodeBuild.setIntAttribute(j2, i5);
                    }
                } else if (s5 != 32) {
                    if (s5 == 128) {
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(dXRuntimeContext.getBizType(), "", DXError.DX_LOADER_4000001));
                        if (DinamicXEngine.isDebug()) {
                            throw new DXLoaderException("常量属性，不支持TYPE_LIST");
                        }
                    } else if (s5 != 256) {
                        continue;
                    } else {
                        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(dXRuntimeContext.getBizType(), "", DXError.DX_LOADER_4000002));
                        if (DinamicXEngine.isDebug()) {
                            throw new DXLoaderException("常量属性，不支持TYPE_MAP");
                        }
                    }
                } else if (dXWidgetNodeBuild != null) {
                    double d2 = (float) dXCodeReader.readDouble();
                    dXWidgetNodeBuild.setIntAttribute(j2, DXScreenTool.ap2px(dXRuntimeContext.getEngine(), dXRuntimeContext.getContext(), (float) d2));
                    dXWidgetNodeBuild.initScreenAttrNodeArray(s2);
                    if (dXWidgetNodeBuild.getScreenAttrNodeArray() != null) {
                        dXWidgetNodeBuild.getScreenAttrNodeArray().put(j2, Double.valueOf(d2));
                    }
                }
                i3++;
                s3 = 4;
                s4 = 2;
            }
        }
        if (dXWidgetNodeBuild != null && dXWidgetNodeBuild.getScreenAttrNodeArray() != null) {
            dXWidgetNodeBuild.setStatFlag(2097152);
        }
        short s6 = dXCodeReader.readShort();
        if (s6 > 0) {
            dXLongSparseArray = new DXLongSparseArray<>();
            int i6 = 0;
            while (i6 < s6) {
                short s7 = dXCodeReader.readShort();
                long j4 = dXCodeReader.readLong();
                int i7 = dXCodeReader.readInt();
                byte b = dXCodeReader.readByte();
                if (b > 0) {
                    ArrayList arrayList = new ArrayList();
                    int i8 = 0;
                    while (i8 < b) {
                        arrayList.add(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()));
                        i8++;
                        s6 = s6;
                    }
                    s = s6;
                    dXDynamicProperty = new DXDynamicProperty(s7, i7, arrayList);
                    dXReadWriteLongSparseArray = null;
                } else {
                    s = s6;
                    dXReadWriteLongSparseArray = null;
                    dXDynamicProperty = new DXDynamicProperty(s7, i7, null);
                }
                dXLongSparseArray.put(j4, dXDynamicProperty);
                i6++;
                s6 = s;
                i = 1;
            }
            dXWidgetNodeBuild.setStatFlag(i);
        } else {
            dXLongSparseArray = null;
        }
        short s8 = dXCodeReader.readShort();
        if (s8 > 0) {
            dXReadWriteLongSparseArray = new DXReadWriteLongSparseArray<>();
            for (int i9 = 0; i9 < s8; i9++) {
                long j5 = dXCodeReader.readLong();
                byte b2 = dXCodeReader.readByte();
                if (2 == b2) {
                    dXReadWriteLongSparseArray.put(j5, new DXNativeEventProperty(dXCodeReader.readLong(), dXCodeReader.readInt()));
                } else if (1 == b2) {
                    String stringByIndex2 = this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt());
                    String stringByIndex3 = this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt());
                    String stringByIndex4 = this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt());
                    DXLog.m78477e("shandian", dXWidgetNodeBuild.getAutoId() + " methodName: " + stringByIndex3);
                    dXReadWriteLongSparseArray.put(j5, new DXJSEventProperty(stringByIndex2, stringByIndex3, stringByIndex4));
                } else if (3 == b2) {
                    dXReadWriteLongSparseArray.put(j5, new DXNativeEventExprProperty(dXCodeReader.readInt(), dXCodeReader.readInt()));
                } else {
                    if (4 == b2) {
                        dXReadWriteLongSparseArray.put(j5, new DXNativeLogicEventProperty(this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt()), this.constantSectionLoader.getStringByIndex(dXCodeReader.readInt())));
                    } else if (DinamicXEngine.isDebug()) {
                        throw new DXLoaderException("不认识的eventType" + ((int) b2));
                    }
                }
            }
        }
        bindV4Properties(dXWidgetNodeBuild, dXReadWriteLongSparseArray, dXLongSparseArray);
        if (dXWidgetNode != null && dXWidgetNodeBuild != null) {
            dXWidgetNode.addChild(dXWidgetNodeBuild);
        }
        short s9 = dXCodeReader.readShort();
        if (s9 > 0) {
            for (int i10 = 0; i10 < s9; i10++) {
                readNode(dXCodeReader, dXWidgetNodeBuild, dXRuntimeContext, atomicBoolean);
            }
        }
        return dXWidgetNodeBuild;
    }

    public void bindV4Properties(DXWidgetNode dXWidgetNode, DXReadWriteLongSparseArray<IDXEventProperty> dXReadWriteLongSparseArray, DXLongSparseArray<IDXDynamicProperty> dXLongSparseArray) {
        DXV4Properties dxv4Properties;
        if (dXWidgetNode.getDxv4Properties() != null) {
            dxv4Properties = dXWidgetNode.getDxv4Properties();
        } else {
            DXV4Properties dXV4Properties = new DXV4Properties();
            dXWidgetNode.setDxv4Properties(dXV4Properties);
            dxv4Properties = dXV4Properties;
        }
        dxv4Properties.setDynamicPropertyMap(dXLongSparseArray);
        dxv4Properties.setEventPropertyMap(dXReadWriteLongSparseArray);
        dxv4Properties.setExprGroupArray(this.exprSectionLoader.getExprGroupArray());
        dxv4Properties.setConstantContent(this.constantSectionLoader.getConstantContent());
        dxv4Properties.setDxCommandInfoList(this.commandSectionLoader.getDxCommandInfoList());
    }
}
