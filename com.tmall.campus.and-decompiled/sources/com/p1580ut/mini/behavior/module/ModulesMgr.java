package com.p1580ut.mini.behavior.module;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.behavior.expression.ExpressionEvaluator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ModulesMgr {
    private static final String TAG = "ModulesMgr";
    public static final String UT_TAG = "ut_tag";
    private final Object Lock_Object;
    private ModulesConfig mModulesConfig;

    private ModulesMgr() {
        this.Lock_Object = new Object();
    }

    public static class SingletonHolder {
        private static ModulesMgr instance = new ModulesMgr();

        private SingletonHolder() {
        }
    }

    public static ModulesMgr getInstance() {
        return SingletonHolder.instance;
    }

    public void init(String str) {
        if (StringUtils.isEmpty(str)) {
            this.mModulesConfig = null;
            return;
        }
        try {
            this.mModulesConfig = (ModulesConfig) JSON.parseObject(str, ModulesConfig.class);
        } catch (Exception e) {
            Logger.m1867e(TAG, e, new Object[0]);
        }
    }

    public void init(ModulesConfig modulesConfig) {
        synchronized (this.Lock_Object) {
            this.mModulesConfig = modulesConfig;
        }
    }

    public Map<String, String> makeTag(Map<String, String> map) {
        synchronized (this.Lock_Object) {
            try {
                ModulesConfig modulesConfig = this.mModulesConfig;
                if (modulesConfig == null) {
                    return null;
                }
                List<Module> list = modulesConfig.moduleList;
                if (list != null) {
                    ArrayList arrayList = null;
                    for (Module module : list) {
                        if (ExpressionEvaluator.getInstance().evaluateData(module.data, map)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(module.name);
                        }
                    }
                    if (arrayList != null) {
                        String jSONString = "";
                        try {
                            jSONString = JSON.toJSONString(arrayList);
                        } catch (Exception unused) {
                        }
                        if (!jSONString.isEmpty()) {
                            HashMap map2 = new HashMap();
                            map2.put(UT_TAG, jSONString);
                            return map2;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
