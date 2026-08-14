package com.anythink.core.common.p118e;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.anythink.core.api.ATCommonConfig;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.network.adx.AdxATInitManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.core.common.e.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4573a {

    /* JADX INFO: renamed from: a */
    public static final int f11896a = -1;

    /* JADX INFO: renamed from: b */
    public static final int f11897b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f11898c = 2;

    /* JADX INFO: renamed from: d */
    public static final int f11899d = 3;

    /* JADX INFO: renamed from: f */
    private static volatile C4573a f11900f;

    /* JADX INFO: renamed from: e */
    private final String f11901e = "AdxSDKDetectManager";

    /* JADX INFO: renamed from: g */
    private final AtomicBoolean f11902g = new AtomicBoolean(false);

    private C4573a() {
    }

    /* JADX INFO: renamed from: a */
    public static C4573a m8374a() {
        if (f11900f == null) {
            synchronized (C4573a.class) {
                try {
                    if (f11900f == null) {
                        f11900f = new C4573a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11900f;
    }

    /* JADX INFO: renamed from: a */
    public static C4574b m8375a(Context context) {
        try {
            try {
                int i = AdxATInitManager.$r8$clinit;
                Object objInvoke = AdxATInitManager.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
                if (objInvoke != null && (objInvoke instanceof ATInitMediation)) {
                    try {
                        Class.forName(((ATInitMediation) objInvoke).getNetworkSDKClass());
                    } catch (Throwable th) {
                        String string = "There is a problem with the integrated AnyThink SDK:Adx aar is missing";
                        if (context != null) {
                            string = context.getResources().getString(C5202p.m14641a(context, "adx_sdk_check_tips_miss_sdk", "string"));
                            try {
                                string = String.format(string, "anythink");
                            } catch (Throwable unused) {
                            }
                        }
                        return new C4574b(2, string, th.getMessage());
                    }
                }
            } catch (Throwable th2) {
                String string2 = "There is a problem with the integrated AnyThink SDK:Adx Adapter is missing";
                if (context != null) {
                    string2 = context.getResources().getString(C5202p.m14641a(context, "adx_sdk_check_tips_miss_adapter", "string"));
                    try {
                        string2 = String.format(string2, "anythink");
                    } catch (Throwable unused2) {
                    }
                }
                return new C4574b(1, string2, th2.getMessage());
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m8377a(final Activity activity) {
        final C4574b c4574bM8375a;
        if (activity == null) {
            return;
        }
        C4569s.m8182b();
        if (!ATCommonConfig.isShowInitErrorTips || this.f11902g.get() || (c4574bM8375a = m8375a((Context) activity)) == null) {
            return;
        }
        activity.getWindow().getDecorView().post(new Runnable() { // from class: com.anythink.core.common.e.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String string = activity.getResources().getString(C5202p.m14641a(activity, "adx_sdk_check_tips_title", "string"));
                    String string2 = activity.getResources().getString(C5202p.m14641a(activity, "adx_sdk_check_tips_confirm", "string"));
                    Activity activity2 = activity;
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity2, C5202p.m14641a(activity2, "system_dialog", "style"));
                    builder.setTitle(string).setMessage(c4574bM8375a.f11909b).setCancelable(true).setPositiveButton(string2, new DialogInterface.OnClickListener() { // from class: com.anythink.core.common.e.a.1.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    AlertDialog alertDialogCreate = builder.create();
                    alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.anythink.core.common.e.a.1.2
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            C4573a.this.f11902g.set(true);
                        }
                    });
                    alertDialogCreate.show();
                } catch (Throwable unused) {
                }
            }
        });
    }
}
