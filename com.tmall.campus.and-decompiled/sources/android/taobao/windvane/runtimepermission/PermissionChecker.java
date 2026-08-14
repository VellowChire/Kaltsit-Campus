package android.taobao.windvane.runtimepermission;

import android.content.Context;
import android.taobao.windvane.jsbridge.IPermissionDeniedCallBack;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.meishu.sdk.core.view.DownloadView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PermissionChecker {
    public static synchronized PermissionCheckTask buildPermissionTask(Context context, String[] strArr) {
        PermissionCheckTask permissionCheckTask;
        if (context == null) {
            throw new NullPointerException("context can not be null");
        }
        if (strArr == null || strArr.length == 0) {
            throw new NullPointerException("permissions can not be null");
        }
        permissionCheckTask = new PermissionCheckTask();
        permissionCheckTask.context = context;
        permissionCheckTask.permissions = strArr;
        return permissionCheckTask;
    }

    public static Map<String, String> checkPermissions(Context context, String[] strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                map.put(str, str.contains(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION) ? str : "android.permission." + str);
            }
        }
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            try {
                if (ContextCompat.checkSelfPermission(context, (String) map.get(str2)) != 0) {
                    map2.put(str2, "deny");
                } else {
                    map2.put(str2, "allow");
                }
            } catch (Throwable unused) {
            }
        }
        return map2;
    }

    public static class PermissionCheckTask {
        public Context context;
        public IPermissionDeniedCallBack permissionDeniedCallBack;
        public Runnable permissionGrantedRunnable;
        public String[] permissions;

        public PermissionCheckTask setTaskOnPermissionGranted(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("permissionGrantedRunnable is null");
            }
            this.permissionGrantedRunnable = runnable;
            return this;
        }

        public PermissionCheckTask setTaskOnPermissionDenied(IPermissionDeniedCallBack iPermissionDeniedCallBack) {
            this.permissionDeniedCallBack = iPermissionDeniedCallBack;
            return this;
        }

        public void execute() {
            ArrayList arrayList = new ArrayList();
            for (String str : this.permissions) {
                try {
                    if (ContextCompat.checkSelfPermission(this.context, str) != 0) {
                        arrayList.add(str);
                    }
                } catch (Throwable unused) {
                    this.permissionGrantedRunnable.run();
                    return;
                }
            }
            if (arrayList.size() == 0) {
                this.permissionGrantedRunnable.run();
            } else {
                this.permissionDeniedCallBack.onPermissionDenied(arrayList);
            }
        }
    }
}
