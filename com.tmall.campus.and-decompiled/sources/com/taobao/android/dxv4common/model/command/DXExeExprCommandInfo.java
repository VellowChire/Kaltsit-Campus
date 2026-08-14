package com.taobao.android.dxv4common.model.command;

/* JADX INFO: loaded from: classes6.dex */
public class DXExeExprCommandInfo extends DXCommandInfo {
    private int exprIndex;

    public DXExeExprCommandInfo(int i) {
        this.commandType = (short) 1;
        this.exprIndex = i;
    }

    public int getExprIndex() {
        return this.exprIndex;
    }
}
