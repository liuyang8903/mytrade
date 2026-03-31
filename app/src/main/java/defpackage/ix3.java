package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import com.google.android.gms.internal.measurement.zzcl;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface ix3 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(lx3 lx3Var);

    void getAppInstanceId(lx3 lx3Var);

    void getCachedAppInstanceId(lx3 lx3Var);

    void getConditionalUserProperties(String str, String str2, lx3 lx3Var);

    void getCurrentScreenClass(lx3 lx3Var);

    void getCurrentScreenName(lx3 lx3Var);

    void getGmpAppId(lx3 lx3Var);

    void getMaxUserProperties(String str, lx3 lx3Var);

    void getTestFlag(lx3 lx3Var, int i);

    void getUserProperties(String str, String str2, boolean z, lx3 lx3Var);

    void initForTests(Map map);

    void initialize(u11 u11Var, zzcl zzclVar, long j);

    void isDataCollectionEnabled(lx3 lx3Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, lx3 lx3Var, long j);

    void logHealthData(int i, String str, u11 u11Var, u11 u11Var2, u11 u11Var3);

    void onActivityCreated(u11 u11Var, Bundle bundle, long j);

    void onActivityDestroyed(u11 u11Var, long j);

    void onActivityPaused(u11 u11Var, long j);

    void onActivityResumed(u11 u11Var, long j);

    void onActivitySaveInstanceState(u11 u11Var, lx3 lx3Var, long j);

    void onActivityStarted(u11 u11Var, long j);

    void onActivityStopped(u11 u11Var, long j);

    void performAction(Bundle bundle, lx3 lx3Var, long j);

    void registerOnMeasurementEventListener(nx3 nx3Var);

    void resetAnalyticsData(long j);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(u11 u11Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(nx3 nx3Var);

    void setInstanceIdProvider(px3 px3Var);

    void setMeasurementEnabled(boolean z, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, u11 u11Var, boolean z, long j);

    void unregisterOnMeasurementEventListener(nx3 nx3Var);
}
