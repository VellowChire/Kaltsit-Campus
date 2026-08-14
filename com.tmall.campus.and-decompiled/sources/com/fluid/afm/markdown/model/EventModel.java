package com.fluid.afm.markdown.model;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class EventModel {
    public String content;
    public String type;
    public String url;
    public boolean visible;

    public EventModel(String str, String str2, String str3, boolean z) {
        this.type = str;
        this.url = str2;
        this.content = str3;
        this.visible = z;
    }

    @NonNull
    public String toString() {
        return "EventModel{type='" + this.type + DinamicTokenizer.TokenSQ + ", url='" + this.url + DinamicTokenizer.TokenSQ + ", content='" + this.content + DinamicTokenizer.TokenSQ + ", visible=" + this.visible + DinamicTokenizer.TokenRBR;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof EventModel)) {
            return false;
        }
        EventModel eventModel = (EventModel) obj;
        return this.visible == eventModel.visible && Objects.equals(this.type, eventModel.type) && Objects.equals(this.url, eventModel.url) && Objects.equals(this.content, eventModel.content);
    }
}
