package com.huawei.hms.availableupdate;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.q */
/* JADX INFO: compiled from: CheckProgress.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12520q extends AbstractC12518o {
    @Override // com.huawei.hms.availableupdate.AbstractC12518o
    /* JADX INFO: renamed from: g */
    public AlertDialog mo56292g() {
        ProgressDialog progressDialog = new ProgressDialog(m56370e(), m56371f());
        progressDialog.setMessage(ResourceLoaderUtil.getString("hms_checking"));
        progressDialog.setCanceledOnTouchOutside(false);
        return progressDialog;
    }
}
