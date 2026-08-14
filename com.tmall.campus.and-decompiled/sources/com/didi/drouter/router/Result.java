package com.didi.drouter.router;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class Result extends DataExtras<Result> {
    public ResultAgent agent;
    public Fragment fragment;
    public boolean isActivityStarted;
    public Class<?> routerClass;
    public int routerSize;
    public View view;

    public Result(@NonNull Request primaryRequest, @NonNull Collection<Request> branchRequests, int size, RouterCallback callback) {
        this.agent = new ResultAgent(primaryRequest, branchRequests, this, callback);
        this.routerSize = size;
    }

    public boolean isActivityStarted() {
        return this.isActivityStarted;
    }
}
