package com.beizi.fusion.asnp.common.p246v2.crash;

import android.text.TextUtils;
import com.beizi.fusion.InterfaceC6439ng;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import com.beizi.fusion.asnp.common.analyse2.base.model.Analyse2JsonLog;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeCrashLog extends Analyse2JsonLog {

    @InterfaceC6439ng(key = "affiliated")
    private String mAffiliated;

    @InterfaceC6439ng(key = "exception")
    private String mException;

    @InterfaceC6439ng(key = StrategyEventDBModel.COLUMN_EVENT_TIME)
    private final String mTime;

    public ScopeCrashLog(String str, String str2, String str3) {
        this.mException = str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = System.currentTimeMillis() + "";
        }
        this.mTime = str3;
        this.mAffiliated = str;
    }
}
