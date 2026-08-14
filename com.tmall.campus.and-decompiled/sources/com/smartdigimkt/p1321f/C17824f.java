package com.smartdigimkt.p1321f;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.util.Log;
import com.smartdigimkt.dlopt.api.ATApkDialogClickListener;
import com.smartdigimkt.dlopt.api.ATApkManager;
import com.smartdigimkt.p1327g.C17889o;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.InterfaceC17874b0;
import com.smartdigimkt.p1327g.RunnableC17885k;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.f.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17824f implements ATApkManager {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17874b0 f65950a;

    /* JADX INFO: renamed from: b */
    public final Context f65951b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f65952c = new ArrayList();

    public C17824f(Context context, C17839u c17839u) {
        this.f65950a = c17839u;
        this.f65951b = context;
        new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static void m76797a(C17824f c17824f, Context context, C17892r c17892r, String str, String str2, int i, ATApkDialogClickListener aTApkDialogClickListener) {
        c17824f.getClass();
        if (!(context instanceof Activity)) {
            Log.e("sdm_ApkDeveloperManager", "showDialog() failed. context must be activity.");
            return;
        }
        try {
            new AlertDialog.Builder(context).setMessage(str).setNegativeButton(m76796a(context, "btn_cancel", new Object[0]), new DialogInterfaceOnClickListenerC17822d(aTApkDialogClickListener)).setPositiveButton(str2, new DialogInterfaceOnClickListenerC17821c(c17824f, aTApkDialogClickListener, i, c17892r)).create().show();
        } catch (Throwable th) {
            Log.e("sdm_ApkDeveloperManager", "showDialog() >>> failed: " + th.getMessage());
        }
    }

    @Override // com.smartdigimkt.dlopt.api.ATApkManager
    public final void showOpenOrInstallAppDialog(ATApkDialogClickListener aTApkDialogClickListener) {
        Context context = this.f65951b;
        if (!(context instanceof Activity)) {
            Log.e("sdm_ApkDeveloperManager", "showOpenOrInstallAppDialog() failed. context must be activity.");
            return;
        }
        InterfaceC17874b0 interfaceC17874b0 = this.f65950a;
        if (interfaceC17874b0 == null) {
            Log.e("sdm_ApkDeveloperManager", "showOpenOrInstallAppDialog() >>> context: " + this.f65951b + " apkManager is null.");
            C19202e.m78157a().m78162a(new RunnableC17823e(aTApkDialogClickListener, 0));
            return;
        }
        C17820b c17820b = new C17820b(this, aTApkDialogClickListener, context);
        C17889o c17889o = ((C17839u) interfaceC17874b0).f65998o;
        if (c17889o == null || c17889o.f66122b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(5);
        arrayList.add(2);
        c17889o.f66123c.m78164b(new RunnableC17885k(c17889o, arrayList, 0, c17820b));
    }

    /* JADX INFO: renamed from: a */
    public static String m76796a(Context context, String str, Object... objArr) {
        if (context == null) {
            return "";
        }
        return context.getString(AbstractC19247k.m78322a(context, str, "string"), objArr);
    }
}
