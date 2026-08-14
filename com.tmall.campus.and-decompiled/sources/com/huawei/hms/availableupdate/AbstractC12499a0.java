package com.huawei.hms.availableupdate;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.a0 */
/* JADX INFO: compiled from: PromptDialogs.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12499a0 extends AbstractC12518o {

    /* JADX INFO: renamed from: com.huawei.hms.availableupdate.a0$a */
    /* JADX INFO: compiled from: PromptDialogs.java */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AbstractC12499a0.this.m56369d();
        }
    }

    public AbstractC12499a0() {
    }

    @Override // com.huawei.hms.availableupdate.AbstractC12518o
    /* JADX INFO: renamed from: g */
    public AlertDialog mo56292g() {
        AlertDialog.Builder builder = new AlertDialog.Builder(m56370e(), m56371f());
        builder.setMessage(mo56293h());
        builder.setPositiveButton(m56294i(), new a());
        return builder.create();
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo56293h();

    /* JADX INFO: renamed from: i */
    public int m56294i() {
        return ResourceLoaderUtil.getStringId("hms_confirm");
    }
}
