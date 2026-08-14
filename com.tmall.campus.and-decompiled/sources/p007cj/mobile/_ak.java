package p007cj.mobile;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import p007cj.mobile._cg;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class _ak {
    /* JADX INFO: renamed from: _a */
    public static _ch m401_a(_cf _cfVar, AdSlot adSlot, Error error) {
        if (TextUtils.isEmpty(adSlot.getPtgSlotID())) {
            Logger.m1205e("ptgSlotId 为空, 请确认AdSlot参数");
            error.onError(new AdErrorImpl(10008, "ptgSlotId 为空, 请确认AdSlot参数", (Object) null));
            return null;
        }
        _ch _chVarM400_a = m400_a(_cfVar, adSlot);
        if (_chVarM400_a != null && !_chVarM400_a.f504_c.isEmpty()) {
            return _chVarM400_a;
        }
        error.onError(new AdErrorImpl(10013, "No provider", (Object) null));
        return null;
    }

    /* JADX INFO: renamed from: _b */
    public static int m402_b(_cf _cfVar, AdSlot adSlot) {
        int i;
        String ptgSlotID = adSlot.getPtgSlotID();
        int iMo1122_e = adSlot.mo1122_e() + 1;
        synchronized (_cfVar.f493_e) {
            try {
                _cg _cgVar = _cfVar.f491_c;
                i = 0;
                if (_cgVar != null) {
                    Map map = (Map) _cgVar.f495_b.get(ptgSlotID);
                    if (map != null && !map.isEmpty()) {
                        while (true) {
                            if (iMo1122_e <= 10) {
                                List list = (List) map.get(Integer.valueOf(iMo1122_e));
                                if (list != null && !list.isEmpty()) {
                                    i = iMo1122_e;
                                    break;
                                }
                                iMo1122_e++;
                            } else {
                                break;
                            }
                        }
                    }
                }
            } finally {
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: _a */
    public static _ch m400_a(_cf _cfVar, AdSlot adSlot) {
        List<_ci> list;
        _ch _chVarM507_a;
        if (adSlot.mo1122_e() > 10) {
            return null;
        }
        String ptgSlotID = adSlot.getPtgSlotID();
        int iMo1122_e = adSlot.mo1122_e();
        synchronized (_cfVar.f493_e) {
            try {
                _cg _cgVar = _cfVar.f491_c;
                if (_cgVar == null) {
                    _chVarM507_a = _cf.m507_a();
                } else {
                    if (iMo1122_e != 0 && iMo1122_e != 1) {
                        Map map = (Map) _cgVar.f495_b.get(ptgSlotID);
                        list = map != null ? (List) map.get(Integer.valueOf(iMo1122_e)) : null;
                    } else {
                        list = (List) _cgVar.f494_a.get(ptgSlotID);
                    }
                    if (list == null) {
                        _chVarM507_a = _cf.m507_a();
                    } else {
                        _cj _cjVar = (_cj) _cfVar.f491_c.f498_e.get(ptgSlotID);
                        if (_cjVar == null) {
                            _chVarM507_a = null;
                        } else {
                            int i = _cjVar.f557_e;
                            boolean z = ((_cg.C1482_a) _cfVar.f491_c.f496_c.get(ptgSlotID)).f500_a;
                            Integer num = (Integer) _cfVar.f491_c.f497_d.get(ptgSlotID);
                            _ch _chVar = new _ch(i, z, num == null ? 0 : num.intValue(), ((_cg.C1482_a) _cfVar.f491_c.f496_c.get(ptgSlotID)).f501_b);
                            for (_ci _ciVar : list) {
                                if (_cfVar.f490_b.mo591_a(_ciVar)) {
                                    int i2 = _ciVar.f531_e;
                                    _chVar.f504_c.add(_ciVar);
                                }
                            }
                            _chVarM507_a = _chVar;
                        }
                    }
                }
            } finally {
            }
        }
        if (_chVarM507_a != null && !_chVarM507_a.f504_c.isEmpty()) {
            return _chVarM507_a;
        }
        int iM402_b = m402_b(_cfVar, adSlot);
        if (iM402_b <= 0) {
            return null;
        }
        adSlot.mo1121_d(iM402_b);
        return m400_a(_cfVar, adSlot);
    }
}
