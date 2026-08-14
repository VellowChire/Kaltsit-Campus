package org.android.agoo.assist.filter.operator;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import com.taobao.accs.utl.ALog;
import org.android.agoo.assist.AssistCallback;
import org.android.agoo.assist.filter.Operator;

/* JADX INFO: loaded from: classes8.dex */
public class XiaomiOperator extends Operator {
    @Override // org.android.agoo.assist.filter.Operator
    public void onPayload(String str) {
    }

    @Override // org.android.agoo.assist.filter.Operator
    public void onRegister(AssistCallback assistCallback) {
        try {
            ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128);
            assistCallback.onRegisterXiaomi(this.context, applicationInfo.metaData.getString("org.android.agoo.xiaomi.app_id").replace("appid=", ""), applicationInfo.metaData.getString("org.android.agoo.xiaomi.app_key").replace("appkey=", ""));
        } catch (Exception e) {
            ALog.m78455e("XiaomiOperator", "onRegister", e, new Object[0]);
        }
    }

    @Override // org.android.agoo.assist.filter.Operator
    public void onToken(String str) {
        Intent intent = new Intent("com.taobao.android.mipush.token");
        intent.putExtra("token", str);
        this.context.sendBroadcast(intent);
    }
}
