package com.taobao.android.abilitykit.ability;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.abilitykit.AKIViewModel;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class AKUpdateComponentAbility extends AKBaseAbility {
    private static final int ABILITY_ERROR_UPDATE_COMPONENT = 20000;
    private static final String DELIMITER = " .[]";
    private static final String OPERATOR_ACTION_MERGE = "merge";
    private static final String OPERATOR_ACTION_MODIFY = "modify";
    private static final String OPERATOR_ACTION_REMOVE = "remove";
    private static final String PATH_ACTIONS = "actions";
    private static final String PATH_DATA = "data";
    private static final String PATH_KEY = "key";
    private static final String PATH_OPERATOR = "operator";
    private static final String PATH_VALUE = "value";
    public static final long UPDATE_COMPONENT_KEY = -1873721510059931067L;

    @Override // com.taobao.android.abilitykit.AKBaseAbility
    public AKAbilityExecuteResult onExecuteWithData(AKBaseAbilityData aKBaseAbilityData, AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIAbilityCallback aKIAbilityCallback) {
        if (aKBaseAbilityData == null) {
            return createErrorResult("params is null", true);
        }
        if (aKAbilityRuntimeContext == null) {
            return createErrorResult("abilityRuntimeContext is null", true);
        }
        AKIViewModel viewModel = aKAbilityRuntimeContext.getViewModel();
        if (viewModel == null) {
            return createErrorResult("abilityRuntimeContext.getViewModel() is null", true);
        }
        Object obj = aKBaseAbilityData.get("data");
        if (!(obj instanceof JSONObject)) {
            return createErrorResult("params.data is not JSONObject", true);
        }
        Object obj2 = aKBaseAbilityData.get(PATH_ACTIONS);
        if (!(obj2 instanceof JSONArray)) {
            return createErrorResult("params.actions is not JSONArray", true);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putAll((JSONObject) obj);
            return executeUpdateActions(aKAbilityRuntimeContext, viewModel, jSONObject, (JSONArray) obj2);
        } catch (Throwable th) {
            return createErrorResult("executeUpdateActions error " + th.getMessage(), true);
        }
    }

    public AKAbilityExecuteResult executeUpdateActions(AKAbilityRuntimeContext aKAbilityRuntimeContext, AKIViewModel aKIViewModel, JSONObject jSONObject, JSONArray jSONArray) {
        int i;
        for (Object obj : jSONArray) {
            if (!(obj instanceof JSONObject)) {
                return createErrorResult("action is not JSONObject", true);
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            String string = jSONObject2.getString("operator");
            if (TextUtils.isEmpty(string)) {
                return createErrorResult("operator is empty", true);
            }
            String string2 = jSONObject2.getString("key");
            if (TextUtils.isEmpty(string2)) {
                return createErrorResult("key is empty", true);
            }
            Object obj2 = jSONObject2.get("value");
            ArrayDeque arrayDeque = new ArrayDeque();
            parseFieldNamePathQueue(string2, arrayDeque);
            Object obj3 = jSONObject;
            while (!arrayDeque.isEmpty()) {
                String strPoll = arrayDeque.poll();
                if (arrayDeque.isEmpty()) {
                    if (obj3 instanceof JSONObject) {
                        string.hashCode();
                        switch (string) {
                            case "modify":
                                ((JSONObject) obj3).put(strPoll, obj2);
                                break;
                            case "remove":
                                ((JSONObject) obj3).remove(strPoll);
                                break;
                            case "merge":
                                Object obj4 = ((JSONObject) obj3).get(strPoll);
                                if (!(obj4 instanceof JSONObject) || !(obj2 instanceof JSONObject)) {
                                    return createErrorResult("operator=" + string + ", value is not JSONObject", true);
                                }
                                ((JSONObject) obj4).putAll((JSONObject) obj2);
                                break;
                                break;
                            default:
                                return createErrorResult("unSupportOperator = " + string, true);
                        }
                    } else if (obj3 instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) obj3;
                        if (!TextUtils.isDigitsOnly(strPoll)) {
                            return createErrorResult("index is not number index=" + strPoll, true);
                        }
                        i = Integer.parseInt(strPoll);
                        string.hashCode();
                        switch (string) {
                            case "modify":
                                jSONArray2.remove(i);
                                jSONArray2.add(i, obj2);
                                break;
                            case "remove":
                                jSONArray2.remove(i);
                                break;
                            case "merge":
                                Object obj5 = jSONArray2.get(i);
                                if (!(obj5 instanceof JSONObject) || !(obj2 instanceof JSONObject)) {
                                    return createErrorResult("operator=" + string + ", value is not JSONObject", true);
                                }
                                ((JSONObject) obj5).putAll((JSONObject) obj2);
                                break;
                                break;
                            default:
                                return createErrorResult("unSupportOperator = " + string, true);
                        }
                    } else {
                        continue;
                    }
                } else if (obj3 instanceof JSONObject) {
                    obj3 = ((JSONObject) obj3).get(strPoll);
                } else {
                    if (!(obj3 instanceof JSONArray)) {
                        return createErrorResult("fieldsNamePath=" + string2 + ", field=" + strPoll + ", is not JSONObject or JSONArray", true);
                    }
                    JSONArray jSONArray3 = (JSONArray) obj3;
                    if (!TextUtils.isDigitsOnly(strPoll)) {
                        return createErrorResult("fieldsNamePath=" + string2 + ", index is not number index=" + strPoll, true);
                    }
                    obj3 = jSONArray3.get(Integer.parseInt(strPoll));
                }
            }
        }
        try {
            if (aKIViewModel.updateFields(aKAbilityRuntimeContext, jSONObject)) {
                return new AKAbilityFinishedResult(jSONObject);
            }
            return createErrorResult("iViewModel.updateFields result=false", true);
        } catch (Throwable th) {
            return createErrorResult("iViewModel.updateFields error=" + th.getMessage(), true);
        }
    }

    private void parseFieldNamePathQueue(String str, Queue<String> queue) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, " .[]", false);
        while (stringTokenizer.hasMoreTokens()) {
            queue.offer(stringTokenizer.nextToken());
        }
    }

    private AKAbilityErrorResult createErrorResult(String str, boolean z) {
        Log.e(getClass().getSimpleName(), str);
        return new AKAbilityErrorResult(new AKAbilityError(20000, str), z);
    }

    public static class Builder implements AKIBuilderAbility {
        @Override // com.taobao.android.abilitykit.AKIBuilderAbility
        public AKBaseAbility build(Object obj) {
            return new AKUpdateComponentAbility();
        }
    }
}
