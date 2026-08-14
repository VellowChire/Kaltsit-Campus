package mtopsdk.mtop.global.init;

import mtopsdk.mtop.global.MtopConfig;

/* JADX INFO: loaded from: classes8.dex */
public interface IMtopInitTask {
    void executeCoreTask(MtopConfig mtopConfig);

    void executeExtraTask(MtopConfig mtopConfig);
}
