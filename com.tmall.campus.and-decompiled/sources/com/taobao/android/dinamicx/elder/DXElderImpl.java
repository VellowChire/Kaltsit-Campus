package com.taobao.android.dinamicx.elder;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.taobao.android.dinamicx.IDXElderInterface;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.tbelder.TBElder;

/* JADX INFO: loaded from: classes6.dex */
public class DXElderImpl implements IDXElderInterface {
    private boolean isElder;
    private boolean isElderInit;

    public DXElderImpl(Context context) {
        try {
            LocalBroadcastManager.getInstance(context).registerReceiver(new BroadcastReceiver() { // from class: com.taobao.android.dinamicx.elder.DXElderImpl.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    DXElderImpl.this.isElder = TBElder.isElderFont();
                    DXLog.m78472d("DXElderImpl", "收到适老化的广播 isElder: " + DXElderImpl.this.isElder);
                }
            }, new IntentFilter("taobao.action.ACTION_TBELDER_VALUE_CHANGED"));
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.android.dinamicx.IDXElderInterface
    public boolean isElder() {
        if (this.isElderInit) {
            return this.isElder;
        }
        boolean zIsElderFont = TBElder.isElderFont();
        this.isElder = zIsElderFont;
        this.isElderInit = true;
        return zIsElderFont;
    }
}
