package com.taobao.themis.kernel.ability.register;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public class ApiMeta {
    public AbilityMeta abilityMeta;
    public Method apiMethod;
    public String apiName;
    public Annotation[][] paramAnnotationArray;
    public Class<?>[] paramTypes;
    public boolean paramRequired = false;
    public boolean autoCallback = false;
}
