package com.taobao.android.ultron.datamodel.imp;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import com.alibaba.android.umbrella.trace.UmbrellaTracker;
import com.alibaba.android.widget.BundleLineComponent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.model.LinkageType;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.imp.diff.ComponentDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.DeleteDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.InsertDiffInfo;
import com.taobao.android.ultron.datamodel.imp.diff.ReplaceDiffInfo;
import com.taobao.android.ultron.utils.ComponentUtils;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class ParseModule {
    private static String CARD_GROUP_TAG = "CardGroupTag";
    private static final String DELTA_OPERATION_TYPE_ADD = "add";
    private static final String DELTA_OPERATION_TYPE_REMOVE = "remove";
    private static final String DELTA_OPERATION_TYPE_UPDATE = "update";
    private static String POSITION_TAG = "PositionTag";
    private static final String TAG = "ParseModule";
    private IDMComponent mRootComponent;
    boolean useTagIdFeature = false;

    public boolean parseComponents(DMContext dMContext, JSONObject jSONObject) {
        List<IDMComponent> adjustResponseJson;
        if (dMContext.getProtocolFeatures() != null) {
            try {
                this.useTagIdFeature = ProtocolFeatures.hasFeature(new BigInteger(dMContext.getProtocolFeatures()), ProtocolFeatures.FEATURE_TAG_ID);
            } catch (Exception e) {
                UnifyLog.trace(dMContext.getBizName(), TAG, "parseComponents exception", e.getMessage());
            }
        }
        if (jSONObject == null) {
            return false;
        }
        try {
            if (jSONObject.getBooleanValue(ProtocolConst.KEY_RELOAD)) {
                adjustResponseJson = parseFullResponseJson(dMContext, jSONObject);
            } else {
                adjustResponseJson = parseAdjustResponseJson(dMContext, jSONObject);
            }
            if (adjustResponseJson == null) {
                UnifyLog.trace(dMContext.getBizName(), TAG, "parseComponents", "新奥创协议解析为空");
                return false;
            }
            dMContext.setComponentList(adjustResponseJson);
            return true;
        } catch (Throwable th) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "parseComponents", "新奥创协议解析exception: " + th.getMessage());
            return false;
        }
    }

    public IDMComponent getRootComponent() {
        return this.mRootComponent;
    }

    public List<IDMComponent> getComponentsByRoot(DMContext dMContext, String str) {
        List<IDMComponent> listResolve = null;
        try {
            listResolve = resolve(dMContext, str, null);
            if (listResolve != null && !listResolve.isEmpty()) {
                setCornerType(listResolve);
                dealLinkageType(dMContext);
            } else {
                UnifyLog.trace(dMContext.getBizName(), TAG, "getComponentsByRoot output is empty", "rootComponentKey:" + str);
            }
        } catch (Throwable unused) {
        }
        return listResolve;
    }

    public void setCornerType(List<IDMComponent> list) {
        int i;
        String str;
        List<IDMComponent> normolComponentList = getNormolComponentList(list);
        String str2 = "";
        IDMComponent iDMComponent = null;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            if (i2 >= normolComponentList.size() - 1) {
                break;
            }
            IDMComponent iDMComponent2 = normolComponentList.get(i2);
            if (iDMComponent2.getExtMap() != null && (str = (String) iDMComponent2.getExtMap().get(CARD_GROUP_TAG)) != null) {
                IDMComponent iDMComponent3 = normolComponentList.get(i2 + 1);
                String str3 = (String) iDMComponent3.getExtMap().get(CARD_GROUP_TAG);
                if (str.equals(str3)) {
                    if (1 == i3) {
                        setCornerTypeFields(iDMComponent2, 1);
                    }
                    i3++;
                } else {
                    if (1 == i3) {
                        i = 17;
                    } else {
                        i3 = 1;
                    }
                    setCornerTypeFields(iDMComponent2, i);
                }
                iDMComponent = iDMComponent3;
                str2 = str3;
            }
            i2++;
        }
        i = 1 == i3 ? 17 : 16;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        setCornerTypeFields(iDMComponent, i);
    }

    private List<IDMComponent> getNormolComponentList(List<IDMComponent> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent : list) {
            if (isNormalComponent(iDMComponent)) {
                arrayList.add(iDMComponent);
            }
        }
        return arrayList;
    }

    private boolean isNormalComponent(IDMComponent iDMComponent) {
        return (iDMComponent == null || iDMComponent.getStatus() == 0 || iDMComponent.getFields() == null || iDMComponent.getFields().isEmpty() || BundleLineComponent.COMPONENT_TAG.equals(iDMComponent.getType())) ? false : true;
    }

    private void setCornerTypeFields(IDMComponent iDMComponent, int i) {
        if (iDMComponent == null) {
            return;
        }
        if (i == 1) {
            iDMComponent.getFields().put(ProtocolConst.KEY_CORNER_TYPE, "top");
        } else if (i == 16) {
            iDMComponent.getFields().put(ProtocolConst.KEY_CORNER_TYPE, "bottom");
        } else {
            if (i != 17) {
                return;
            }
            iDMComponent.getFields().put(ProtocolConst.KEY_CORNER_TYPE, ProtocolConst.VAL_CORNER_TYPE_BOTH);
        }
    }

    private List<IDMComponent> parseDelta(DMContext dMContext) {
        JSONObject jSONObject;
        String string;
        String string2;
        String string3;
        String string4;
        ArrayList arrayList = new ArrayList();
        for (Object obj : dMContext.getHierarchy().getJSONArray("delta")) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                string = jSONObject.getString("opType");
                string2 = jSONObject.getString("target");
                string3 = jSONObject.getString("parent");
                string4 = jSONObject.getString("position");
                string.hashCode();
                switch (string) {
                    case "delete":
                        deleteOp(dMContext, string, string2, string3, string4, arrayList);
                        break;
                    case "insert":
                        insertOp(dMContext, string, string2, string3, string4, arrayList, false);
                        break;
                    case "modify":
                        modifyOp(dMContext, string2, jSONObject.getJSONArray("operations"), arrayList);
                        break;
                    case "reload":
                        reloadOp(dMContext, string, string2, string3, string4, arrayList);
                        break;
                    case "replace":
                        replaceOp(dMContext, string, string2, string3, string4, arrayList);
                        break;
                }
            }
        }
        dMContext.getDiffInfos().addAll(arrayList);
        return dMContext.getComponents();
    }

    private void replaceOp(DMContext dMContext, String str, String str2, String str3, String str4, List<ComponentDiffInfo> list) {
        ArrayMap<String, Object> extMap;
        List<IDMComponent> components = dMContext.getComponents();
        Map<String, DMComponent> map = dMContext.mComponentMap;
        DMComponent dMComponent = map.get(str2);
        if (dMComponent == null) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "replaceOp target is null", new String[0]);
            return;
        }
        DMComponent dMComponentCreateDMComponent = createDMComponent(dMContext, dMContext.getData().getJSONObject(str2), str2);
        DMComponent dMComponent2 = (DMComponent) dMComponent.getParent();
        if (dMComponent2 == null) {
            return;
        }
        int iIndexOf = dMComponent2.getChildren().indexOf(dMComponent);
        if (iIndexOf == -1) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "target component index is -1", new String[0]);
        }
        dMComponent2.getChildren().remove(iIndexOf);
        dMComponent2.getChildren().add(iIndexOf, dMComponentCreateDMComponent);
        dMComponentCreateDMComponent.setParent(dMComponent2);
        ArrayMap<String, Object> extMap2 = dMComponent.getExtMap();
        if (extMap2 != null && (extMap = dMComponentCreateDMComponent.getExtMap()) != null) {
            for (Map.Entry<String, Object> entry : extMap2.entrySet()) {
                extMap.put(entry.getKey(), entry.getValue());
            }
        }
        String cardGroupTag = getCardGroupTag(dMComponentCreateDMComponent, dMComponent2);
        String position = getPosition(dMComponentCreateDMComponent, dMComponent2);
        setComponentCardGroupTag(dMComponentCreateDMComponent, cardGroupTag);
        setComponentPosition(dMComponentCreateDMComponent, position);
        ReplaceDiffInfo replaceDiffInfo = new ReplaceDiffInfo();
        replaceDiffInfo.setComponent(dMComponentCreateDMComponent);
        replaceDiffInfo.setReplaced(dMComponent);
        replaceDiffInfo.setPosition(iIndexOf);
        list.add(replaceDiffInfo);
        int iIndexOf2 = components.indexOf(dMComponent);
        components.remove(iIndexOf2);
        components.add(iIndexOf2, dMComponentCreateDMComponent);
        map.put(str2, dMComponentCreateDMComponent);
    }

    private void insertOp(DMContext dMContext, String str, String str2, String str3, String str4, List<ComponentDiffInfo> list, boolean z) {
        List<IDMComponent> components = dMContext.getComponents();
        Map<String, DMComponent> map = dMContext.mComponentMap;
        DMComponent dMComponent = str4 != null ? map.get(str4) : null;
        JSONObject jSONObject = dMContext.getData().getJSONObject(str2);
        if (jSONObject == null) {
            return;
        }
        DMComponent dMComponentCreateDMComponent = createDMComponent(dMContext, jSONObject, str2);
        DMComponent dMComponent2 = map.get(str3);
        if (dMComponent2 == null) {
            return;
        }
        dMComponent2.getChildren().add((dMComponent != null ? dMComponent2.getChildren().indexOf(dMComponent) : -1) + 1, dMComponentCreateDMComponent);
        dMComponentCreateDMComponent.setParent(dMComponent2);
        String cardGroupTag = getCardGroupTag(dMComponentCreateDMComponent, dMComponent2);
        String position = getPosition(dMComponentCreateDMComponent, dMComponent2);
        setComponentCardGroupTag(dMComponentCreateDMComponent, cardGroupTag);
        setComponentPosition(dMComponentCreateDMComponent, position);
        if (!z) {
            InsertDiffInfo insertDiffInfo = new InsertDiffInfo();
            insertDiffInfo.setComponents(new ArrayList<IDMComponent>(dMComponentCreateDMComponent) { // from class: com.taobao.android.ultron.datamodel.imp.ParseModule.1
                final /* synthetic */ DMComponent val$insertComponent;

                {
                    this.val$insertComponent = dMComponentCreateDMComponent;
                    add(dMComponentCreateDMComponent);
                }
            });
            insertDiffInfo.setPosition(dMComponent);
            insertDiffInfo.setParent(dMComponent2);
            list.add(insertDiffInfo);
        }
        String key = "null";
        if (dMComponent != null) {
            IDMComponent lastRenderComponent = getLastRenderComponent(dMComponent, components);
            if (lastRenderComponent != null && components.indexOf(lastRenderComponent) >= 0) {
                components.add(components.indexOf(lastRenderComponent) + 1, dMComponentCreateDMComponent);
            } else {
                String bizName = dMContext.getBizName();
                String[] strArr = new String[1];
                StringBuilder sb = new StringBuilder();
                sb.append("lastRender is not in renderComponent, lastRender : ");
                if (lastRenderComponent != null) {
                    key = lastRenderComponent.getKey();
                }
                sb.append(key);
                strArr[0] = sb.toString();
                UnifyLog.trace(bizName, TAG, "insertPosition isnot null", strArr);
            }
        } else {
            IDMComponent firstRenderComponent = getFirstRenderComponent(dMComponent2, components);
            if (firstRenderComponent != null && components.indexOf(firstRenderComponent) >= 0) {
                components.add(components.indexOf(firstRenderComponent), dMComponentCreateDMComponent);
            } else {
                String bizName2 = dMContext.getBizName();
                String[] strArr2 = new String[1];
                StringBuilder sb2 = new StringBuilder();
                sb2.append("firstRender : ");
                if (firstRenderComponent != null) {
                    key = firstRenderComponent.getKey();
                }
                sb2.append(key);
                strArr2[0] = sb2.toString();
                UnifyLog.trace(bizName2, TAG, "firstRender is not in renderComponent", strArr2);
            }
        }
        if (z && components.contains(dMComponent2)) {
            components.remove(dMComponent2);
        }
        map.put(str2, dMComponentCreateDMComponent);
        if (dMContext.getStructure() == null || !dMContext.getStructure().containsKey(str2)) {
            return;
        }
        String str5 = null;
        for (Object obj : dMContext.getStructure().getJSONArray(str2)) {
            if (obj instanceof String) {
                String str6 = (String) obj;
                insertOp(dMContext, str, str6, str2, str5, list, true);
                str5 = str6;
            }
        }
    }

    private void deleteOp(DMContext dMContext, String str, String str2, String str3, String str4, List<ComponentDiffInfo> list) {
        List<IDMComponent> components = dMContext.getComponents();
        Map<String, DMComponent> map = dMContext.mComponentMap;
        DMComponent dMComponent = map.get(str2);
        if (dMComponent == null) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "delete target is null", new String[0]);
            return;
        }
        DMComponent dMComponent2 = (DMComponent) dMComponent.getParent();
        if (dMComponent2 == null) {
            return;
        }
        int iIndexOf = dMComponent2.getChildren().indexOf(dMComponent);
        dMComponent2.getChildren().remove(iIndexOf);
        dMComponent.setParent(null);
        DeleteDiffInfo deleteDiffInfo = new DeleteDiffInfo();
        deleteDiffInfo.setComponent(dMComponent);
        deleteDiffInfo.setPosition(iIndexOf);
        list.add(deleteDiffInfo);
        components.remove(dMComponent);
        map.remove(str2);
    }

    private void reloadOp(DMContext dMContext, String str, String str2, String str3, String str4, List<ComponentDiffInfo> list) {
        dMContext.getComponents();
        DMComponent dMComponent = dMContext.mComponentMap.get(str2);
        if (dMComponent == null) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "reload target is null", new String[0]);
        }
        JSONObject jSONObject = dMContext.getData().getJSONObject(str2).getJSONObject("events");
        dMComponent.onReloadEvent(parseEventMap(dMContext, jSONObject));
        dMComponent.setEvents(jSONObject);
    }

    private void modifyOp(DMContext dMContext, String str, JSONArray jSONArray, List<ComponentDiffInfo> list) {
        ArrayMap<String, Object> extMap;
        boolean z;
        JSONArray jSONArray2 = jSONArray;
        boolean z2 = false;
        if (jSONArray2 == null || jSONArray.isEmpty()) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "modify operations is null", new String[0]);
            return;
        }
        Map<String, DMComponent> map = dMContext.mComponentMap;
        DMComponent dMComponent = map.get(str);
        if (dMComponent == null) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "local target component is null", new String[0]);
            return;
        }
        DMComponent dMComponentCloneToModifyComponent = cloneToModifyComponent(dMComponent);
        if (dMComponentCloneToModifyComponent == null) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "modify target component is null", new String[0]);
            return;
        }
        JSONObject jSONObject = dMContext.getData().getJSONObject(str);
        if (jSONObject == null) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "modify source component is null", new String[0]);
            return;
        }
        JSONObject data = dMComponentCloneToModifyComponent.getData();
        Pattern patternCompile = Pattern.compile("[`${}]");
        int size = jSONArray.size();
        int i = 0;
        while (i < size) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i);
            String string = jSONObject2.getString("type");
            String string2 = jSONObject2.getString("target");
            String string3 = jSONObject2.getString("source");
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                z = false;
            } else {
                Matcher matcher = patternCompile.matcher(string2);
                Matcher matcher2 = patternCompile.matcher(string3);
                String strTrim = matcher.replaceAll("").trim();
                String strTrim2 = matcher2.replaceAll("").trim();
                boolean z3 = true;
                boolean z4 = strTrim.startsWith(ProtocolConst.KEY_FIELDS) || strTrim.startsWith("events");
                if (!strTrim2.startsWith(ProtocolConst.KEY_FIELDS) && !strTrim2.startsWith("events")) {
                    z3 = false;
                }
                if (!z4 || !z3) {
                    z = false;
                    UnifyLog.trace(dMContext.getBizName(), TAG, "modify operations node path format is invalid ", new String[0]);
                } else {
                    updateModifyTargetNodeValue(data, strTrim.split("\\."), parseModifySourceNodeValue(jSONObject, strTrim2.split("\\.")), string);
                    z = false;
                }
            }
            i++;
            jSONArray2 = jSONArray;
            z2 = z;
        }
        dMComponentCloneToModifyComponent.writeBackDataAndReloadEvent(data, z2);
        dMContext.getData().put(str, (Object) dMComponentCloneToModifyComponent.getData());
        DMComponent dMComponent2 = (DMComponent) dMComponent.getParent();
        if (dMComponent2 == null) {
            return;
        }
        int iIndexOf = dMComponent2.getChildren().indexOf(dMComponent);
        if (iIndexOf == -1) {
            UnifyLog.trace(dMContext.getBizName(), TAG, "target component index is -1", new String[0]);
        }
        dMComponent2.getChildren().remove(iIndexOf);
        dMComponent2.getChildren().add(iIndexOf, dMComponentCloneToModifyComponent);
        dMComponentCloneToModifyComponent.setParent(dMComponent2);
        ArrayMap<String, Object> extMap2 = dMComponent.getExtMap();
        if (extMap2 != null && (extMap = dMComponentCloneToModifyComponent.getExtMap()) != null) {
            for (Map.Entry<String, Object> entry : extMap2.entrySet()) {
                extMap.put(entry.getKey(), entry.getValue());
            }
        }
        String cardGroupTag = getCardGroupTag(dMComponentCloneToModifyComponent, dMComponent2);
        String position = getPosition(dMComponentCloneToModifyComponent, dMComponent2);
        setComponentCardGroupTag(dMComponentCloneToModifyComponent, cardGroupTag);
        setComponentPosition(dMComponentCloneToModifyComponent, position);
        ReplaceDiffInfo replaceDiffInfo = new ReplaceDiffInfo();
        replaceDiffInfo.setComponent(dMComponentCloneToModifyComponent);
        replaceDiffInfo.setReplaced(dMComponent);
        replaceDiffInfo.setPosition(iIndexOf);
        list.add(replaceDiffInfo);
        List<IDMComponent> components = dMContext.getComponents();
        int iIndexOf2 = components.indexOf(dMComponent);
        components.remove(iIndexOf2);
        components.add(iIndexOf2, dMComponentCloneToModifyComponent);
        map.put(str, dMComponentCloneToModifyComponent);
    }

    private DMComponent cloneToModifyComponent(DMComponent dMComponent) {
        try {
            JSONObject data = dMComponent.getData();
            return new DMComponent(JSON.parseObject(data.toJSONString()), dMComponent.getContainerType(), JSON.parseObject(dMComponent.getContainerInfo().toJSONString()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private Object parseModifySourceNodeValue(JSONObject jSONObject, String[] strArr) {
        while (true) {
            int i = 0;
            if (strArr.length > 1) {
                String str = strArr[0];
                if (str.endsWith("]")) {
                    int iIndexOf = str.indexOf("[");
                    int length = str.length() - 1;
                    JSONArray jSONArray = jSONObject.getJSONArray(str.substring(0, iIndexOf));
                    try {
                        i = Integer.parseInt(str.substring(iIndexOf + 1, length));
                    } catch (Throwable unused) {
                    }
                    if (i < jSONArray.size()) {
                        jSONObject = jSONArray.getJSONObject(i);
                        strArr = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
                    }
                } else {
                    jSONObject = jSONObject.getJSONObject(str);
                    strArr = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
                }
            } else {
                return jSONObject.get(strArr[0]);
            }
        }
    }

    private void updateModifyTargetNodeValue(JSONObject jSONObject, String[] strArr, Object obj, String str) {
        int i = 0;
        if (strArr.length == 1) {
            if ("remove".equals(str)) {
                jSONObject.remove(str);
                return;
            } else {
                if ("add".equals(str) || "update".equals(str)) {
                    jSONObject.put(strArr[0], obj);
                    return;
                }
                return;
            }
        }
        String str2 = strArr[0];
        if (str2.endsWith("]")) {
            int iIndexOf = str2.indexOf("[");
            int length = str2.length() - 1;
            JSONArray jSONArray = jSONObject.getJSONArray(str2.substring(0, iIndexOf));
            try {
                i = Integer.parseInt(str2.substring(iIndexOf + 1, length));
            } catch (Throwable unused) {
            }
            if (jSONArray == null || i >= jSONArray.size()) {
                return;
            }
            updateModifyTargetNodeValue(jSONArray.getJSONObject(i), (String[]) Arrays.copyOfRange(strArr, 1, strArr.length), obj, str);
            return;
        }
        updateModifyTargetNodeValue(jSONObject.getJSONObject(str2), (String[]) Arrays.copyOfRange(strArr, 1, strArr.length), obj, str);
    }

    private IDMComponent getFirstRenderComponent(@NonNull IDMComponent iDMComponent, List<IDMComponent> list) {
        if (list == null) {
            return null;
        }
        ArrayList<IDMComponent> arrayList = new ArrayList();
        arrayList.add(iDMComponent);
        List<IDMComponent> allChildComponent = ComponentUtils.getAllChildComponent(iDMComponent);
        if (allChildComponent != null) {
            arrayList.addAll(allChildComponent);
        }
        for (IDMComponent iDMComponent2 : arrayList) {
            if (list.contains(iDMComponent2)) {
                return iDMComponent2;
            }
        }
        return null;
    }

    private IDMComponent getLastRenderComponent(@NonNull IDMComponent iDMComponent, List<IDMComponent> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDMComponent);
        List<IDMComponent> allChildComponent = ComponentUtils.getAllChildComponent(iDMComponent);
        if (allChildComponent != null) {
            arrayList.addAll(allChildComponent);
        }
        for (int size = arrayList.size() - 1; size >= 0; size++) {
            IDMComponent iDMComponent2 = (IDMComponent) arrayList.get(size);
            if (list.contains(iDMComponent2)) {
                return iDMComponent2;
            }
        }
        return null;
    }

    private List<IDMComponent> parseFullResponseJson(DMContext dMContext, JSONObject jSONObject) {
        if (jSONObject != null && dMContext != null) {
            String str = "data";
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            String str2 = ProtocolConst.KEY_HIERARCHY;
            JSONObject jSONObject3 = jSONObject.getJSONObject(ProtocolConst.KEY_HIERARCHY);
            JSONObject jSONObject4 = jSONObject.getJSONObject(ProtocolConst.KEY_LINKAGE);
            JSONObject jSONObject5 = jSONObject.getJSONObject("global");
            JSONObject jSONObject6 = jSONObject.getJSONObject(ProtocolConst.KEY_ENDPOINT);
            JSONObject jSONObject7 = jSONObject3 != null ? jSONObject3.getJSONObject(ProtocolConst.KEY_STRUCTURE) : null;
            if (jSONObject2 != null && jSONObject3 != null) {
                dMContext.getDiffInfos().clear();
                if (jSONObject3.containsKey("delta") && jSONObject3.get("delta") != null) {
                    dMContext.mergeData(jSONObject2);
                    dMContext.mergeDeltaStructure(jSONObject7);
                    dMContext.mergeHierarchy(jSONObject3);
                    dMContext.mergeGlobal(jSONObject5);
                    dMContext.mergeLinkage(jSONObject4);
                    dMContext.mergeEndpoint(jSONObject6);
                    parseContainer(dMContext, jSONObject);
                    if (jSONObject6 != null) {
                        dMContext.setProtocolVersion(jSONObject6.getString(ProtocolConst.KEY_PROTOCOL_VERSION));
                    }
                    List<IDMComponent> delta = parseDelta(dMContext);
                    setCornerType(delta);
                    return delta;
                }
                if (dMContext.getData() == null) {
                    dMContext.reset();
                    dMContext.setData(jSONObject2);
                    dMContext.setStructure(jSONObject7);
                } else {
                    dMContext.getRenderComponentMap().clear();
                    dMContext.mergeData(jSONObject2);
                    jSONObject3.put(ProtocolConst.KEY_STRUCTURE, (Object) dMContext.mergeStructure(jSONObject7));
                    jSONObject5 = dMContext.mergeGlobal(jSONObject5);
                }
                if (dMContext.isDataReused()) {
                    jSONObject4 = dMContext.mergeLinkage(jSONObject4);
                    jSONObject6 = dMContext.mergeEndpoint(jSONObject6);
                }
                dMContext.setHierarchy(jSONObject3);
                dMContext.setGlobal(jSONObject5);
                if (jSONObject4 == null) {
                    jSONObject4 = new JSONObject();
                }
                dMContext.setLinkage(jSONObject4);
                dMContext.setEndpoint(jSONObject6);
                if (jSONObject6 != null) {
                    dMContext.setProtocolVersion(jSONObject6.getString(ProtocolConst.KEY_PROTOCOL_VERSION));
                }
                parseContainer(dMContext, jSONObject);
                dMContext.setCommon(jSONObject4.getJSONObject("common"));
                String rootComponentKey = dMContext.getRootComponentKey();
                if (TextUtils.isEmpty(rootComponentKey)) {
                    rootComponentKey = jSONObject3.getString(ProtocolConst.KEY_ROOT);
                }
                if (TextUtils.isEmpty(rootComponentKey)) {
                    return null;
                }
                List<IDMComponent> componentsByRoot = getComponentsByRoot(dMContext, rootComponentKey);
                this.mRootComponent = dMContext.getRenderComponentMap().get(rootComponentKey);
                return componentsByRoot;
            }
            if (jSONObject2 != null) {
                if (jSONObject3 != null) {
                    str = "default";
                    str2 = str;
                }
                UmbrellaTracker.commitFailureStability("protocolError", str2, "1.0", dMContext.getBizName(), null, null, "errorcode", str2 + " is empty");
            } else {
                str2 = str;
                UmbrellaTracker.commitFailureStability("protocolError", str2, "1.0", dMContext.getBizName(), null, null, "errorcode", str2 + " is empty");
            }
        }
        return null;
    }

    private void parseContainer(DMContext dMContext, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        if (jSONObject == null || dMContext == null) {
            return;
        }
        if ((dMContext.isUseCache("container") && !dMContext.getType2containerInfoMap().isEmpty()) || (jSONObject2 = jSONObject.getJSONObject("container")) == null || (jSONArray = jSONObject2.getJSONArray("data")) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
            if (jSONObject3 != null) {
                arrayList.add(new DynamicTemplate(jSONObject3));
                JSONArray jSONArray2 = jSONObject3.getJSONArray("type");
                if (jSONArray2 != null) {
                    int size2 = jSONArray2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        dMContext.getType2containerInfoMap().put(jSONArray2.getString(i2), jSONObject3);
                    }
                }
            }
        }
        if (dMContext.getDynamicTemplateList() == null) {
            dMContext.setTemplateList(arrayList);
        } else {
            dMContext.getDynamicTemplateList().addAll(arrayList);
        }
    }

    private String getContainerTypeByComponentType(DMContext dMContext, String str) {
        JSONObject jSONObject;
        if (str == null || (jSONObject = dMContext.getType2containerInfoMap().get(str)) == null) {
            return "native";
        }
        return jSONObject.getString("containerType");
    }

    private JSONObject getContainerInfo(DMContext dMContext, String str) {
        if (str == null) {
            return null;
        }
        return dMContext.getType2containerInfoMap().get(str);
    }

    private void dealLinkageType(DMContext dMContext) {
        Map<String, DMComponent> componentMap = dMContext.getComponentMap();
        JSONArray request = dMContext.getRequest();
        if (request == null) {
            request = new JSONArray();
            dMContext.getLinkage().put("request", (Object) request);
        }
        Iterator<Object> it = request.iterator();
        while (it.hasNext()) {
            DMComponent dMComponent = componentMap.get((String) it.next());
            if (dMComponent != null) {
                dMComponent.setLinkageType(LinkageType.REQUEST);
            }
        }
    }

    private void updateContextData(DMContext dMContext, JSONObject jSONObject) {
        JSONObject data;
        if (dMContext == null || jSONObject == null || (data = dMContext.getData()) == null) {
            return;
        }
        data.putAll(jSONObject);
    }

    private List<IDMComponent> parseAdjustResponseJson(DMContext dMContext, JSONObject jSONObject) {
        String[] componentInfo;
        JSONObject jSONObject2;
        List<IDMComponent> components = dMContext.getComponents();
        Map<String, DMComponent> renderComponentMap = dMContext.getRenderComponentMap();
        if (jSONObject == null || renderComponentMap == null || renderComponentMap.size() == 0) {
            return null;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("data");
        if (jSONObject3 == null) {
            return components;
        }
        updateContextData(dMContext, jSONObject3);
        for (Map.Entry<String, Object> entry : jSONObject3.entrySet()) {
            String key = entry.getKey();
            JSONObject jSONObject4 = (JSONObject) entry.getValue();
            DMComponent dMComponent = renderComponentMap.get(key);
            if (dMComponent != null) {
                try {
                    String string = dMComponent.getFields().getString(ProtocolConst.KEY_CORNER_TYPE);
                    if (!TextUtils.isEmpty(string) && jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject(ProtocolConst.KEY_FIELDS)) != null) {
                        jSONObject2.put(ProtocolConst.KEY_CORNER_TYPE, (Object) string);
                    }
                    if (key != null && this.useTagIdFeature && (componentInfo = getComponentInfo(key)) != null && componentInfo.length == 2) {
                        jSONObject4.put("tag", (Object) componentInfo[0]);
                        jSONObject4.put("id", (Object) componentInfo[1]);
                    }
                    dMComponent.onReload(dMContext, jSONObject4);
                    dMComponent.onReloadEvent(parseEventMap(dMContext, jSONObject4.getJSONObject("events")));
                } catch (Throwable unused) {
                }
            }
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject(ProtocolConst.KEY_LINKAGE);
        if (jSONObject5 != null) {
            for (Map.Entry<String, Object> entry2 : jSONObject5.entrySet()) {
                if ("common".equals(entry2.getKey())) {
                    JSONObject jSONObject6 = (JSONObject) entry2.getValue();
                    if (jSONObject6 != null) {
                        JSONObject common = dMContext.getCommon();
                        if (common != null) {
                            for (Map.Entry<String, Object> entry3 : jSONObject6.entrySet()) {
                                common.put(entry3.getKey(), entry3.getValue());
                            }
                        } else {
                            dMContext.setCommon(jSONObject6);
                        }
                    }
                } else {
                    dMContext.getLinkage().put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        dealLinkageType(dMContext);
        return components;
    }

    @SuppressLint({"NewApi"})
    private DMComponent createDMComponent(DMContext dMContext, JSONObject jSONObject, String str) {
        String[] componentInfo;
        if (jSONObject == null) {
            return null;
        }
        if (str != null && this.useTagIdFeature && (componentInfo = getComponentInfo(str)) != null && componentInfo.length == 2) {
            jSONObject.put("tag", (Object) componentInfo[0]);
            jSONObject.put("id", (Object) componentInfo[1]);
        }
        String string = jSONObject.getString("type");
        jSONObject.getString("tag");
        DMComponent dMComponent = new DMComponent(jSONObject, getContainerTypeByComponentType(dMContext, string), getContainerInfo(dMContext, string), parseEventMap(dMContext, jSONObject.getJSONObject("events")));
        dMComponent.setComponentKey(str);
        return dMComponent;
    }

    public static String[] getComponentInfo(String str) {
        int iIndexOf;
        if (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf("_")) > 0 && iIndexOf < str.length() - 1) {
            return new String[]{str.substring(0, iIndexOf), str.substring(iIndexOf + 1, str.length())};
        }
        return null;
    }

    private Map<String, List<IDMEvent>> parseEventMap(DMContext dMContext, JSONObject jSONObject) {
        IDMEvent event;
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap(jSONObject.size());
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(key) && (value instanceof JSONArray)) {
                JSONArray jSONArray = (JSONArray) value;
                ArrayList arrayList = new ArrayList(jSONArray.size());
                for (Object obj : jSONArray) {
                    if ((obj instanceof JSONObject) && (event = parseEvent(dMContext, (JSONObject) obj)) != null) {
                        arrayList.add(event);
                    }
                }
                map.put(key, arrayList);
            }
        }
        return map;
    }

    private IDMEvent parseEvent(DMContext dMContext, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        String string = jSONObject.getString("type");
        JSONObject jSONObject2 = jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS);
        String string2 = jSONObject2 == null ? "" : jSONObject2.getString(ProtocolConst.KEY_NEXT_RENDER_ROOT);
        return new DMEvent(string, jSONObject2, TextUtils.isEmpty(string2) ? null : getComponentsByRoot(dMContext, string2));
    }

    private List<IDMComponent> resolve(DMContext dMContext, String str, DMComponent dMComponent) {
        ExtendBlock extendBlock = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JSONObject data = dMContext.getData();
        JSONObject structure = dMContext.getStructure();
        JSONObject jSONObject = data != null ? data.getJSONObject(str) : null;
        Map<String, DMComponent> componentMap = dMContext.getComponentMap();
        Map<String, DMComponent> renderComponentMap = dMContext.getRenderComponentMap();
        DMComponent dMComponentCreateDMComponent = componentMap.get(str);
        DMComponent dMComponent2 = (jSONObject == null || dMContext.isUseCache("data")) ? dMComponentCreateDMComponent : null;
        if (!dMContext.isDataReused() || jSONObject == null || dMComponentCreateDMComponent == null || !jSONObject.equals(dMComponentCreateDMComponent.getData())) {
            dMComponentCreateDMComponent = dMComponent2;
        }
        if (dMComponentCreateDMComponent == null) {
            try {
                dMComponentCreateDMComponent = createDMComponent(dMContext, jSONObject, str);
            } catch (Throwable th) {
                UnifyLog.trace(dMContext.getBizName(), TAG, "createDMComponent error", th.getMessage());
            }
        } else {
            dMComponentCreateDMComponent.getChildren().clear();
        }
        if (dMComponentCreateDMComponent != null) {
            dMComponentCreateDMComponent.setParent(dMComponent);
            componentMap.put(str, dMComponentCreateDMComponent);
            renderComponentMap.put(str, dMComponentCreateDMComponent);
        }
        String cardGroupTag = getCardGroupTag(dMComponentCreateDMComponent, dMComponent);
        String position = getPosition(dMComponentCreateDMComponent, dMComponent);
        if (dMComponentCreateDMComponent != null && dMComponentCreateDMComponent.isExtendBlock()) {
            extendBlock = dMContext.getExtendBlockComponentMap().get(str);
            if (extendBlock == null) {
                extendBlock = new ExtendBlock(dMComponentCreateDMComponent);
                dMContext.getExtendBlockComponentMap().put(str, extendBlock);
            } else {
                extendBlock.updateExtendBlock(dMComponentCreateDMComponent);
            }
        }
        JSONArray jSONArray = structure.getJSONArray(str);
        if (jSONArray == null) {
            if (dMComponentCreateDMComponent != null && dMComponentCreateDMComponent.getFields() != null) {
                arrayList.add(dMComponentCreateDMComponent);
                setComponentCardGroupTag(dMComponentCreateDMComponent, cardGroupTag);
                setComponentPosition(dMComponentCreateDMComponent, position);
            }
        } else {
            for (Object obj : jSONArray) {
                if (dMComponentCreateDMComponent != null) {
                    String str2 = (String) obj;
                    setComponentCardGroupTag(dMComponentCreateDMComponent, cardGroupTag);
                    setComponentPosition(dMComponentCreateDMComponent, position);
                    List<IDMComponent> listResolve = resolve(dMContext, str2, dMComponentCreateDMComponent);
                    if (extendBlock != null) {
                        extendBlock.addBlock(str2, listResolve);
                        extendBlock.addHierarchy(str2, dMContext);
                    }
                    if (listResolve != null) {
                        if (extendBlock == null) {
                            arrayList.addAll(listResolve);
                        }
                        DMComponent dMComponent3 = componentMap.get(str2);
                        if (dMComponent3 != null) {
                            dMComponentCreateDMComponent.addChild(dMComponent3);
                        }
                    }
                }
            }
            if (extendBlock != null) {
                arrayList.addAll(extendBlock.getblockComponentList());
            }
        }
        return arrayList;
    }

    private String getCardGroupTag(IDMComponent iDMComponent, IDMComponent iDMComponent2) {
        String key = (iDMComponent == null || iDMComponent.getFields() == null || !"true".equals(iDMComponent.getCardGroup())) ? null : iDMComponent.getKey();
        return (iDMComponent2 == null || iDMComponent2.getExtMap() == null || iDMComponent2.getExtMap().get(CARD_GROUP_TAG) == null || TextUtils.isEmpty(String.valueOf(iDMComponent2.getExtMap().get(CARD_GROUP_TAG)))) ? key : (String) iDMComponent2.getExtMap().get(CARD_GROUP_TAG);
    }

    private String getPosition(IDMComponent iDMComponent, IDMComponent iDMComponent2) {
        String position = (iDMComponent == null || iDMComponent.getFields() == null || iDMComponent.getPosition() == null) ? null : iDMComponent.getPosition();
        return (iDMComponent2 == null || iDMComponent2.getExtMap() == null || iDMComponent2.getExtMap().get(POSITION_TAG) == null || TextUtils.isEmpty(String.valueOf(iDMComponent2.getExtMap().get(POSITION_TAG)))) ? position : (String) iDMComponent2.getExtMap().get(POSITION_TAG);
    }

    private void setComponentCardGroupTag(IDMComponent iDMComponent, String str) {
        if (TextUtils.isEmpty(str) || iDMComponent.getExtMap() == null) {
            return;
        }
        iDMComponent.getExtMap().put(CARD_GROUP_TAG, str);
    }

    private void setComponentPosition(IDMComponent iDMComponent, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        iDMComponent.getExtMap().put(POSITION_TAG, str);
    }

    public static String getComponentPosition(IDMComponent iDMComponent) {
        Object obj;
        if (iDMComponent == null || iDMComponent.getExtMap() == null || (obj = iDMComponent.getExtMap().get(POSITION_TAG)) == null) {
            return null;
        }
        return String.valueOf(obj);
    }
}
