package io.noties.markwon.ext.tasklist;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.commonmark.node.CustomBlock;

/* JADX INFO: loaded from: classes8.dex */
public class TaskListItem extends CustomBlock {
    private final boolean isDone;

    public TaskListItem(boolean z) {
        this.isDone = z;
    }

    public boolean isDone() {
        return this.isDone;
    }

    @Override // org.commonmark.node.Node
    @NonNull
    public String toString() {
        return "TaskListItem{isDone=" + this.isDone + DinamicTokenizer.TokenRBR;
    }
}
