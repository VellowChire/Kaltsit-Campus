package com.taobao.tcommon.log;

import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FastFormatLog implements FormatLog {
    public final Object FORMAT_LOCK = new Object();
    public Formatter mFormatter;
    public StringBuilder mSB;

    public String fastFormat(String str, Object... objArr) {
        String strSubstring;
        synchronized (this.FORMAT_LOCK) {
            try {
                StringBuilder sb = this.mSB;
                if (sb == null) {
                    this.mSB = new StringBuilder(250);
                } else {
                    sb.setLength(0);
                }
                if (this.mFormatter == null) {
                    this.mFormatter = new Formatter(this.mSB, Locale.getDefault());
                }
                this.mFormatter.format(str, objArr);
                strSubstring = this.mSB.substring(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return strSubstring;
    }
}
