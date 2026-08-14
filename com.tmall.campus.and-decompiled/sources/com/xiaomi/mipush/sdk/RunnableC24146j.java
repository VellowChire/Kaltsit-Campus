package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.j */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC24146j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76011a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ EnumC24141e f76012a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f76013a;

    public RunnableC24146j(String str, Context context, EnumC24141e enumC24141e) {
        this.f76013a = str;
        this.f76011a = context;
        this.f76012a = enumC24141e;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strSubstring;
        if (TextUtils.isEmpty(this.f76013a)) {
            return;
        }
        String[] strArrSplit = this.f76013a.split("~");
        int length = strArrSplit.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                strSubstring = "";
                break;
            }
            String str = strArrSplit[i];
            if (!TextUtils.isEmpty(str) && str.startsWith("token:")) {
                strSubstring = str.substring(str.indexOf(SymbolExpUtil.SYMBOL_COLON) + 1);
                break;
            }
            i++;
        }
        if (TextUtils.isEmpty(strSubstring)) {
            AbstractC24090b.m83710a("ASSEMBLE_PUSH : receive incorrect token");
            return;
        }
        AbstractC24090b.m83710a("ASSEMBLE_PUSH : receive correct token");
        C24145i.m83976d(this.f76011a, this.f76012a, strSubstring);
        C24145i.m83970a(this.f76011a);
    }
}
