package com.taobao.android.nav;

import android.content.Intent;
import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes6.dex */
public class ProcessorChain implements Chain<NavProcessorNode> {
    private NavProcessorNode cntNode;
    private Intent mIntent;
    private ProcessorMonitor mProcessorMonitor;
    private String mSessionId;
    private NavProcessorNode startNode;

    private ProcessorChain() {
    }

    @Override // com.taobao.android.nav.Chain
    public ProcessorChain then(NavProcessorNode navProcessorNode) {
        this.cntNode.addNext(navProcessorNode);
        this.cntNode = navProcessorNode;
        return this;
    }

    public static ProcessorChain from(NavProcessorNode navProcessorNode) {
        ProcessorChain processorChain = new ProcessorChain();
        processorChain.startNode = navProcessorNode;
        processorChain.cntNode = navProcessorNode;
        processorChain.mProcessorMonitor = Nav.getProcessorMonitor();
        return processorChain;
    }

    public ProcessorChain with(Intent intent) {
        this.mIntent = intent;
        return this;
    }

    public ProcessorChain with(String str) {
        this.mSessionId = str;
        return this;
    }

    @Override // com.taobao.android.nav.Chain
    public boolean runWithNavContext(NavContext navContext) {
        boolean zExecute;
        Object th;
        for (NavProcessorNode next = this.startNode; next != null; next = next.getNext()) {
            if (navContext.isSkipFollowProcessors()) {
                traceIfNeed("isSkipFollowProcessors: true", navContext);
                return true;
            }
            try {
            } catch (Throwable th2) {
                zExecute = true;
                th = th2;
            }
            if (!next.skip() && next.filter(this.mIntent, navContext)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                zExecute = next.execute(this.mIntent, navContext);
                try {
                    traceIfNeed("NavProcessor exe after, name:", next.name(), "url:", this.mIntent.getData());
                    ProcessorMonitor processorMonitor = this.mProcessorMonitor;
                    if (processorMonitor != null) {
                        processorMonitor.monitor(navContext.getContext(), next.asNavProcessor(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    traceIfNeed("ProcessorChain", "node:" + next.name() + ";throwable:" + th);
                }
                if (!zExecute) {
                    traceIfNeed("ProcessorChain", "node:" + next.name() + " return false");
                    return false;
                }
            }
        }
        return true;
    }

    private void traceIfNeed(Object... objArr) {
        if (TextUtils.isEmpty(this.mSessionId)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.mSessionId);
        sb.append(TextNode.PADDING_TEXT);
        if (objArr != null) {
            for (Object obj : objArr) {
                sb.append(obj);
                sb.append(TextNode.PADDING_TEXT);
            }
        }
        TLog.loge("Nav", sb.toString());
    }
}
