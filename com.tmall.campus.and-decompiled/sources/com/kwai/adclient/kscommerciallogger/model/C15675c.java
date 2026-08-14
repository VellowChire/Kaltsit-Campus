package com.kwai.adclient.kscommerciallogger.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwai.adclient.kscommerciallogger.C15669a;
import com.kwai.adclient.kscommerciallogger.C15672b;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.model.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15675c {
    private final C15676d aJR;
    private final BusinessType biz;
    private final String category;
    private final String eventId;
    private final JSONObject extraParam;
    private final JSONObject msg;
    private final SubBusinessType subBiz;
    private final String tag;

    public /* synthetic */ C15675c(a aVar, byte b) {
        this(aVar);
    }

    private C15675c(a aVar) {
        this.category = aVar.buW;
        this.biz = aVar.buX;
        this.subBiz = aVar.buY;
        this.tag = aVar.mTag;
        this.aJR = aVar.buZ;
        this.extraParam = aVar.bva;
        this.eventId = aVar.bvb;
        this.msg = aVar.msg == null ? new JSONObject() : aVar.msg;
    }

    /* JADX INFO: renamed from: Yi */
    public final String m71612Yi() {
        return this.category;
    }

    /* JADX INFO: renamed from: Yj */
    public final SubBusinessType m71613Yj() {
        return this.subBiz;
    }

    /* JADX INFO: renamed from: Yk */
    public final C15676d m71614Yk() {
        return this.aJR;
    }

    /* JADX INFO: renamed from: Yl */
    public final JSONObject m71615Yl() {
        return this.msg;
    }

    /* JADX INFO: renamed from: Ym */
    public final JSONObject m71616Ym() {
        return this.extraParam;
    }

    /* JADX INFO: renamed from: Yn */
    public final String m71617Yn() {
        return this.eventId;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            BusinessType businessType = this.biz;
            if (businessType != null) {
                jSONObject.put(C3719b.f5131l, businessType.value);
            }
            SubBusinessType subBusinessType = this.subBiz;
            if (subBusinessType != null) {
                jSONObject.put("sub_biz", subBusinessType.value);
            }
            jSONObject.put("tag", this.tag);
            C15676d c15676d = this.aJR;
            if (c15676d != null) {
                jSONObject.put("type", c15676d.getValue());
            }
            JSONObject jSONObject2 = this.msg;
            if (jSONObject2 != null) {
                jSONObject.put("msg", jSONObject2);
            }
            JSONObject jSONObject3 = this.extraParam;
            if (jSONObject3 != null) {
                jSONObject.put("extra_param", jSONObject3);
            }
            jSONObject.put(UTDataCollectorNodeColumn.EVENT_ID, this.eventId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.model.c$a */
    public static class a {
        private final String buW;
        private BusinessType buX;
        private SubBusinessType buY;
        private C15676d buZ;
        private JSONObject bva;
        private String bvb;
        private String mTag;
        private JSONObject msg;

        private a(@NonNull String str) {
            this.buW = str;
        }

        /* JADX INFO: renamed from: Yo */
        public static a m71618Yo() {
            return new a(ILoggerReporter.Category.ERROR_LOG);
        }

        /* JADX INFO: renamed from: Yp */
        public static a m71619Yp() {
            return new a(ILoggerReporter.Category.APM_LOG);
        }

        /* JADX INFO: renamed from: c */
        public final a m71632c(BusinessType businessType) {
            this.buX = businessType;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m71630b(SubBusinessType subBusinessType) {
            this.buY = subBusinessType;
            return this;
        }

        /* JADX INFO: renamed from: iK */
        public final a m71633iK(@NonNull String str) {
            this.mTag = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m71631b(C15676d c15676d) {
            this.buZ = c15676d;
            return this;
        }

        /* JADX INFO: renamed from: iL */
        public final a m71634iL(@NonNull String str) {
            this.bvb = str;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public final a m71628B(JSONObject jSONObject) {
            this.msg = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: Yq */
        public final C15675c m71629Yq() {
            if (C15669a.m71603Yf().isDebug()) {
                if (TextUtils.isEmpty(this.buW) || TextUtils.isEmpty(this.mTag) || TextUtils.isEmpty(this.bvb)) {
                    throw new IllegalArgumentException("param is error, please check it");
                }
                if (C15669a.m71603Yf().m71606Yh() && !C15672b.m71611iJ(this.bvb)) {
                    throw new IllegalArgumentException("event_id format error, please check it");
                }
            } else {
                if (TextUtils.isEmpty(this.buW) || TextUtils.isEmpty(this.mTag) || TextUtils.isEmpty(this.bvb)) {
                    return null;
                }
                if (C15669a.m71603Yf().m71606Yh() && !C15672b.m71611iJ(this.bvb)) {
                    return null;
                }
            }
            if (C15669a.m71603Yf().m71605Yg() != null) {
                this.bva = C15669a.m71603Yf().m71605Yg();
            }
            return new C15675c(this, (byte) 0);
        }
    }
}
