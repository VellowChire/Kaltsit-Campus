package com.byazt.p293c;

import android.app.Fragment;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.p402h.C8093dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.C11042i;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.byazt.c.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 527, 16})
public class FragmentC7311vf extends Fragment {
    /* JADX INFO: renamed from: vf */
    public void m30667vf() {
        try {
            try {
                try {
                    startActivityForResult(m30664w(), 1000);
                } catch (Throwable unused) {
                    startActivityForResult(m30666t(), 1000);
                }
            } catch (Throwable unused2) {
                startActivityForResult(m30662dt(), 1000);
            }
        } catch (Throwable unused3) {
            startActivityForResult(m30665a(), 1000);
        }
    }

    /* JADX INFO: renamed from: a */
    public Intent m30665a() {
        Context contextM30663i = m30663i();
        if (contextM30663i == null) {
            return null;
        }
        String packageName = contextM30663i.getPackageName();
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            if (lowerCase.contains(C11042i.f50595t)) {
                Intent intent = new Intent();
                intent.putExtra("packageName", packageName);
                intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
                return intent;
            }
            if (lowerCase.contains("vivo")) {
                Intent intent2 = new Intent();
                intent2.putExtra("packagename", packageName);
                intent2.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity"));
                return intent2;
            }
            lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU);
        }
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + contextM30663i.getPackageName()));
    }

    /* JADX INFO: renamed from: i */
    private Context m30663i() {
        Context contextM42238k = C9018t.m42238k();
        return (contextM42238k != null || getActivity() == null || getActivity().isFinishing()) ? contextM42238k : getActivity().getApplicationContext();
    }

    /* JADX INFO: renamed from: t */
    public Intent m30666t() {
        Context contextM30663i = m30663i();
        if (contextM30663i == null) {
            return null;
        }
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + contextM30663i.getPackageName()));
    }

    /* JADX INFO: renamed from: w */
    private Intent m30664w() {
        Context contextM30663i = m30663i();
        if (contextM30663i == null) {
            return null;
        }
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        String packageName = contextM30663i.getPackageName();
        intent.putExtra("package", packageName);
        intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
        intent.putExtra("app_package", packageName);
        int i = contextM30663i.getApplicationInfo().uid;
        intent.putExtra("uid", i);
        intent.putExtra("app_uid", i);
        return intent;
    }

    /* JADX INFO: renamed from: dt */
    public static Intent m30662dt() {
        return new Intent("android.settings.APPLICATION_SETTINGS");
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (C8093dt.m36342vf()) {
            C8093dt.m36341vf(true);
        } else {
            C8093dt.m36341vf(false);
        }
    }
}
