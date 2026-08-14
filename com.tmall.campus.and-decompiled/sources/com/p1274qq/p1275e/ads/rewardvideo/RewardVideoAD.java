package com.p1274qq.p1275e.ads.rewardvideo;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.p1274qq.p1275e.ads.LiteAbstractAD;
import com.p1274qq.p1275e.comm.adevent.ADEvent;
import com.p1274qq.p1275e.comm.adevent.ADListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.listeners.NegativeFeedbackListener;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import com.p1274qq.p1275e.comm.p1276pi.NFBI;
import com.p1274qq.p1275e.comm.p1276pi.POFactory;
import com.p1274qq.p1275e.comm.p1276pi.RVADI;
import com.p1274qq.p1275e.comm.util.AdErrorConvertor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class RewardVideoAD extends LiteAbstractAD<RVADI> implements NFBI {
    public static final int REWARD_TYPE_PAGE = 1;
    public static final int REWARD_TYPE_VIDEO = 0;

    /* JADX INFO: renamed from: i */
    private final RewardVideoADListener f64740i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f64741j;

    /* JADX INFO: renamed from: k */
    private LoadAdParams f64742k;

    /* JADX INFO: renamed from: l */
    private ServerSideVerificationOptions f64743l;

    /* JADX INFO: renamed from: m */
    private final boolean f64744m;

    /* JADX INFO: renamed from: n */
    private final ADListenerAdapter f64745n;

    public static class ADListenerAdapter implements ADListener {

        /* JADX INFO: renamed from: a */
        private NegativeFeedbackListener f64746a;
        public RewardVideoADListener adListener;

        public ADListenerAdapter(RewardVideoADListener rewardVideoADListener) {
            this.adListener = rewardVideoADListener;
        }

        @Override // com.p1274qq.p1275e.comm.adevent.ADListener
        public void onADEvent(ADEvent aDEvent) {
            int type = aDEvent.getType();
            if (type == 100) {
                this.adListener.onADLoad();
            }
            if (type == 201) {
                this.adListener.onVideoCached();
                return;
            }
            if (type == 206) {
                this.adListener.onVideoComplete();
                return;
            }
            if (type == 304) {
                NegativeFeedbackListener negativeFeedbackListener = this.f64746a;
                if (negativeFeedbackListener != null) {
                    negativeFeedbackListener.onComplainSuccess();
                    return;
                }
                return;
            }
            switch (type) {
                case 102:
                    this.adListener.onADShow();
                    break;
                case 103:
                    this.adListener.onADExpose();
                    break;
                case 104:
                    HashMap map = new HashMap();
                    String str = (String) aDEvent.getParam(String.class);
                    if (str != null) {
                        map.put("transId", str);
                    }
                    Integer num = (Integer) aDEvent.getParam(1, Integer.class);
                    if (num != null) {
                        map.put(ServerSideVerificationOptions.ACTION, num);
                    }
                    String str2 = (String) aDEvent.getParam(2, String.class);
                    if (!TextUtils.isEmpty(str2)) {
                        map.put(IReward.DEV_EXT, str2);
                    }
                    this.adListener.onReward(map);
                    break;
                case 105:
                    this.adListener.onADClick();
                    break;
                case 106:
                    this.adListener.onADClose();
                    break;
                case 107:
                    this.adListener.onError(AdErrorConvertor.getAdError(aDEvent));
                    break;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m76179a(NegativeFeedbackListener negativeFeedbackListener) {
            this.f64746a = negativeFeedbackListener;
        }
    }

    public RewardVideoAD(Context context, String str, RewardVideoADListener rewardVideoADListener) {
        this(context, str, rewardVideoADListener, true);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RVADI mo76115a(Context context, POFactory pOFactory, String str, String str2, String str3) {
        return pOFactory.getRewardVideoADDelegate(context, str, str2, str3, this.f64745n);
    }

    public String getAdNetWorkName() {
        T t = this.f64599a;
        if (t != 0) {
            return ((RVADI) t).getAdNetWorkName();
        }
        m76120a("getAdNetWorkName");
        return null;
    }

    public int getRewardAdType() {
        T t = this.f64599a;
        if (t != 0) {
            return ((RVADI) t).getRewardAdType();
        }
        m76120a("getRewardAdType");
        return 0;
    }

    public int getVideoDuration() {
        T t = this.f64599a;
        if (t != 0) {
            return ((RVADI) t).getVideoDuration();
        }
        m76120a("getVideoDuration");
        return 0;
    }

    public boolean hasShown() {
        T t = this.f64599a;
        if (t != 0) {
            return ((RVADI) t).hasShown();
        }
        m76120a("hasShown");
        return false;
    }

    public void loadAD() {
        if (m76121a()) {
            if (!m76123b()) {
                this.f64741j = true;
                return;
            }
            T t = this.f64599a;
            if (t != 0) {
                ((RVADI) t).loadAD();
            } else {
                m76120a("loadAD");
            }
        }
    }

    public void setLoadAdParams(LoadAdParams loadAdParams) {
        this.f64742k = loadAdParams;
        T t = this.f64599a;
        if (t != 0) {
            ((RVADI) t).setLoadAdParams(loadAdParams);
        }
    }

    @Override // com.p1274qq.p1275e.comm.p1276pi.NFBI
    public void setNegativeFeedbackListener(NegativeFeedbackListener negativeFeedbackListener) {
        this.f64745n.m76179a(negativeFeedbackListener);
    }

    public void setServerSideVerificationOptions(ServerSideVerificationOptions serverSideVerificationOptions) {
        this.f64743l = serverSideVerificationOptions;
        T t = this.f64599a;
        if (t != 0) {
            ((RVADI) t).setServerSideVerificationOptions(serverSideVerificationOptions);
        }
    }

    public void showAD() {
        T t = this.f64599a;
        if (t != 0) {
            ((RVADI) t).showAD();
        } else {
            m76120a("showAD");
        }
    }

    public RewardVideoAD(Context context, String str, RewardVideoADListener rewardVideoADListener, boolean z) {
        this(rewardVideoADListener, z);
        m76117a(context, str);
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo76119a(RVADI rvadi) {
        rvadi.setVolumeOn(this.f64744m);
        rvadi.setLoadAdParams(this.f64742k);
        rvadi.setServerSideVerificationOptions(this.f64743l);
        if (this.f64741j) {
            loadAD();
        }
    }

    @Override // com.p1274qq.p1275e.ads.AbstractAD
    /* JADX INFO: renamed from: b */
    public void mo76122b(int i) {
        RewardVideoADListener rewardVideoADListener = this.f64740i;
        if (rewardVideoADListener != null) {
            rewardVideoADListener.onError(AdErrorConvertor.formatErrorCode(i));
        }
    }

    public void showAD(Activity activity) {
        T t = this.f64599a;
        if (t != 0) {
            ((RVADI) t).showAD(activity);
        } else {
            m76120a("showAD");
        }
    }

    public RewardVideoAD(Context context, String str, RewardVideoADListener rewardVideoADListener, boolean z, String str2) {
        this(rewardVideoADListener, z);
        m76118a(context, str, str2);
    }

    private RewardVideoAD(RewardVideoADListener rewardVideoADListener, boolean z) {
        this.f64742k = null;
        this.f64744m = z;
        this.f64740i = rewardVideoADListener;
        this.f64745n = new ADListenerAdapter(rewardVideoADListener);
    }
}
