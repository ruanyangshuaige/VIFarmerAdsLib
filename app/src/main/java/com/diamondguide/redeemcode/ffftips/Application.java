package com.diamondguide.redeemcode.ffftips;

import androidx.annotation.NonNull;

import com.vifarmer.ads.lib.BuildConfig;
import com.vifarmer.ads.lib.admob.Admob;
import com.vifarmer.ads.lib.ads.app_open_ads.AppOpenManager;
import com.vifarmer.ads.lib.application.AdsApplication;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application extends AdsApplication {
    ArrayList<String> turnOnConfig = new ArrayList<>(Arrays.asList());

    @Override
    public void onCreate() {
        super.onCreate();
        AppOpenManager.getInstance().disableAppResumeWithActivity(SplashActivity.class);
        Admob.getInstance().setTokenEventAdjust("");
    }

    @NonNull
    @Override
    public String getAppTokenAdjust() {
        return "";
    }

    @NonNull
    @Override
    public String getFacebookID() {
        return "";
    }

    @NonNull
    @Override
    public Boolean buildDebug() {
        return BuildConfig.DEBUG;
    }

    @NonNull
    @Override
    public Boolean getDebugTech() {
        return false;
    }

    @NonNull
    @Override
    public List<String> getListTurnOnRemoteKeys() {
        return turnOnConfig;
    }
}
