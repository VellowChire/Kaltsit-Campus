package com.mobile.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.mobile.auth.gatewayauth.ExceptionProcessor;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ApplySharedPref"})
public final class OO0OOo0 {
    public static String O000000o(Context context, String str) {
        try {
            try {
                return context.getSharedPreferences("cuAuthCacheName", 0).getString(str, "");
            } catch (Exception e) {
                OOO0OO0.O00000o(e.getMessage());
                return "";
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O000000o(Context context, String str, Long l) {
        try {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("cuAuthCacheName", 0).edit();
                editorEdit.putLong(str, l.longValue());
                editorEdit.commit();
            } catch (Exception e) {
                OOO0OO0.O00000o(e.getMessage());
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean O000000o(Context context, String str, String str2) {
        try {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("cuAuthCacheName", 0).edit();
                editorEdit.putString(str, str2);
                return editorEdit.commit();
            } catch (Exception e) {
                OOO0OO0.O00000o(e.getMessage());
                return false;
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static Long O00000Oo(Context context, String str) {
        long j = 0;
        try {
            try {
                j = context.getSharedPreferences("cuAuthCacheName", 0).getLong(str, 0L);
            } catch (Exception e) {
                OOO0OO0.O00000o(e.getMessage());
            }
            return Long.valueOf(j);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}
