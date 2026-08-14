package com.xiaomi.push;

import android.content.Context;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.xiaomi.push.dr */
/* JADX INFO: loaded from: classes8.dex */
public class C24259dr extends AbstractC24258dq {
    public C24259dr(Context context, int i) {
        super(context, i);
    }

    @Override // com.xiaomi.push.AbstractC24258dq
    /* JADX INFO: renamed from: a */
    public EnumC24353hh mo84447a() {
        return EnumC24353hh.Storage;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return AgooConstants.REPORT_DUPLICATE_FAIL;
    }

    @Override // com.xiaomi.push.AbstractC24258dq
    /* JADX INFO: renamed from: b */
    public String mo84449b() {
        return "ram:" + C24372i.m85417a() + SymbolExpUtil.SYMBOL_COMMA + "rom:" + C24372i.m85427b() + "|ramOriginal:" + C24372i.m85433c() + SymbolExpUtil.SYMBOL_COMMA + "romOriginal:" + C24372i.m85437d();
    }
}
