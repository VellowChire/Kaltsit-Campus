package com.octopus.p1218ad;

import android.os.Bundle;
import com.octopus.p1218ad.internal.C17323x;
import com.octopus.p1218ad.internal.p1259b.C17225a;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public final class AdRequest {

    /* JADX INFO: renamed from: a */
    public static final String f62258a = C17225a.f63281a;

    /* JADX INFO: renamed from: b */
    private final C17225a.a f62259b;

    private AdRequest(Builder builder) {
        this.f62259b = builder.mImpl;
    }

    /* JADX INFO: renamed from: a */
    public C17225a.a m73422a() {
        return this.f62259b;
    }

    public static final class Builder {
        private final C17225a.a mImpl;

        public Builder() {
            C17225a.a aVar = new C17225a.a();
            this.mImpl = aVar;
            aVar.m74733b(AdRequest.f62258a);
        }

        public Builder addKeyword(String str) {
            this.mImpl.m74730a(str);
            return this;
        }

        public Builder addNetworkExtrasBundle(Class<? extends Object> cls, Bundle bundle) {
            this.mImpl.m74729a(cls, bundle);
            return this;
        }

        public Builder addTestDevice(String str) {
            this.mImpl.m74733b(str);
            return this;
        }

        public AdRequest build() {
            return new AdRequest(this);
        }

        public Builder setBirthday(Date date) {
            this.mImpl.m74731a(date);
            return this;
        }

        public Builder setContentUrl(String str) {
            C17323x.m75624a(str, (Object) "Content URL must be non-null.");
            C17323x.m75625a(str, (Object) "Content URL must be non-empty.");
            C17323x.m75627a(str.length() <= 512, "Content URL must not exceed %d in length.  Provided length was %d.", 512, Integer.valueOf(str.length()));
            this.mImpl.m74735c(str);
            return this;
        }

        public Builder setGender(int i) {
            this.mImpl.m74728a(i);
            return this;
        }

        public Builder setRequestAgent(String str) {
            this.mImpl.m74736d(str);
            return this;
        }

        public Builder tagForChildDirectedTreatment(boolean z) {
            this.mImpl.m74732a(z);
            return this;
        }

        public Builder setIsDesignedForFamilies(boolean z) {
            this.mImpl.m74734b(z);
            return this;
        }
    }
}
