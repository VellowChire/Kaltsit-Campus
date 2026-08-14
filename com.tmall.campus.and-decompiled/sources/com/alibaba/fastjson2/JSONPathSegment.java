package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONPath;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JSONPathSegment {
    public abstract void eval(JSONPath.Context context);

    public static final class SelfSegment extends JSONPathSegment {
        public static final SelfSegment INSTANCE = new SelfSegment();

        @Override // com.alibaba.fastjson2.JSONPathSegment
        public void eval(JSONPath.Context context) {
            Object obj;
            JSONPath.Context context2 = context.parent;
            if (context2 == null) {
                obj = context.root;
            } else {
                obj = context2.value;
            }
            context.value = obj;
        }
    }
}
