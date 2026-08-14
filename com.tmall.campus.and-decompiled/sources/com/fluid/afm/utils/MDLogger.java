package com.fluid.afm.utils;

import com.fluid.afm.handler.EventHandlerManager;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes4.dex */
public class MDLogger {
    private static final String PREFIX_TAG = "markdown";

    /* JADX INFO: renamed from: i */
    public static void m55716i(String str, String str2) {
        EventHandlerManager.getLogHandler().mo55706i(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m55713e(String str, String str2) {
        EventHandlerManager.getLogHandler().mo55703e(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m55715e(String str, Throwable th) {
        EventHandlerManager.getLogHandler().mo55704e(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m55714e(String str, String str2, Throwable th) {
        EventHandlerManager.getLogHandler().mo55704e(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON + str2 + SymbolExpUtil.SYMBOL_COLON, th);
    }

    /* JADX INFO: renamed from: d */
    public static void m55712d(String str, String str2) {
        EventHandlerManager.getLogHandler().mo55702d(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    /* JADX INFO: renamed from: v */
    public static void m55717v(String str, String str2) {
        EventHandlerManager.getLogHandler().mo55707v(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m55718w(String str, String str2) {
        EventHandlerManager.getLogHandler().mo55708w(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m55719w(String str, Throwable th) {
        EventHandlerManager.getLogHandler().mo55708w(PREFIX_TAG, str + SymbolExpUtil.SYMBOL_COLON + th);
    }
}
