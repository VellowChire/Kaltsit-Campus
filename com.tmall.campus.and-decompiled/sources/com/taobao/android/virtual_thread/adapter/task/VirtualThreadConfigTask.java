package com.taobao.android.virtual_thread.adapter.task;

import com.taobao.android.virtual_thread.adapter.common.Constants;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.String2SetUtils;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import com.taobao.android.virtual_thread.stub.config.StubConfig;

/* JADX INFO: loaded from: classes6.dex */
public class VirtualThreadConfigTask implements Task {
    private static final String TAG = "VirtualThreadConfigTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public VirtualThreadConfigTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        StubConfig.setWorkThreadPoolConfig(String2SetUtils.string2Set(this.switcher.value(Constants.WORK_VIRTUAL_THREAD_POOL, this.strategy.workVirtualThreadConfig())));
        StubConfig.setStubToken(this.switcher.value(Constants.VIRTUAL_THREAD_EXP, this.strategy.virtualThreadDefaultValue() ? 1 : 0));
        Logger.m78509e(TAG, Constants.VIRTUAL_THREAD_EXP, Integer.valueOf(StubConfig.stubToken));
    }
}
