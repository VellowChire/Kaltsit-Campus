package com.taobao.monitor.impl.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class Printer {

    /* JADX INFO: renamed from: sb */
    public final StringBuilder f71294sb = new StringBuilder();

    public Printer append(Object obj) {
        this.f71294sb.append(obj);
        return this;
    }

    public Printer tab() {
        this.f71294sb.append("\t");
        return this;
    }

    public Printer enter() {
        this.f71294sb.append("\n");
        return this;
    }

    public Printer writeTitle(String str) {
        StringBuilder sb = this.f71294sb;
        sb.append("****************************************** ");
        sb.append(str);
        sb.append(" *****************************************");
        sb.append("\n");
        return this;
    }

    public Printer createSection(String str) {
        StringBuilder sb = this.f71294sb;
        sb.append("+ --------------------------------------------------------------------------------------------");
        sb.append("\n");
        StringBuilder sb2 = this.f71294sb;
        sb2.append("| ");
        sb2.append(str);
        sb2.append(" :");
        sb2.append("\n");
        return this;
    }

    public Printer writeLineHeader() {
        StringBuilder sb = this.f71294sb;
        sb.append("| ");
        sb.append("  -> ");
        return this;
    }

    public Printer writeLine(String str, String str2) {
        StringBuilder sb = this.f71294sb;
        sb.append("| ");
        sb.append("  -> ");
        sb.append(str);
        sb.append("\t= ");
        sb.append(str2);
        sb.append("\n");
        return this;
    }

    public Printer writeEnding() {
        this.f71294sb.append("**********************************************************************************************");
        return this;
    }

    @NonNull
    public String toString() {
        return this.f71294sb.toString();
    }
}
