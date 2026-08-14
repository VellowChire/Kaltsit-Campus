package com.taobao.android.weex_ability.mtop;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MUSMtopPrefetchManager {
    private static MUSMtopPrefetchManager INSTANCE = new MUSMtopPrefetchManager();
    private MUSMtopPrefetchHandler handler;

    public interface MUSMtopPrefetchHandler {
        MUSMtopPrefetchResult getPrefetch(String str, JSONObject jSONObject);
    }

    public interface MUSMtopPrefetchResultCallback {
        void onCallback(JSONObject jSONObject);
    }

    private MUSMtopPrefetchManager() {
    }

    public static MUSMtopPrefetchManager getInstance() {
        return INSTANCE;
    }

    public void registerPrefetchHandler(MUSMtopPrefetchHandler mUSMtopPrefetchHandler) {
        this.handler = mUSMtopPrefetchHandler;
    }

    public MUSMtopPrefetchResult getResult(String str, JSONObject jSONObject) {
        MUSMtopPrefetchHandler mUSMtopPrefetchHandler = this.handler;
        if (mUSMtopPrefetchHandler != null) {
            return mUSMtopPrefetchHandler.getPrefetch(str, jSONObject);
        }
        return null;
    }

    public static class MUSMtopPrefetchResult {
        private MUSMtopPrefetchResultCallback callback;
        public JSONObject result = null;

        public void setCallback(MUSMtopPrefetchResultCallback mUSMtopPrefetchResultCallback) {
            this.callback = mUSMtopPrefetchResultCallback;
        }

        public MUSMtopPrefetchResultCallback getCallback() {
            return this.callback;
        }
    }
}
