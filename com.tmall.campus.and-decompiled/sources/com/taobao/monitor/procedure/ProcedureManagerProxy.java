package com.taobao.monitor.procedure;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureManagerProxy implements IProcedureManager {
    public static ProcedureManagerProxy PROXY = new ProcedureManagerProxy();
    public IProcedureManager real;

    public ProcedureManagerProxy setReal(IProcedureManager iProcedureManager) {
        this.real = iProcedureManager;
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @Deprecated
    public IProcedure getCurrentActivityProcedure() {
        IProcedureManager iProcedureManager = this.real;
        if (iProcedureManager == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureManager.getCurrentActivityProcedure();
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getActivityProcedure(Activity activity) {
        IProcedureManager iProcedureManager = this.real;
        if (iProcedureManager == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureManager.getActivityProcedure(activity);
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @Deprecated
    public IProcedure getCurrentFragmentProcedure() {
        IProcedureManager iProcedureManager = this.real;
        if (iProcedureManager == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureManager.getCurrentFragmentProcedure();
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getFragmentProcedure(Fragment fragment) {
        IProcedureManager iProcedureManager = this.real;
        if (iProcedureManager == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureManager.getFragmentProcedure(fragment);
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getProcedure(View view) {
        IProcedureManager iProcedureManager = this.real;
        if (iProcedureManager == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureManager.getProcedure(view);
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getProcedure(String str) {
        IProcedureManager iProcedureManager = this.real;
        if (iProcedureManager == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureManager.getProcedure(str);
    }

    @Override // com.taobao.monitor.procedure.IProcedureManager
    @NonNull
    public IProcedure getLauncherProcedure() {
        IProcedureManager iProcedureManager = this.real;
        if (iProcedureManager == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureManager.getLauncherProcedure();
    }
}
