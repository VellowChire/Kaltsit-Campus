package com.taobao.update.apk.history;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.taobao.update.framework.UpdateRuntime;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class ApkUpdateHistory {

    public static class Data implements Serializable {
        public String ext;
        public String fromVersion;
        public String toVersion;
    }

    public static Data getData() {
        String string = PreferenceManager.getDefaultSharedPreferences(UpdateRuntime.getContext()).getString("update_history", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return (Data) JSON.parseObject(string, Data.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void update(Data data) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(UpdateRuntime.getContext()).edit();
        editorEdit.putString("update_history", JSON.toJSONString(data));
        editorEdit.apply();
    }

    public static void reset() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(UpdateRuntime.getContext()).edit();
        editorEdit.remove("update_history");
        editorEdit.apply();
    }
}
