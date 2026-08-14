package com.taobao.orange;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.orange.aidl.OrangeCandidateCompareStub;
import com.taobao.orange.aidl.ParcelableCandidateCompare;
import com.taobao.orange.candidate.DefCandidateCompare;

/* JADX INFO: loaded from: classes6.dex */
public class OCandidate {
    public String clientVal;
    public ParcelableCandidateCompare compare;
    public String key;

    public OCandidate(@NonNull String str, String str2, @NonNull Class<? extends ICandidateCompare> cls) {
        if (TextUtils.isEmpty(str) || cls == null) {
            throw new IllegalArgumentException("key or compare is null");
        }
        this.key = str;
        this.clientVal = str2;
        try {
            this.compare = new OrangeCandidateCompareStub(cls.newInstance());
        } catch (Exception unused) {
            this.compare = new OrangeCandidateCompareStub(new DefCandidateCompare());
        }
    }

    public OCandidate(@NonNull String str, String str2, ParcelableCandidateCompare parcelableCandidateCompare) {
        if (TextUtils.isEmpty(str) || parcelableCandidateCompare == null) {
            throw new IllegalArgumentException("key or compare is null");
        }
        this.key = str;
        this.clientVal = str2;
        this.compare = parcelableCandidateCompare;
    }

    public String getKey() {
        return this.key;
    }

    public String getClientVal() {
        return this.clientVal;
    }

    public ParcelableCandidateCompare getCompare() {
        return this.compare;
    }

    public String toString() {
        ParcelableCandidateCompare parcelableCandidateCompare = this.compare;
        return String.format("%s=%s %s", this.key, this.clientVal, parcelableCandidateCompare instanceof OrangeCandidateCompareStub ? ((OrangeCandidateCompareStub) parcelableCandidateCompare).getName() : null);
    }

    public boolean compare(OCandidate oCandidate) {
        if (oCandidate == null) {
            return false;
        }
        if (this == oCandidate) {
            return true;
        }
        if (!this.key.equals(oCandidate.key)) {
            return false;
        }
        String str = this.clientVal;
        if (str == null ? oCandidate.clientVal == null : str.equals(oCandidate.clientVal)) {
            return ((OrangeCandidateCompareStub) this.compare).getRealClass() == ((OrangeCandidateCompareStub) oCandidate.compare).getRealClass();
        }
        return false;
    }
}
