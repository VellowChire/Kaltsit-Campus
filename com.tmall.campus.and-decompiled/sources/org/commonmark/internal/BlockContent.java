package org.commonmark.internal;

/* JADX INFO: loaded from: classes8.dex */
public class BlockContent {
    public int lineCount = 0;

    /* JADX INFO: renamed from: sb */
    public final StringBuilder f78484sb = new StringBuilder();

    public void add(CharSequence charSequence) {
        if (this.lineCount != 0) {
            this.f78484sb.append('\n');
        }
        this.f78484sb.append(charSequence);
        this.lineCount++;
    }

    public String getString() {
        return this.f78484sb.toString();
    }
}
