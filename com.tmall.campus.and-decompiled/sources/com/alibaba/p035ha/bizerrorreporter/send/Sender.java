package com.alibaba.p035ha.bizerrorreporter.send;

import android.content.Context;
import android.util.Log;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.p035ha.bizerrorreporter.BizErrorBuilder;
import com.alibaba.p035ha.bizerrorreporter.BizErrorConstants;
import com.alibaba.p035ha.bizerrorreporter.BizErrorReporter;
import com.alibaba.p035ha.bizerrorreporter.BizErrorSampling;
import com.alibaba.p035ha.bizerrorreporter.module.BizErrorModule;
import com.alibaba.p035ha.bizerrorreporter.module.SendModule;

/* JADX INFO: loaded from: classes2.dex */
public class Sender implements Runnable {
    BizErrorModule bizErrorModule;
    Context mContext;

    public Sender(Context context, BizErrorModule bizErrorModule) {
        this.mContext = context;
        this.bizErrorModule = bizErrorModule;
    }

    @Override // java.lang.Runnable
    public void run() {
        SendModule sendModuleBuild;
        try {
            if (this.bizErrorModule.businessType == null) {
                Log.i(BizErrorConstants.LOGTAG, "business type cannot null");
                return;
            }
            if ((BizErrorReporter.getInstance().sampling == null || canSend().booleanValue()) && (sendModuleBuild = new BizErrorBuilder().build(this.mContext, this.bizErrorModule)) != null) {
                Integer num = sendModuleBuild.eventId;
                if (SendService.getInstance().sendRequest(null, System.currentTimeMillis(), sendModuleBuild.businessType, num.intValue(), sendModuleBuild.sendFlag, sendModuleBuild.sendContent, sendModuleBuild.aggregationType, null).booleanValue()) {
                    Log.i(BizErrorConstants.LOGTAG, "send business err success");
                } else {
                    Log.i(BizErrorConstants.LOGTAG, "send business err failure");
                }
            }
        } catch (Exception e) {
            Log.e(BizErrorConstants.LOGTAG, "send business err happen ", e);
        }
    }

    private Boolean canSend() {
        BizErrorSampling bizErrorSampling = BizErrorReporter.getInstance().sampling;
        int randomNumber = getRandomNumber(0, 10000);
        if (bizErrorSampling == BizErrorSampling.OneTenth) {
            if (randomNumber >= 0 && randomNumber < 1000) {
                return Boolean.TRUE;
            }
        } else if (bizErrorSampling == BizErrorSampling.OnePercent) {
            if (randomNumber >= 0 && randomNumber < 100) {
                return Boolean.TRUE;
            }
        } else if (bizErrorSampling == BizErrorSampling.OneThousandth) {
            if (randomNumber >= 0 && randomNumber < 10) {
                return Boolean.TRUE;
            }
        } else if (bizErrorSampling == BizErrorSampling.OneTenThousandth) {
            if (randomNumber >= 0 && randomNumber < 1) {
                return Boolean.TRUE;
            }
        } else {
            if (bizErrorSampling == BizErrorSampling.Zero) {
                return Boolean.FALSE;
            }
            if (bizErrorSampling == BizErrorSampling.All) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    private int getRandomNumber(int i, int i2) {
        try {
            return i + ((int) (Math.random() * ((double) ((i2 - i) + 1))));
        } catch (Exception e) {
            Log.e(BizErrorConstants.LOGTAG, "get random number err", e);
            return 0;
        }
    }
}
