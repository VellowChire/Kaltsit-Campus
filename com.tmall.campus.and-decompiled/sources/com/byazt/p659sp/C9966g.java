package com.byazt.p659sp;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.byazt.p600qa.C9549fo;
import com.byazt.p659sp.C9976pw;
import com.byazt.p659sp.InterfaceC9962cz;
import com.byazt.p659sp.InterfaceC9975p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: renamed from: com.byazt.sp.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C9966g implements InterfaceC9962cz {

    /* JADX INFO: renamed from: a */
    public static final AbstractC9959a<Boolean> f44851a = new AbstractC9959a<Boolean>() { // from class: com.byazt.sp.g.1
        @Override // com.byazt.p659sp.AbstractC9959a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public Boolean mo48095vf(Object... objArr) {
            return Boolean.valueOf(C9983y.m48165vf((Context) objArr[0]));
        }
    };

    /* JADX INFO: renamed from: vf */
    public String f44852vf;

    /* JADX INFO: renamed from: com.byazt.sp.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 4, 147})
    public static class vf extends InterfaceC9962cz.vf {

        /* JADX INFO: renamed from: vf */
        public long f44854vf = 0;
    }

    /* JADX INFO: renamed from: i */
    private boolean m48112i(Context context) {
        if (context == null) {
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) != null) {
                this.f44852vf = "com.huawei.hwid";
            } else if (packageManager.getPackageInfo("com.huawei.hwid.tv", 0) != null) {
                this.f44852vf = "com.huawei.hwid.tv";
            } else {
                this.f44852vf = PackageConstants.SERVICES_PACKAGE_ALL_SCENE;
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m48114vf(Context context) {
        if (context == null) {
            return false;
        }
        return f44851a.m48094a(context).booleanValue();
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    /* JADX INFO: renamed from: a */
    public boolean mo48100a(Context context) {
        return m48112i(context);
    }

    @Override // com.byazt.p659sp.InterfaceC9962cz
    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public vf mo48101t(Context context) {
        vf vfVar = new vf();
        try {
            String string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            String string2 = Settings.Global.getString(context.getContentResolver(), "pps_track_limit");
            if (!TextUtils.isEmpty(string)) {
                vfVar.f44846a = string;
                vfVar.f44847t = Boolean.parseBoolean(string2);
                vfVar.f44854vf = 202003021704L;
                return vfVar;
            }
        } catch (Throwable th) {
            C9549fo.m45788vf(th);
        }
        Pair<String, Boolean> pairM48115w = m48115w(context);
        if (pairM48115w != null) {
            vfVar.f44846a = (String) pairM48115w.first;
            vfVar.f44847t = ((Boolean) pairM48115w.second).booleanValue();
            vfVar.f44854vf = m48113vf(context, this.f44852vf);
        }
        return vfVar;
    }

    /* JADX INFO: renamed from: vf */
    private static int m48113vf(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException e) {
            C9549fo.m45788vf(e);
            return 0;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    private Pair<String, Boolean> m48115w(Context context) {
        if (TextUtils.isEmpty(this.f44852vf)) {
            return null;
        }
        return (Pair) new C9976pw(context, new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(this.f44852vf), new C9976pw.a<InterfaceC9975p, Pair<String, Boolean>>() { // from class: com.byazt.sp.g.2
            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public InterfaceC9975p mo48103a(IBinder iBinder) {
                return InterfaceC9975p.vf.m48138vf(iBinder);
            }

            @Override // com.byazt.p659sp.C9976pw.a
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Pair<String, Boolean> mo48105vf(InterfaceC9975p interfaceC9975p) throws Exception {
                if (interfaceC9975p == null) {
                    return null;
                }
                return new Pair<>(interfaceC9975p.mo48137vf(), Boolean.valueOf(interfaceC9975p.mo48136a()));
            }
        }).m48140vf();
    }
}
