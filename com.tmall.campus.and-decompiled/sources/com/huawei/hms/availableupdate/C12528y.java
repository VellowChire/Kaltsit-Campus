package com.huawei.hms.availableupdate;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.y */
/* JADX INFO: compiled from: InstallConfirm.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12528y extends AbstractC12518o {

    /* JADX INFO: renamed from: c */
    public String f53087c = ResourceLoaderUtil.getString("hms_update_title");

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.y$a */
    /* JADX INFO: compiled from: InstallConfirm.java */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C12528y.this.m56369d();
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.y$b */
    /* JADX INFO: compiled from: InstallConfirm.java */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            C12528y.this.m56365a();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56383a(String str) {
        this.f53087c = str;
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12518o
    /* JADX INFO: renamed from: g */
    public AlertDialog mo56292g() {
        int stringId = ResourceLoaderUtil.getStringId("hms_update_message_new");
        int stringId2 = ResourceLoaderUtil.getStringId("hms_install");
        AlertDialog.Builder builder = new AlertDialog.Builder(m56370e(), m56371f());
        builder.setMessage(m56370e().getString(stringId, this.f53087c));
        builder.setPositiveButton(stringId2, new a());
        builder.setNegativeButton(ResourceLoaderUtil.getStringId("hms_cancel"), new b());
        return builder.create();
    }
}
