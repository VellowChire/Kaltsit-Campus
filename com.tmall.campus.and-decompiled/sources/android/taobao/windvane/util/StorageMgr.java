package android.taobao.windvane.util;

import android.os.Environment;

/* JADX INFO: loaded from: classes.dex */
public class StorageMgr {
    public static boolean checkSDCard() {
        try {
            String externalStorageState = Environment.getExternalStorageState();
            if (externalStorageState != null) {
                return externalStorageState.equals("mounted");
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
