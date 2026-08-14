package com.taobao.monitor.procedure;

/* JADX INFO: loaded from: classes6.dex */
public interface IProcedureGroup extends IProcedure {
    void addSubProcedure(IProcedure iProcedure);

    void removeSubProcedure(IProcedure iProcedure);
}
