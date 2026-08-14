package com.taobao.android.dinamicx.expression.event;

/* JADX INFO: loaded from: classes6.dex */
public class DXRichTextLinkEvent extends DXEvent {
    private String link;

    public DXRichTextLinkEvent(long j) {
        super(j);
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }
}
