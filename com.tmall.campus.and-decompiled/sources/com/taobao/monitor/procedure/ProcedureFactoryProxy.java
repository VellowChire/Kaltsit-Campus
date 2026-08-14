package com.taobao.monitor.procedure;

/* JADX INFO: loaded from: classes6.dex */
public class ProcedureFactoryProxy implements IProcedureFactory {
    public static ProcedureFactoryProxy PROXY = new ProcedureFactoryProxy();
    public IProcedureFactory real;

    public ProcedureFactoryProxy setReal(IProcedureFactory iProcedureFactory) {
        this.real = iProcedureFactory;
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedureFactory
    public IProcedure createProcedure(String str, ProcedureConfig procedureConfig) {
        IProcedureFactory iProcedureFactory = this.real;
        if (iProcedureFactory == null) {
            return IProcedure.DEFAULT;
        }
        return iProcedureFactory.createProcedure(str, procedureConfig);
    }
}
