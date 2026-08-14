package com.qumeng.advlib.open;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class JFIdentifierManager implements InterfaceC17427b {
    private static volatile JFIdentifierManager manager;
    private InterfaceC17427b iIdentifier;
    private String mOAID = "";

    private JFIdentifierManager() {
        this.iIdentifier = null;
        try {
            this.iIdentifier = new C17426a();
        } catch (Throwable unused) {
        }
    }

    public static JFIdentifierManager getInstance() {
        if (manager == null) {
            synchronized (JFIdentifierManager.class) {
                try {
                    if (manager == null) {
                        manager = new JFIdentifierManager();
                    }
                } finally {
                }
            }
        }
        return manager;
    }

    private boolean isSpecialVale(String str) {
        return str.equals("00000000000000000000000000000000") || str.equals("00000000-0000-0000-0000-000000000000");
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void acquireOAID(Context context) {
        InterfaceC17427b interfaceC17427b = this.iIdentifier;
        if (interfaceC17427b != null) {
            interfaceC17427b.acquireOAID(context);
        }
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void asyncAcquireOAID(Context context) {
        InterfaceC17427b interfaceC17427b = this.iIdentifier;
        if (interfaceC17427b != null) {
            interfaceC17427b.asyncAcquireOAID(context);
        }
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public String getOaid() {
        InterfaceC17427b interfaceC17427b = this.iIdentifier;
        return interfaceC17427b != null ? interfaceC17427b.getOaid() : this.mOAID;
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void setIsCanUseOaid(Context context, boolean z) {
        InterfaceC17427b interfaceC17427b = this.iIdentifier;
        if (interfaceC17427b != null) {
            interfaceC17427b.setIsCanUseOaid(context, z);
        }
    }

    @Override // com.qumeng.advlib.open.InterfaceC17427b
    public void setOaid(String str) {
        InterfaceC17427b interfaceC17427b = this.iIdentifier;
        if (interfaceC17427b != null) {
            interfaceC17427b.setOaid(str);
        } else {
            if (TextUtils.isEmpty(str) || isSpecialVale(str) || !TextUtils.isEmpty(this.mOAID)) {
                return;
            }
            this.mOAID = str;
        }
    }
}
