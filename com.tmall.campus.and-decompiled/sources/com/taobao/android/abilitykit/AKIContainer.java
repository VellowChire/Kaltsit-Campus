package com.taobao.android.abilitykit;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface AKIContainer {
    Object getCurrentModel();

    boolean refresh(AKAbilityRuntimeContext aKAbilityRuntimeContext, JSONObject jSONObject);
}
