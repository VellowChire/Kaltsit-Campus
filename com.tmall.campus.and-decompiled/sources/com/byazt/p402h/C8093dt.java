package com.byazt.p402h;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import com.byazt.p293c.FragmentC7311vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p669t.InterfaceC10084h;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1449ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.h.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 417, 71})
public class C8093dt {

    /* JADX INFO: renamed from: a */
    public static List<InterfaceC10084h> f34968a = new ArrayList();

    /* JADX INFO: renamed from: dt */
    public static AlertDialog f34969dt = null;

    /* JADX INFO: renamed from: t */
    public static FragmentC7311vf f34970t = null;

    /* JADX INFO: renamed from: vf */
    public static final String f34971vf = "dt";

    /* JADX INFO: renamed from: vf */
    public static boolean m36342vf() {
        try {
            return m36337a();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m36337a() {
        return ((NotificationManager) C9018t.m42238k().getSystemService(RemoteMessageConst.NOTIFICATION)).areNotificationsEnabled();
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m36341vf(boolean z) {
        try {
            AlertDialog alertDialog = f34969dt;
            if (alertDialog != null) {
                alertDialog.cancel();
                f34969dt = null;
            }
            for (InterfaceC10084h interfaceC10084h : f34968a) {
                if (interfaceC10084h != null) {
                    if (z) {
                        interfaceC10084h.mo46332vf();
                    } else {
                        interfaceC10084h.mo46331a();
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m36340vf(@NonNull final Activity activity, @NonNull final InterfaceC10084h interfaceC10084h) {
        if (interfaceC10084h == null) {
            return;
        }
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    f34968a.add(interfaceC10084h);
                    AlertDialog alertDialog = f34969dt;
                    if (alertDialog == null || !alertDialog.isShowing()) {
                        f34969dt = new AlertDialog.Builder(activity).setTitle("设置").setMessage("为了您能在方便地在通知栏控制下载任务，请到设置中开启通知，如果不需要可直接下载").setPositiveButton("去设置", new DialogInterface.OnClickListener() { // from class: com.byazt.h.dt.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                C8093dt.m36336a(activity, interfaceC10084h);
                                dialogInterface.cancel();
                                AlertDialog unused = C8093dt.f34969dt = null;
                            }
                        }).setNegativeButton("立即下载", new DialogInterface.OnClickListener() { // from class: com.byazt.h.dt.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                C8093dt.m36341vf(false);
                            }
                        }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.byazt.h.dt.1
                            @Override // android.content.DialogInterface.OnKeyListener
                            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                                if (i != 4) {
                                    return false;
                                }
                                if (keyEvent.getAction() == 1) {
                                    C8093dt.m36341vf(false);
                                }
                                return true;
                            }
                        }).setCancelable(false).show();
                    }
                    return;
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                m36341vf(false);
                return;
            }
        }
        interfaceC10084h.mo46331a();
    }

    /* JADX INFO: renamed from: a */
    public static void m36336a(@NonNull Activity activity, @NonNull InterfaceC10084h interfaceC10084h) {
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    FragmentManager fragmentManager = activity.getFragmentManager();
                    String str = f34971vf;
                    FragmentC7311vf fragmentC7311vf = (FragmentC7311vf) fragmentManager.findFragmentByTag(str);
                    f34970t = fragmentC7311vf;
                    if (fragmentC7311vf == null) {
                        f34970t = new FragmentC7311vf();
                        fragmentManager.beginTransaction().add(f34970t, str).commitAllowingStateLoss();
                        try {
                            fragmentManager.executePendingTransactions();
                        } catch (Throwable th) {
                            C8826qa.m41139vf(th);
                        }
                    }
                    f34970t.m30667vf();
                    return;
                }
            } catch (Throwable th2) {
                try {
                    C8826qa.m41139vf(th2);
                    interfaceC10084h.mo46332vf();
                    return;
                } catch (Throwable th3) {
                    C8826qa.m41139vf(th3);
                    return;
                }
            }
        }
        interfaceC10084h.mo46332vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m36339vf(int i) {
        if (Build.VERSION.SDK_INT < 33 || C8187vf.m37102vf(i).m37110a("enable_target_34") <= 0 || m36342vf()) {
            return;
        }
        Context contextM42238k = C9018t.m42238k();
        try {
            Intent intent = new Intent(contextM42238k, (Class<?>) DownloadHandleNotificationActivity.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_REQUEST_PERMISSION");
            intent.addFlags(268435456);
            contextM42238k.startActivity(intent);
        } catch (Throwable th) {
            C8763vf.m40737i(f34971vf, "requestNotificationPermissionError2:".concat(String.valueOf(th)));
        }
    }
}
