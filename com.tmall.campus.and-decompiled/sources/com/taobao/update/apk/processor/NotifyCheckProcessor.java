package com.taobao.update.apk.processor;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.update.apk.ApkUpdateContext;
import com.taobao.update.apk.MainUpdateData;
import com.taobao.update.framework.Processor;
import com.taobao.update.framework.UpdateRuntime;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class NotifyCheckProcessor implements Processor<ApkUpdateContext> {
    @Override // com.taobao.update.framework.Processor
    public void execute(ApkUpdateContext apkUpdateContext) {
        if (apkUpdateContext.skipUpdate()) {
            apkUpdateContext.success = false;
            apkUpdateContext.errorCode = -53;
            return;
        }
        if (apkUpdateContext.background && !apkUpdateContext.isForceUpdate()) {
            MainUpdateData mainUpdateData = apkUpdateContext.mainUpdate;
            int i = NotificationRecordStorage.get(mainUpdateData.version);
            int i2 = mainUpdateData.remindCount;
            if (i2 <= 0 || i >= i2) {
                apkUpdateContext.success = false;
                apkUpdateContext.errorCode = -52;
                apkUpdateContext.exceedUpdateTimes = Boolean.TRUE;
                return;
            }
            NotificationRecordStorage.update(mainUpdateData.version, i2);
        }
    }

    public static class NotificationRecordStorage {
        public static void update(String str, int i) {
            if (TextUtils.isEmpty(str) || i <= 0) {
                return;
            }
            int i2 = get(str);
            SharedPreferences.Editor editorEdit = getDatabase().edit();
            String key = getKey(str);
            if (i2 <= 0) {
                editorEdit.clear();
                editorEdit.putInt(key, 1);
            } else if (i2 < i) {
                editorEdit.putInt(key, i2 + 1);
            }
            editorEdit.commit();
        }

        public static int get(String str) {
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return getDatabase().getInt(getKey(str), -1);
        }

        public static String getKey(String str) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return str + new SimpleDateFormat(oOO000o.OooO00o, Locale.getDefault()).format(new Date());
        }

        public static SharedPreferences getDatabase() {
            return UpdateRuntime.getContext().getSharedPreferences("notification_record", 0);
        }
    }
}
