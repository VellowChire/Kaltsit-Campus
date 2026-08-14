package android.taobao.windvane.runtimepermission;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PermissionProposer {
    public static PermissionRequestTask sCurrentPermissionRequestTask;

    public static synchronized PermissionRequestTask buildPermissionTask(Context context, String[] strArr) {
        PermissionRequestTask permissionRequestTask;
        if (context == null) {
            throw new NullPointerException("context can not be null");
        }
        if (strArr == null || strArr.length == 0) {
            throw new NullPointerException("permissions can not be null");
        }
        permissionRequestTask = new PermissionRequestTask();
        permissionRequestTask.context = context;
        permissionRequestTask.permissions = strArr;
        return permissionRequestTask;
    }

    public static void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionRequestTask permissionRequestTask = sCurrentPermissionRequestTask;
        if (permissionRequestTask != null) {
            permissionRequestTask.onPermissionGranted(verifyPermissions(iArr));
            sCurrentPermissionRequestTask = null;
        }
    }

    public static void onActivityResult(int i, int i2, Intent intent) {
        PermissionRequestTask permissionRequestTask = sCurrentPermissionRequestTask;
        permissionRequestTask.onPermissionGranted(Settings.canDrawOverlays(permissionRequestTask.getContext()));
        sCurrentPermissionRequestTask = null;
    }

    public static boolean verifyPermissions(int[] iArr) {
        if (iArr == null || iArr.length < 1) {
            return false;
        }
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    public static class PermissionRequestTask {
        public Context context;
        public String explain;
        public Runnable permissionDeniedRunnable;
        public Runnable permissionGrantedRunnable;
        public String[] permissions;
        public String title;

        public Context getContext() {
            return this.context;
        }

        public PermissionRequestTask setTitleStr(String str) {
            this.title = str;
            return this;
        }

        public PermissionRequestTask setRationalStr(String str) {
            this.explain = str;
            return this;
        }

        public PermissionRequestTask setTaskOnPermissionGranted(Runnable runnable) {
            if (runnable == null) {
                throw new NullPointerException("permissionGrantedRunnable is null");
            }
            this.permissionGrantedRunnable = runnable;
            return this;
        }

        public PermissionRequestTask setTaskOnPermissionDenied(Runnable runnable) {
            this.permissionDeniedRunnable = runnable;
            return this;
        }

        public void execute() {
            String[] strArr = this.permissions;
            if (strArr.length == 1 && strArr[0].equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                if (!Settings.canDrawOverlays(this.context)) {
                    Intent intent = new Intent();
                    intent.setClass(this.context, PermissionActivity.class);
                    intent.putExtra("permissions", this.permissions);
                    PermissionRequestTask unused = PermissionProposer.sCurrentPermissionRequestTask = this;
                    this.context.startActivity(intent);
                    return;
                }
                this.permissionGrantedRunnable.run();
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : this.permissions) {
                try {
                    if (ContextCompat.checkSelfPermission(this.context, str) != 0) {
                        arrayList.add(str);
                    }
                } catch (Throwable unused2) {
                    this.permissionGrantedRunnable.run();
                    return;
                }
            }
            if (arrayList.size() == 0) {
                this.permissionGrantedRunnable.run();
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClass(this.context, PermissionActivity.class);
            if (!(this.context instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            intent2.putExtra("permissions", this.permissions);
            intent2.putExtra("explain", this.explain);
            intent2.putExtra("title", this.title);
            PermissionRequestTask unused3 = PermissionProposer.sCurrentPermissionRequestTask = this;
            this.context.startActivity(intent2);
        }

        public void onPermissionGranted(boolean z) {
            if (z) {
                Runnable runnable = this.permissionGrantedRunnable;
                if (runnable != null) {
                    runnable.run();
                }
            } else {
                Runnable runnable2 = this.permissionDeniedRunnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
            destroy();
        }

        public final void destroy() {
            this.context = null;
            this.permissionGrantedRunnable = null;
            this.permissionDeniedRunnable = null;
        }
    }
}
