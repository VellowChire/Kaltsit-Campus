package com.tmall.campus.launcher.mtop;

import java.lang.reflect.Field;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.init.InnerMtopInitTask;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: classes7.dex */
public class FixInnerMtopInitTask extends InnerMtopInitTask {
    private final BizFilterManager filterManager;

    public FixInnerMtopInitTask(BizFilterManager bizFilterManager) {
        this.filterManager = bizFilterManager;
    }

    public static void doFix(Mtop mtop, SessionInvalidProcessor sessionInvalidProcessor) {
        BizFilterManager bizFilterManager = new BizFilterManager(sessionInvalidProcessor);
        try {
            Field declaredField = mtop.getClass().getDeclaredField("initTask");
            declaredField.setAccessible(true);
            declaredField.set(mtop, new FixInnerMtopInitTask(bizFilterManager));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // mtopsdk.mtop.global.init.InnerMtopInitTask, mtopsdk.mtop.global.init.IMtopInitTask
    public void executeCoreTask(MtopConfig mtopConfig) {
        super.executeCoreTask(mtopConfig);
        mtopConfig.filterManager = this.filterManager;
    }

    @Override // mtopsdk.mtop.global.init.InnerMtopInitTask, mtopsdk.mtop.global.init.IMtopInitTask
    public void executeExtraTask(MtopConfig mtopConfig) {
        super.executeExtraTask(mtopConfig);
        mtopConfig.filterManager = this.filterManager;
    }
}
