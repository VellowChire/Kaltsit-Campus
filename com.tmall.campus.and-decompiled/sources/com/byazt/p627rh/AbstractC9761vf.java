package com.byazt.p627rh;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.rh.vf */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1182, 16})
public abstract class AbstractC9761vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f43884vf;

    public abstract String getAbTestId();

    public abstract String getChannel();

    public abstract Map<String, String> getCustomData();

    public abstract String getCustomSdkName();

    public abstract String getDiscount();

    public abstract String getEcpm();

    public abstract String getErrorMsg();

    public abstract String getLevelTag();

    public abstract int getReqBiddingType();

    public abstract String getRequestId();

    public abstract String getRitType();

    public abstract String getScenarioId();

    public abstract String getSdkName();

    public abstract String getSegmentId();

    public abstract String getSlotId();

    public abstract String getSubChannel();

    public abstract String getSubRitType();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f43884vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47017vf = m47017vf();
        this.f43884vf = pluginValueSetM47017vf;
        return pluginValueSetM47017vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47017vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(271006, C11189dt.m54925vf(new Supplier<Map<String, String>>() { // from class: com.byazt.rh.vf.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, String> get() {
                return AbstractC9761vf.this.getCustomData();
            }
        }));
        c7715vfM33669vf.m33677vf(271007, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.10
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getSdkName();
            }
        }));
        c7715vfM33669vf.m33677vf(271008, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.11
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getCustomSdkName();
            }
        }));
        c7715vfM33669vf.m33677vf(271009, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.12
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getSlotId();
            }
        }));
        c7715vfM33669vf.m33677vf(271010, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.13
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getLevelTag();
            }
        }));
        c7715vfM33669vf.m33677vf(271011, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.14
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getEcpm();
            }
        }));
        c7715vfM33669vf.m33677vf(271012, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.rh.vf.15
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9761vf.this.getReqBiddingType());
            }
        }));
        c7715vfM33669vf.m33677vf(271013, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.16
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getErrorMsg();
            }
        }));
        c7715vfM33669vf.m33677vf(271014, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.17
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getRequestId();
            }
        }));
        c7715vfM33669vf.m33677vf(271015, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getRitType();
            }
        }));
        c7715vfM33669vf.m33677vf(271016, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getSegmentId();
            }
        }));
        c7715vfM33669vf.m33677vf(271017, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getChannel();
            }
        }));
        c7715vfM33669vf.m33677vf(271018, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getSubChannel();
            }
        }));
        c7715vfM33669vf.m33677vf(271019, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getAbTestId();
            }
        }));
        c7715vfM33669vf.m33677vf(271020, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getScenarioId();
            }
        }));
        c7715vfM33669vf.m33677vf(271051, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getSubRitType();
            }
        }));
        c7715vfM33669vf.m33677vf(271052, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.rh.vf.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9761vf.this.getDiscount();
            }
        }));
        return c7715vfM33669vf.m33673a();
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            return null;
        }
        return values().sparseArray();
    }
}
