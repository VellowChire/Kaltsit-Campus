package com.taobao.android.dinamicx.widget.recycler.manager.operator;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.parser.DXDataUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.util.JSONUtils;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetRefreshOption;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceCommonManager;
import com.taobao.android.megautils.KeyPathUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerOperatorCommon extends DXRecyclerOperatorBase {
    private static final String TAG = "DXRecyclerOperatorCommon";

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean appendItems(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
        List<Object> arrayDataFromParams = getArrayDataFromParams(dXRecyclerLayout.getDXRuntimeContext(), jSONObject);
        if (arrayDataFromParams == null || arrayDataFromParams.isEmpty()) {
            return false;
        }
        appendItemsWithData(dXRecyclerLayout, arrayDataFromParams, getOriginWidgetNodes(dXRecyclerLayout), falcoSpan, jSONObject.getString("refreshType"));
        return true;
    }

    public void appendItemsWithData(DXRecyclerLayout dXRecyclerLayout, List<Object> list, List<DXWidgetNode> list2, FalcoSpan falcoSpan, String str) {
        int size = -1;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            if (obj instanceof JSONObject) {
                DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                if (dataSourceManager != null && !dataSourceManager.isItemsNull()) {
                    if (getDataSource(dXRecyclerLayout) != null) {
                        if (size < 0) {
                            size = getDataSource(dXRecyclerLayout).size();
                        }
                        getDataSource(dXRecyclerLayout).add(obj);
                        i++;
                    }
                    int i3 = size + i2;
                    dataSourceManager.addItem(i3, generateItemWithData(dXRecyclerLayout, obj, list2, i3, falcoSpan));
                }
            } else {
                DXLog.m78477e(TAG, "no setData for append!!!");
            }
        }
        if (size < 0 || i <= 0) {
            return;
        }
        if (DXConfigCenter.isOpenFixTmallTempScroll()) {
            refresh(dXRecyclerLayout, "part", size, i, DXRecyclerLayout.MSG_METHOD_APPEND_ITEMS, false);
        } else {
            refresh(dXRecyclerLayout, "part", size, i, DXRecyclerLayout.MSG_METHOD_APPEND_ITEMS, true);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean deleteItems(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject) {
        DXDataSourceBaseManager dataSourceManager;
        List<Object> arrayDataFromParams = getArrayDataFromParams(dXRecyclerLayout.getDXRuntimeContext(), jSONObject);
        if (arrayDataFromParams == null || arrayDataFromParams.isEmpty() || (dataSourceManager = getDataSourceManager(dXRecyclerLayout)) == null || dataSourceManager.isItemsNull() || dataSourceManager.isItemsEmpty()) {
            return false;
        }
        return deleteItemsWithData(dXRecyclerLayout, arrayDataFromParams, jSONObject.get(AtomString.ATOM_EXT_current), jSONObject.getString("refreshType"));
    }

    private List<Object> getArrayDataFromParams(DXRuntimeContext dXRuntimeContext, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONArray("data");
        } catch (Exception e) {
            e.printStackTrace();
            if (dXRuntimeContext != null) {
                try {
                    if (dXRuntimeContext.supportDataProxy()) {
                        return (List) jSONObject.get("data");
                    }
                } catch (Exception e2) {
                    DXExceptionUtil.printStack(e2);
                }
            }
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean deleteItemsWithData(DXRecyclerLayout dXRecyclerLayout, List<Object> list, Object obj, String str) {
        boolean zBooleanValue;
        int intValue;
        int iIndexOfItem;
        for (int i = 0; i < list.size(); i++) {
            Object obj2 = list.get(i);
            if (obj2 instanceof JSONObject) {
                try {
                    zBooleanValue = ((JSONObject) obj2).getBoolean("isRelative").booleanValue();
                    try {
                        intValue = ((JSONObject) obj2).getIntValue(TypedValues.CycleType.S_WAVE_OFFSET);
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        intValue = -1;
                    }
                } catch (Exception e2) {
                    e = e2;
                    zBooleanValue = false;
                }
                DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                if (intValue != -1 && dataSourceManager != null && !dataSourceManager.isItemsNull()) {
                    if (zBooleanValue && (obj instanceof DXWidgetNode)) {
                        DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode((DXWidgetNode) obj);
                        if (parentTemplateWidgetNode == null) {
                            trackError(dXRecyclerLayout, DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230003, "");
                            return false;
                        }
                        iIndexOfItem = dataSourceManager.indexOfItem(parentTemplateWidgetNode) + intValue;
                    } else {
                        iIndexOfItem = intValue;
                    }
                    if (iIndexOfItem >= 0 && iIndexOfItem < dataSourceManager.getRealCount()) {
                        dataSourceManager.removeItem((dataSourceManager instanceof DXDataSourceCommonManager ? ((DXDataSourceCommonManager) dataSourceManager).getHeader() : 0) + iIndexOfItem);
                    }
                    if (iIndexOfItem >= 0 && iIndexOfItem < getDataSource(dXRecyclerLayout).size()) {
                        getDataSource(dXRecyclerLayout).remove(iIndexOfItem);
                    }
                    if ("part".equals(str)) {
                        refresh(dXRecyclerLayout, "part", iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_DELETE_ITEMS, true);
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str) && !"all".equals(str)) {
            return true;
        }
        refresh(dXRecyclerLayout);
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
    public boolean updateAll(DXRecyclerLayout dXRecyclerLayout, JSONObject jSONObject, FalcoSpan falcoSpan) {
        JSONArray jSONArray;
        DXDataSourceBaseManager dataSourceManager;
        try {
            jSONArray = jSONObject.getJSONArray("actions");
        } catch (Exception e) {
            e.printStackTrace();
            jSONArray = null;
        }
        if (jSONArray != null && !jSONArray.isEmpty() && (dataSourceManager = getDataSourceManager(dXRecyclerLayout)) != null && !dataSourceManager.isItemsNull() && !dataSourceManager.isItemsEmpty()) {
            RLRefreshOption rLRefreshOptionFromParams = RLRefreshOption.getRLRefreshOptionFromParams(jSONObject);
            boolean z = false;
            for (int i = 0; i < getDataSource(dXRecyclerLayout).size(); i++) {
                if (updateWithActions(dXRecyclerLayout, jSONArray, rLRefreshOptionFromParams, i, false, falcoSpan)) {
                    z = true;
                }
            }
            if (DXConfigCenter.supportUpdateItemWithDataOption()) {
                if (rLRefreshOptionFromParams.getRefreshStrategy() == 0 && z) {
                    refresh(dXRecyclerLayout);
                    return true;
                }
            } else if (z) {
                refresh(dXRecyclerLayout);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private boolean updateWithActions(DXRecyclerLayout dXRecyclerLayout, JSONArray jSONArray, RLRefreshOption rLRefreshOption, int i, boolean z, FalcoSpan falcoSpan) {
        if (i < 0 || i >= getDataSource(dXRecyclerLayout).size()) {
            trackError(dXRecyclerLayout, DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230004, "index: " + i + " dataSource.size() " + getDataSource(dXRecyclerLayout).size());
            return false;
        }
        DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
        if (dataSourceManager == null || dataSourceManager.isItemsNull() || dataSourceManager.isItemsEmpty()) {
            return false;
        }
        Object obj = getDataSource(dXRecyclerLayout).get(i);
        if (dXRecyclerLayout.getDXRuntimeContext().getDataProxy() != null && DXDataUtil.isNotJson(obj)) {
            dXRecyclerLayout.getDXRuntimeContext().getDataProxy().updateValueWithActions(obj, jSONArray);
            if (!z) {
                updateItemWithData(dXRecyclerLayout, obj, rLRefreshOption, i, falcoSpan);
            }
            return true;
        }
        for (Object obj2 : jSONArray) {
            if (!(obj2 instanceof JSONObject)) {
                return false;
            }
            JSONObject jSONObject = (JSONObject) obj2;
            String string = jSONObject.getString(ProtocolConst.KEY_OPERATOR);
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            String string2 = jSONObject.getString("key");
            if (TextUtils.isEmpty(string2)) {
                return false;
            }
            Object obj3 = jSONObject.get("value");
            ArrayDeque arrayDeque = new ArrayDeque();
            parseFieldNamePathQueue(string2, arrayDeque);
            Object obj4 = obj;
            while (!arrayDeque.isEmpty()) {
                String strPoll = arrayDeque.poll();
                if (arrayDeque.isEmpty()) {
                    if (obj4 instanceof JSONObject) {
                        string.hashCode();
                        switch (string) {
                            case "modify":
                                ((JSONObject) obj4).put(strPoll, obj3);
                                if (!DXConfigCenter.optimiseUpdateWithActions() && !z) {
                                    updateItemWithData(dXRecyclerLayout, (JSONObject) obj, rLRefreshOption, i, falcoSpan);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "remove":
                                ((JSONObject) obj4).remove(strPoll);
                                if (!DXConfigCenter.optimiseUpdateWithActions() && !z) {
                                    updateItemWithData(dXRecyclerLayout, (JSONObject) obj, rLRefreshOption, i, falcoSpan);
                                    break;
                                } else {
                                    break;
                                }
                                break;
                            case "merge":
                                Object obj5 = ((JSONObject) obj4).get(strPoll);
                                if (!(obj5 instanceof JSONObject) || !(obj3 instanceof JSONObject)) {
                                    return false;
                                }
                                ((JSONObject) obj5).putAll((JSONObject) obj3);
                                if (!DXConfigCenter.optimiseUpdateWithActions() && !z) {
                                    updateItemWithData(dXRecyclerLayout, (JSONObject) obj, rLRefreshOption, i, falcoSpan);
                                }
                                break;
                                break;
                            default:
                                return false;
                        }
                    } else {
                        if (obj4 instanceof JSONArray) {
                            try {
                                int i2 = Integer.parseInt(strPoll);
                                string.hashCode();
                                switch (string.hashCode()) {
                                    case -1068795718:
                                        if (string.equals("modify")) {
                                        }
                                        break;
                                    case -934610812:
                                        if (string.equals(EngineStorageAbility.API_REMOVE)) {
                                        }
                                        break;
                                    case 103785528:
                                        if (!string.equals("merge")) {
                                        }
                                        break;
                                    default:
                                        break;
                                }
                                /*  JADX ERROR: Method code generation error
                                    java.lang.NullPointerException: Switch insn not found in header
                                    	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:207)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
                                    */
                                /*
                                    Method dump skipped, instruction units count: 672
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorCommon.updateWithActions(com.taobao.android.dinamicx.widget.DXRecyclerLayout, com.alibaba.fastjson.JSONArray, com.taobao.android.dinamicx.widget.recycler.manager.operator.RLRefreshOption, int, boolean, com.taobao.analysis.v3.FalcoSpan):boolean");
                            }

                            @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
                            public boolean insertItems(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
                                DXDataSourceBaseManager dataSourceManager;
                                List<Object> arrayDataFromParams = getArrayDataFromParams(dXRecyclerLayout.getDXRuntimeContext(), jSONObject);
                                if (arrayDataFromParams == null || arrayDataFromParams.isEmpty() || (dataSourceManager = getDataSourceManager(dXRecyclerLayout)) == null || dataSourceManager.isItemsNull()) {
                                    return false;
                                }
                                return insertItemsWithData(dXRecyclerLayout, arrayDataFromParams, jSONObject.get(AtomString.ATOM_EXT_current), falcoSpan, (String) JSONUtils.get("refreshType", jSONObject, "all"), jSONObject.getIntValue("startIndex"), jSONObject.getIntValue(MUSMonitor.MODULE_MEASURE_KEY_COUNT));
                            }

                            private boolean insertItemsWithData(DXRecyclerLayout dXRecyclerLayout, List<Object> list, Object obj, FalcoSpan falcoSpan, String str, int i, int i2) {
                                int intValue;
                                boolean zBooleanValue;
                                JSONObject jSONObject;
                                int iIndexOfItem;
                                for (int i3 = 0; i3 < list.size(); i3++) {
                                    Object obj2 = list.get(i3);
                                    if (obj2 instanceof JSONObject) {
                                        try {
                                            zBooleanValue = ((JSONObject) obj2).getBoolean("isRelative").booleanValue();
                                            try {
                                                intValue = ((JSONObject) obj2).getIntValue(TypedValues.CycleType.S_WAVE_OFFSET);
                                            } catch (Exception e) {
                                                e = e;
                                                intValue = -1;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            intValue = -1;
                                            zBooleanValue = false;
                                        }
                                        try {
                                            jSONObject = ((JSONObject) obj2).getJSONObject("data");
                                        } catch (Exception e3) {
                                            e = e3;
                                            e.printStackTrace();
                                            jSONObject = null;
                                        }
                                        JSONObject jSONObject2 = jSONObject;
                                        if (jSONObject2 == null) {
                                            return false;
                                        }
                                        DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                                        if (intValue != -1 && dataSourceManager != null && !dataSourceManager.isItemsNull()) {
                                            if (zBooleanValue && (obj instanceof DXWidgetNode)) {
                                                DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode((DXWidgetNode) obj);
                                                if (parentTemplateWidgetNode == null) {
                                                    return false;
                                                }
                                                iIndexOfItem = dataSourceManager.indexOfItem(parentTemplateWidgetNode) + intValue;
                                            } else {
                                                iIndexOfItem = intValue;
                                            }
                                            if (getDataSource(dXRecyclerLayout) != null && iIndexOfItem >= 0 && iIndexOfItem <= getDataSource(dXRecyclerLayout).size()) {
                                                getDataSource(dXRecyclerLayout).add(iIndexOfItem, jSONObject2);
                                            }
                                            DXWidgetNode dXWidgetNodeGenerateItemWithData = generateItemWithData(dXRecyclerLayout, jSONObject2, getOriginWidgetNodes(dXRecyclerLayout), iIndexOfItem, falcoSpan);
                                            if (iIndexOfItem >= 0 && iIndexOfItem <= dataSourceManager.getRealCount()) {
                                                dataSourceManager.addItem((dataSourceManager instanceof DXDataSourceCommonManager ? ((DXDataSourceCommonManager) dataSourceManager).getHeader() : 0) + iIndexOfItem, dXWidgetNodeGenerateItemWithData);
                                            }
                                            if ("part".equals(str)) {
                                                if (DXConfigCenter.isOpenFixTmallTempScroll()) {
                                                    if (DXConfigCenter.isDinamicFixRLInsertUserId()) {
                                                        refresh(dXRecyclerLayout, str, iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                                    } else {
                                                        refresh(dXRecyclerLayout, str, iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, false);
                                                    }
                                                } else {
                                                    refresh(dXRecyclerLayout, str, iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                                }
                                            }
                                        }
                                    }
                                }
                                if ("all".equals(str)) {
                                    refresh(dXRecyclerLayout);
                                    return true;
                                }
                                if (!"range".equals(str)) {
                                    return true;
                                }
                                refresh(dXRecyclerLayout, str, i, i2, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                return true;
                            }

                            private void parseFieldNamePathQueue(String str, Queue<String> queue) {
                                StringTokenizer stringTokenizer = new StringTokenizer(str, KeyPathUtils.DELIMITER, false);
                                while (stringTokenizer.hasMoreTokens()) {
                                    queue.offer(stringTokenizer.nextToken());
                                }
                            }

                            @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
                            public boolean updateCurrent(DXRecyclerLayout dXRecyclerLayout, JSONObject jSONObject, boolean z, FalcoSpan falcoSpan) {
                                JSONArray jSONArray;
                                Object jSONObject2;
                                Object obj = jSONObject.get(AtomString.ATOM_EXT_current);
                                if (obj == null) {
                                    return false;
                                }
                                try {
                                    jSONArray = jSONObject.getJSONArray("actions");
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    jSONArray = null;
                                }
                                JSONArray jSONArray2 = jSONArray;
                                if (dXRecyclerLayout.getDXRuntimeContext().getDataProxy() != null) {
                                    jSONObject2 = jSONObject.get("item_data");
                                } else {
                                    jSONObject2 = jSONObject.getJSONObject("item_data");
                                }
                                if (jSONArray2 != null && !jSONArray2.isEmpty()) {
                                    if (obj instanceof DXWidgetNode) {
                                        DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode((DXWidgetNode) obj);
                                        DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                                        if (parentTemplateWidgetNode == null || dataSourceManager == null) {
                                            return false;
                                        }
                                        int iIndexOfItem = dataSourceManager.indexOfItem(parentTemplateWidgetNode);
                                        RLRefreshOption rLRefreshOptionFromParams = RLRefreshOption.getRLRefreshOptionFromParams(jSONObject);
                                        boolean zUpdateWithActions = updateWithActions(dXRecyclerLayout, jSONArray2, rLRefreshOptionFromParams, iIndexOfItem, z, falcoSpan);
                                        if (z) {
                                            return zUpdateWithActions;
                                        }
                                        if ((!DXConfigCenter.supportUpdateItemWithDataOption() || (rLRefreshOptionFromParams != null && rLRefreshOptionFromParams.getRefreshStrategy() == 0)) && zUpdateWithActions) {
                                            JSONObject jSONObject3 = jSONObject.getJSONObject("params");
                                            if (jSONObject3 != null && jSONObject3.getBooleanValue("refreshPart")) {
                                                if (DXConfigCenter.isOpenFixTmallTempScroll()) {
                                                    refresh(dXRecyclerLayout, "part", iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_UPDATE_CURRENT, false);
                                                    return true;
                                                }
                                                refresh(dXRecyclerLayout, "part", iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_UPDATE_CURRENT, true);
                                                return true;
                                            }
                                            refresh(dXRecyclerLayout);
                                            return true;
                                        }
                                    }
                                } else if (jSONObject2 != null && (obj instanceof DXWidgetNode)) {
                                    return updateCurrent(dXRecyclerLayout, (DXWidgetNode) obj, jSONObject2, false);
                                }
                                return false;
                            }

                            @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
                            public boolean updateCurrent(DXRecyclerLayout dXRecyclerLayout, DXWidgetNode dXWidgetNode, Object obj, boolean z) {
                                DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(dXWidgetNode);
                                DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                                if (parentTemplateWidgetNode == null || dataSourceManager == null) {
                                    return false;
                                }
                                int iIndexOfItem = dataSourceManager.indexOfItem(parentTemplateWidgetNode);
                                if (iIndexOfItem < 0) {
                                    trackError(dXRecyclerLayout, DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230005, "index: " + iIndexOfItem);
                                    return false;
                                }
                                DXRemoteLog.remoteLogi(" updateCurrent 获取到的index 为" + iIndexOfItem);
                                updateItemWithData(dXRecyclerLayout, obj, RLRefreshOption.getRLRefreshOptionFromParams(null), iIndexOfItem, null);
                                if (z) {
                                    return true;
                                }
                                if (DXConfigCenter.isOpenFixTmallTempScroll()) {
                                    refresh(dXRecyclerLayout, "part", iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_UPDATE_CURRENT, false);
                                    return true;
                                }
                                refresh(dXRecyclerLayout, "part", iIndexOfItem, 1, DXRecyclerLayout.MSG_METHOD_UPDATE_CURRENT, true);
                                return true;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
                            /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
                            @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public boolean updateItems(DXRecyclerLayout dXRecyclerLayout, JSONObject jSONObject) {
                                JSONArray jSONArray;
                                Integer integer;
                                JSONArray jSONArray2;
                                boolean zBooleanValue;
                                JSONArray jSONArray3;
                                JSONObject jSONObject2;
                                int i;
                                Object obj = jSONObject.get(AtomString.ATOM_EXT_current);
                                String string = JSONUtils.getString("refreshType", jSONObject, "all");
                                try {
                                    jSONArray = jSONObject.getJSONArray("data");
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    jSONArray = null;
                                }
                                if (jSONArray != null && !jSONArray.isEmpty()) {
                                    RLRefreshOption rLRefreshOptionFromParams = RLRefreshOption.getRLRefreshOptionFromParams(jSONObject);
                                    int i2 = 0;
                                    boolean z = false;
                                    while (i2 < jSONArray.size()) {
                                        Object obj2 = jSONArray.get(i2);
                                        if (obj2 instanceof JSONObject) {
                                            try {
                                                integer = ((JSONObject) obj2).getInteger(TypedValues.CycleType.S_WAVE_OFFSET);
                                                try {
                                                    jSONArray2 = ((JSONObject) obj2).getJSONArray("actions");
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    jSONArray2 = null;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                integer = null;
                                                jSONArray2 = null;
                                            }
                                            try {
                                                zBooleanValue = ((JSONObject) obj2).getBoolean("isRelative").booleanValue();
                                                try {
                                                    jSONObject2 = ((JSONObject) obj2).getJSONObject("item_data");
                                                    jSONArray3 = jSONArray2;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    e.printStackTrace();
                                                    jSONArray3 = jSONArray2;
                                                    jSONObject2 = null;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                zBooleanValue = false;
                                                e.printStackTrace();
                                                jSONArray3 = jSONArray2;
                                                jSONObject2 = null;
                                                if (jSONObject2 != null) {
                                                }
                                                i2 = i + 1;
                                            }
                                            if (jSONObject2 != null) {
                                                if (integer == null || jSONArray3 == null || jSONArray3.isEmpty()) {
                                                    i = i2;
                                                } else {
                                                    int realIndex = getRealIndex(dXRecyclerLayout, zBooleanValue, -1, integer.intValue(), obj);
                                                    JSONArray jSONArray4 = jSONArray3;
                                                    i = i2;
                                                    if (updateWithActions(dXRecyclerLayout, jSONArray4, rLRefreshOptionFromParams, realIndex, false, null)) {
                                                        partRefreshUpdateItems(string, dXRecyclerLayout, realIndex, rLRefreshOptionFromParams);
                                                        z = true;
                                                    }
                                                }
                                            } else {
                                                i = i2;
                                                if (integer != null && !jSONObject2.isEmpty()) {
                                                    int realIndex2 = getRealIndex(dXRecyclerLayout, zBooleanValue, -1, integer.intValue(), obj);
                                                    updateItemWithData(dXRecyclerLayout, jSONObject2, rLRefreshOptionFromParams, realIndex2, null);
                                                    if (realIndex2 >= 0) {
                                                        partRefreshUpdateItems(string, dXRecyclerLayout, realIndex2, rLRefreshOptionFromParams);
                                                        z = true;
                                                    }
                                                }
                                            }
                                        }
                                        i2 = i + 1;
                                    }
                                    if (DXConfigCenter.supportUpdateItemWithDataOption()) {
                                        if (rLRefreshOptionFromParams.getRefreshStrategy() == 0 && z) {
                                            if (!isPartRefreshUpdateItems(string)) {
                                                refresh(dXRecyclerLayout);
                                            }
                                            return true;
                                        }
                                    } else if (z) {
                                        if (!isPartRefreshUpdateItems(string)) {
                                            refresh(dXRecyclerLayout);
                                        }
                                        return true;
                                    }
                                }
                                return false;
                            }

                            @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
                            public boolean insertItemsByOffset(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
                                List<Object> arrayDataFromParams;
                                DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                                if (dataSourceManager == null || dataSourceManager.isItemsNull() || dataSourceManager.isItemsEmpty() || (arrayDataFromParams = getArrayDataFromParams(dXRecyclerLayout.getDXRuntimeContext(), jSONObject)) == null || arrayDataFromParams.isEmpty()) {
                                    return false;
                                }
                                int i = JSONUtils.getInt(TypedValues.CycleType.S_WAVE_OFFSET, jSONObject, -1);
                                Boolean bool = Boolean.FALSE;
                                return insertItemsWithDataByOffset(dXRecyclerLayout, arrayDataFromParams, (DXWidgetNode) JSONUtils.get(AtomString.ATOM_EXT_current, jSONObject, (Object) null), i, JSONUtils.getBoolean("isRelative", jSONObject, bool).booleanValue(), JSONUtils.getBoolean("isRelativeOrder", jSONObject, bool).booleanValue(), falcoSpan);
                            }

                            private boolean insertItemsWithDataByOffset(DXRecyclerLayout dXRecyclerLayout, List<Object> list, DXWidgetNode dXWidgetNode, int i, boolean z, boolean z2, FalcoSpan falcoSpan) {
                                if (list == null || dXWidgetNode == null) {
                                    return false;
                                }
                                DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                                if (dataSourceManager == null) {
                                    return false;
                                }
                                DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(dXWidgetNode);
                                int iIndexOfItem = parentTemplateWidgetNode != null ? dataSourceManager.indexOfItem(parentTemplateWidgetNode) : -1;
                                for (int i2 = 0; i2 < list.size(); i2++) {
                                    Object obj = list.get(i2);
                                    if (obj != null) {
                                        int iIndexOfItem2 = i + i2;
                                        if (z) {
                                            if (z2) {
                                                if (iIndexOfItem == -1) {
                                                    return false;
                                                }
                                                iIndexOfItem2 = iIndexOfItem + i + i2;
                                            } else {
                                                if (parentTemplateWidgetNode == null) {
                                                    return false;
                                                }
                                                iIndexOfItem2 = dataSourceManager.indexOfItem(parentTemplateWidgetNode) + i;
                                            }
                                        }
                                        int i3 = iIndexOfItem2;
                                        if (getDataSource(dXRecyclerLayout) != null && i3 >= 0 && i3 < getDataSource(dXRecyclerLayout).size()) {
                                            getDataSource(dXRecyclerLayout).add(i3, obj);
                                        }
                                        DXWidgetNode dXWidgetNodeGenerateItemWithData = generateItemWithData(dXRecyclerLayout, obj, getOriginWidgetNodes(dXRecyclerLayout), i3, falcoSpan);
                                        if (i3 >= 0 && i3 < dataSourceManager.getRealCount()) {
                                            dataSourceManager.addItem(i3, dXWidgetNodeGenerateItemWithData);
                                        }
                                    }
                                }
                                refresh(dXRecyclerLayout);
                                return true;
                            }

                            private int getRealIndex(DXRecyclerLayout dXRecyclerLayout, boolean z, int i, int i2, Object obj) {
                                DXDataSourceBaseManager dataSourceManager;
                                if (!z) {
                                    return i2;
                                }
                                if (i > 0) {
                                    return i2 + i;
                                }
                                if (!(obj instanceof DXWidgetNode) || (dataSourceManager = getDataSourceManager(dXRecyclerLayout)) == null) {
                                    return -1;
                                }
                                return dataSourceManager.indexOfItem(getParentTemplateWidgetNode((DXWidgetNode) obj)) + i2;
                            }

                            private void partRefreshUpdateItems(String str, DXRecyclerLayout dXRecyclerLayout, int i, RLRefreshOption rLRefreshOption) {
                                if (isPartRefreshUpdateItems(str)) {
                                    if (!DXConfigCenter.supportUpdateItemWithDataOption()) {
                                        if ("part".equals(str)) {
                                            refresh(dXRecyclerLayout, "part", i, 1, DXRecyclerLayout.MSG_METHOD_UPDATE_ITEMS, false);
                                        }
                                    } else if (rLRefreshOption.getRefreshStrategy() == 0 && "part".equals(str)) {
                                        refresh(dXRecyclerLayout, "part", i, 1, DXRecyclerLayout.MSG_METHOD_UPDATE_ITEMS, false);
                                    }
                                }
                            }

                            private boolean isPartRefreshUpdateItems(String str) {
                                return DXConfigCenter.isSupportRLUpdateItemsRefreshPart() && "part".equals(str);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public boolean appendHeader(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
                                DXDataSourceBaseManager dataSourceManager;
                                JSONObject jSONObject2;
                                String str;
                                String str2;
                                DXDataSourceCommonManager dXDataSourceCommonManager;
                                List<Object> arrayDataFromParams = getArrayDataFromParams(dXRecyclerLayout.getDXRuntimeContext(), jSONObject);
                                if (arrayDataFromParams != null && !arrayDataFromParams.isEmpty() && (dataSourceManager = getDataSourceManager(dXRecyclerLayout)) != null && !dataSourceManager.isItemsNull() && (dataSourceManager instanceof DXDataSourceCommonManager)) {
                                    DXDataSourceCommonManager dXDataSourceCommonManager2 = (DXDataSourceCommonManager) dataSourceManager;
                                    if (dXDataSourceCommonManager2.getHeader() <= 0) {
                                        String str3 = (String) JSONUtils.get("refreshType", jSONObject, "all");
                                        int intValue = jSONObject.getIntValue(MUSMonitor.MODULE_MEASURE_KEY_COUNT);
                                        Object obj = arrayDataFromParams.get(0);
                                        if (obj instanceof JSONObject) {
                                            try {
                                                jSONObject2 = ((JSONObject) obj).getJSONObject("data");
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                                jSONObject2 = null;
                                            }
                                            JSONObject jSONObject3 = jSONObject2;
                                            if (jSONObject3 == null) {
                                                return false;
                                            }
                                            if (!dataSourceManager.isItemsNull()) {
                                                DXWidgetNode dXWidgetNodeGenerateHeaderByData = dXDataSourceCommonManager2.generateHeaderByData(dXRecyclerLayout, jSONObject3, getOriginWidgetNodes(dXRecyclerLayout), falcoSpan, true);
                                                if (dataSourceManager.getRealCount() >= 0) {
                                                    dataSourceManager.addItem(0, dXWidgetNodeGenerateHeaderByData);
                                                }
                                                if (!"part".equals(str3)) {
                                                    str = str3;
                                                    str2 = "all";
                                                    dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                } else if (DXConfigCenter.isOpenFixTmallTempScroll()) {
                                                    if (DXConfigCenter.isDinamicFixRLInsertUserId()) {
                                                        str = str3;
                                                        str2 = "all";
                                                        dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                        refresh(dXRecyclerLayout, str3, 0, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                                    } else {
                                                        str = str3;
                                                        str2 = "all";
                                                        dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                        refresh(dXRecyclerLayout, str, 0, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, false);
                                                    }
                                                } else {
                                                    str = str3;
                                                    str2 = "all";
                                                    dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                    refresh(dXRecyclerLayout, str, 0, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                                }
                                            }
                                        }
                                        if (str2.equals(str)) {
                                            refresh(dXRecyclerLayout);
                                        } else if ("range".equals(str)) {
                                            refresh(dXRecyclerLayout, str, 0, intValue, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                        }
                                        dXDataSourceCommonManager.setHeader(1);
                                        return true;
                                    }
                                }
                                return false;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:39:0x00c7  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public boolean updateHeader(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject, FalcoSpan falcoSpan) {
                                DXDataSourceBaseManager dataSourceManager;
                                JSONObject jSONObject2;
                                String str;
                                String str2;
                                DXDataSourceCommonManager dXDataSourceCommonManager;
                                List<Object> arrayDataFromParams = getArrayDataFromParams(dXRecyclerLayout.getDXRuntimeContext(), jSONObject);
                                if (arrayDataFromParams != null && !arrayDataFromParams.isEmpty() && (dataSourceManager = getDataSourceManager(dXRecyclerLayout)) != null && !dataSourceManager.isItemsNull() && (dataSourceManager instanceof DXDataSourceCommonManager)) {
                                    DXDataSourceCommonManager dXDataSourceCommonManager2 = (DXDataSourceCommonManager) dataSourceManager;
                                    if (dXDataSourceCommonManager2.getHeader() != 0) {
                                        String str3 = (String) JSONUtils.get("refreshType", jSONObject, "all");
                                        int intValue = jSONObject.getIntValue(MUSMonitor.MODULE_MEASURE_KEY_COUNT);
                                        Object obj = arrayDataFromParams.get(0);
                                        if (obj instanceof JSONObject) {
                                            try {
                                                jSONObject2 = ((JSONObject) obj).getJSONObject("data");
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                                jSONObject2 = null;
                                            }
                                            JSONObject jSONObject3 = jSONObject2;
                                            if (jSONObject3 == null) {
                                                return false;
                                            }
                                            if (!dataSourceManager.isItemsNull()) {
                                                DXWidgetNode dXWidgetNodeGenerateHeaderByData = dXDataSourceCommonManager2.generateHeaderByData(dXRecyclerLayout, jSONObject3, getOriginWidgetNodes(dXRecyclerLayout), falcoSpan, true);
                                                if (dataSourceManager.getRealCount() >= 0) {
                                                    dataSourceManager.setItem(0, dXWidgetNodeGenerateHeaderByData);
                                                }
                                                if (!"part".equals(str3)) {
                                                    str = str3;
                                                    str2 = "all";
                                                    dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                } else if (DXConfigCenter.isOpenFixTmallTempScroll()) {
                                                    if (DXConfigCenter.isDinamicFixRLInsertUserId()) {
                                                        str = str3;
                                                        str2 = "all";
                                                        dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                        refresh(dXRecyclerLayout, str3, 0, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                                    } else {
                                                        str = str3;
                                                        str2 = "all";
                                                        dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                        refresh(dXRecyclerLayout, str, 0, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, false);
                                                    }
                                                } else {
                                                    str = str3;
                                                    str2 = "all";
                                                    dXDataSourceCommonManager = dXDataSourceCommonManager2;
                                                    refresh(dXRecyclerLayout, str, 0, 1, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                                }
                                            }
                                        }
                                        if (str2.equals(str)) {
                                            refresh(dXRecyclerLayout);
                                        } else if ("range".equals(str)) {
                                            refresh(dXRecyclerLayout, str, 0, intValue, DXRecyclerLayout.MSG_METHOD_INSERT_ITEMS, true);
                                        }
                                        dXDataSourceCommonManager.setHeader(1);
                                        return true;
                                    }
                                }
                                return false;
                            }

                            public boolean deleteHeader(DXRecyclerLayout dXRecyclerLayout, @NonNull JSONObject jSONObject) {
                                DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                                if (dataSourceManager != null && !dataSourceManager.isItemsNull() && !dataSourceManager.isItemsEmpty() && (dataSourceManager instanceof DXDataSourceCommonManager)) {
                                    DXDataSourceCommonManager dXDataSourceCommonManager = (DXDataSourceCommonManager) dataSourceManager;
                                    if (dXDataSourceCommonManager.getHeader() != 0) {
                                        String string = jSONObject.getString("refreshType");
                                        if (!dataSourceManager.isItemsNull()) {
                                            dataSourceManager.removeItem(0);
                                            DXWidgetNode dXWidgetNode = getOriginWidgetNodes(dXRecyclerLayout).get(0);
                                            if ((dXWidgetNode instanceof DXTemplateWidgetNode) && ((DXTemplateWidgetNode) dXWidgetNode).isHeader()) {
                                                getOriginWidgetNodes(dXRecyclerLayout).remove(0);
                                            }
                                            if ("part".equals(string)) {
                                                refresh(dXRecyclerLayout, "part", 0, 1, DXRecyclerLayout.MSG_METHOD_DELETE_ITEMS, true);
                                            }
                                        }
                                        if (TextUtils.isEmpty(string) || "all".equals(string)) {
                                            refresh(dXRecyclerLayout);
                                        }
                                        dXDataSourceCommonManager.setHeader(0);
                                        return true;
                                    }
                                }
                                return false;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
                            @Override // com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void updateItemWithData(DXRecyclerLayout dXRecyclerLayout, Object obj, RLRefreshOption rLRefreshOption, int i, FalcoSpan falcoSpan) {
                                int header;
                                DXWidgetNode item;
                                if (!DXConfigCenter.supportUpdateItemWithDataOption()) {
                                    dXRecyclerLayout.updateItemWithData(obj, i, falcoSpan);
                                    return;
                                }
                                List<Object> dataSource = dXRecyclerLayout.getDataSource();
                                if (dataSource != null && i >= 0 && i < dataSource.size()) {
                                    dataSource.set(i, obj);
                                }
                                DXDataSourceBaseManager dataSourceManager = getDataSourceManager(dXRecyclerLayout);
                                if (dataSourceManager == null) {
                                    return;
                                }
                                if (dataSourceManager instanceof DXDataSourceCommonManager) {
                                    DXDataSourceCommonManager dXDataSourceCommonManager = (DXDataSourceCommonManager) dataSourceManager;
                                    header = dXDataSourceCommonManager.getHeader() > 0 ? dXDataSourceCommonManager.getHeader() + i : i;
                                }
                                if (dataSourceManager.isItemsNull() || i < 0 || i >= dataSourceManager.getRealCount()) {
                                    return;
                                }
                                if (rLRefreshOption == null || rLRefreshOption.getRefreshStrategy() == 0) {
                                    DXWidgetNode dXWidgetNodeGenerateItemWithData = generateItemWithData(dXRecyclerLayout, obj, dXRecyclerLayout.getOriginWidgetNodes(), header, falcoSpan);
                                    if (dXWidgetNodeGenerateItemWithData != null) {
                                        dataSourceManager.setItem(header, dXWidgetNodeGenerateItemWithData);
                                        return;
                                    }
                                    return;
                                }
                                if ((rLRefreshOption.getRefreshStrategy() == 1 || rLRefreshOption.getRefreshStrategy() == 2) && (item = dataSourceManager.getItem(header)) != null) {
                                    DXWidgetRefreshOption dXWidgetRefreshOptionBuild = new DXWidgetRefreshOption.DXRefreshOptionBuilder().withNeedRefreshChildren(true).withRefreshImmediately(true).withDxRefreshChildrenStrategy(rLRefreshOption.getRefreshStrategy() == 1 ? 1 : 2).build();
                                    if (rLRefreshOption.getRefreshType() == 0) {
                                        item.setNeedParse(dXWidgetRefreshOptionBuild);
                                    } else if (rLRefreshOption.getRefreshType() == 1) {
                                        item.setNeedLayout(dXWidgetRefreshOptionBuild);
                                    }
                                }
                            }
                        }
