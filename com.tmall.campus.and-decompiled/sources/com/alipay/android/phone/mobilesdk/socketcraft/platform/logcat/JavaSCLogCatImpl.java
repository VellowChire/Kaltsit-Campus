package com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat;

import androidx.exifinterface.media.ExifInterface;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Date;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class JavaSCLogCatImpl implements SCLogCatInterface {
    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void info(String str, String str2) {
        systemOut(getCommonPrefix(str, "I") + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void verbose(String str, String str2) {
        systemOut(getCommonPrefix(str, "V") + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void debug(String str, String str2) {
        systemOut(getCommonPrefix(str, "D") + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void warn(String str, String str2) {
        systemOut(getCommonPrefix(str, ExifInterface.LONGITUDE_WEST) + SymbolExpUtil.SYMBOL_COLON + str2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void warn(String str, Throwable th) {
        printLog(getCommonPrefix(str, ExifInterface.LONGITUDE_WEST), th);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void warn(String str, String str2, Throwable th) {
        printLog(getCommonPrefix(str, ExifInterface.LONGITUDE_WEST) + SymbolExpUtil.SYMBOL_COLON + str2, th);
    }

    private void systemOut(String str) {
        try {
            Object obj = System.class.getField("out").get(System.class);
            obj.getClass().getMethod("println", String.class).invoke(obj, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void error(String str, String str2) {
        printLog(getCommonPrefix(str, ExifInterface.LONGITUDE_EAST) + SymbolExpUtil.SYMBOL_COLON + str2, null);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void error(String str, Throwable th) {
        printLog(getCommonPrefix(str, ExifInterface.LONGITUDE_EAST), th);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void error(String str, String str2, Throwable th) {
        printLog(getCommonPrefix(str, ExifInterface.LONGITUDE_EAST) + SymbolExpUtil.SYMBOL_COLON + str2, th);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void printInfo(String str, String str2) {
        info(str, str2);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.platform.logcat.SCLogCatInterface
    public void printError(String str, Throwable th) {
        error(str, th);
    }

    private String getCommonPrefix(String str, String str2) {
        return new Date().toLocaleString() + TextNode.PADDING_TEXT + Thread.currentThread().getId() + TextNode.PADDING_TEXT + Thread.currentThread().getName() + TextNode.PADDING_TEXT + str2 + TextNode.PADDING_TEXT + str + TextNode.PADDING_TEXT;
    }

    private void printLog(String str, Throwable th) {
        if (th != null) {
            str = str + TextNode.PADDING_TEXT + exception2String(th);
        }
        systemOut(str);
    }

    public String exception2String(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            th.getClass().getMethod(String.format("%s%s%s", AtomString.ATOM_EXT_print, "Stack", "Trace"), PrintWriter.class).invoke(th, printWriter);
            printWriter.flush();
        } catch (Throwable unused) {
        }
        return stringWriter.toString();
    }
}
