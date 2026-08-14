package com.octopus.p1218ad.model;

import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class UserProfile {
    public final String age;
    public final String consumptionAbility;
    public final String gender;
    public final String interestTag;
    public final String maritalStatus;
    public final String occupation;

    public UserProfile(Builder builder) {
        this.age = builder.age;
        this.gender = builder.gender;
        this.occupation = builder.occupation;
        this.consumptionAbility = builder.consumptionAbility;
        this.maritalStatus = builder.maritalStatus;
        this.interestTag = builder.interestTag;
    }

    public static class Builder {
        public String age = "";
        public String gender = "";
        public String occupation = "";
        public String consumptionAbility = "";
        public String maritalStatus = "";
        public String interestTag = "";

        public Builder age(String str) {
            this.age = str;
            return this;
        }

        public Builder gender(String str) {
            this.gender = str;
            return this;
        }

        public Builder occupation(String str) {
            this.occupation = str;
            return this;
        }

        public Builder consumptionAbility(String str) {
            this.consumptionAbility = str;
            return this;
        }

        public Builder maritalStatus(String str) {
            this.maritalStatus = str;
            return this;
        }

        public Builder interestTag(String str) {
            this.interestTag = str;
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this);
        }
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("age", this.age);
            jSONObject.put("gender", this.gender);
            jSONObject.put("occupation", this.occupation);
            jSONObject.put("consumptionAbility", this.consumptionAbility);
            jSONObject.put("maritalStatus", this.maritalStatus);
            jSONObject.put("interestTag", this.interestTag);
            return jSONObject;
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return null;
        }
    }
}
