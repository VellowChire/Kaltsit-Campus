package com.mobile.auth;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.telephony.SubscriptionManager;

/* JADX INFO: loaded from: classes5.dex */
public class O00O0o00 {
    private static O00O0o00 O000000o;
    private static long O00000Oo;
    private O000000o O00000o0 = null;

    public static class O000000o {
        private int O000000o = -1;
        private int O00000Oo = -1;

        public int O000000o() {
            return this.O00000Oo;
        }
    }

    private O00O0o00() {
    }

    public static O00O0o00 O000000o() {
        if (O000000o == null) {
            O000000o = new O00O0o00();
        }
        return O000000o;
    }

    private void O000000o(Context context) {
        SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context.getApplicationContext());
        if (subscriptionManagerFrom != null) {
            try {
                if (this.O00000o0.O000000o == -1) {
                    this.O00000o0.O00000Oo = SubscriptionManager.getDefaultDataSubscriptionId();
                    O0O0O.O00000Oo("UMCTelephonyManagement", "android 7.0及以上手机getDefaultDataSubscriptionId适配成功: dataSubId = " + this.O00000o0.O00000Oo);
                    return;
                }
            } catch (Exception unused) {
                O0O0O.O000000o("UMCTelephonyManagement", "android 7.0及以上手机getDefaultDataSubscriptionId适配失败");
            }
            try {
                Object objInvoke = subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubId", new Class[0]).invoke(subscriptionManagerFrom, new Object[0]);
                if ((objInvoke instanceof Integer) || (objInvoke instanceof Long)) {
                    this.O00000o0.O00000Oo = ((Integer) objInvoke).intValue();
                    O0O0O.O00000Oo("UMCTelephonyManagement", "android 7.0以下手机getDefaultDataSubId适配成功: dataSubId = " + this.O00000o0.O00000Oo);
                    return;
                }
            } catch (Exception unused2) {
                O0O0O.O000000o("UMCTelephonyManagement", "readDefaultDataSubId-->getDefaultDataSubId 反射出错");
            }
            try {
                Object objInvoke2 = subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubscriptionId", new Class[0]).invoke(subscriptionManagerFrom, new Object[0]);
                if ((objInvoke2 instanceof Integer) || (objInvoke2 instanceof Long)) {
                    this.O00000o0.O00000Oo = ((Integer) objInvoke2).intValue();
                    O0O0O.O00000Oo("UMCTelephonyManagement", "反射getDefaultDataSubscriptionId适配成功: dataSubId = " + this.O00000o0.O00000Oo);
                }
            } catch (Exception unused3) {
                O0O0O.O000000o("UMCTelephonyManagement", "getDefaultDataSubscriptionId-->getDefaultDataSubscriptionId 反射出错");
            }
        }
    }

    private void O00000Oo(Context context) {
        O0O0O.O00000Oo("UMCTelephonyManagement", "readSimInfoDbStart");
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://telephony/siminfo"), new String[]{"_id", "sim_id"}, "sim_id>=?", new String[]{"0"}, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("sim_id"));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                        if (this.O00000o0.O000000o == -1 && this.O00000o0.O00000Oo != -1 && this.O00000o0.O00000Oo == i2) {
                            this.O00000o0.O000000o = i;
                            O0O0O.O00000Oo("UMCTelephonyManagement", "通过读取sim db获取数据流量卡的卡槽值：" + i);
                        }
                        if (this.O00000o0.O000000o == i) {
                            this.O00000o0.O00000Oo = i2;
                        }
                    }
                }
            } catch (Exception unused) {
                O0O0O.O000000o("UMCTelephonyManagement", "readSimInfoDb error");
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            O0O0O.O00000Oo("UMCTelephonyManagement", "readSimInfoDbEnd");
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public void O000000o(Context context, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis() - O00000Oo;
        if (jCurrentTimeMillis >= 5000 || jCurrentTimeMillis <= 0) {
            this.O00000o0 = new O000000o();
            if (z) {
                O000000o(context);
                if ((O0OO0Oo.O00000oO() || O0OO0Oo.O00000oo()) && O0OO0Oo.O00000o()) {
                    O0O0O.O00000Oo("UMCTelephonyManagement", "华为手机兼容性处理");
                    if (this.O00000o0.O00000Oo == 0 || this.O00000o0.O00000Oo == 1) {
                        if (this.O00000o0.O000000o == -1) {
                            O000000o o000000o = this.O00000o0;
                            o000000o.O000000o = o000000o.O00000Oo;
                        }
                        this.O00000o0.O00000Oo = -1;
                    }
                    if (this.O00000o0.O000000o != -1 || this.O00000o0.O00000Oo != -1) {
                        O00000Oo(context);
                    }
                }
                O00000Oo = System.currentTimeMillis();
            }
        }
    }

    public O000000o O00000Oo() {
        O000000o o000000o = this.O00000o0;
        return o000000o == null ? new O000000o() : o000000o;
    }
}
