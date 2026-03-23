package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.zzcl;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ch3 extends zf3 implements eh3 {
    ch3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // defpackage.eh3
    public final void beginAdUnitExposure(String str, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeLong(j);
        h(23, e);
    }

    @Override // defpackage.eh3
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        bg3.e(e, bundle);
        h(9, e);
    }

    @Override // defpackage.eh3
    public final void endAdUnitExposure(String str, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeLong(j);
        h(24, e);
    }

    @Override // defpackage.eh3
    public final void generateEventId(hh3 hh3Var) {
        Parcel e = e();
        bg3.f(e, hh3Var);
        h(22, e);
    }

    @Override // defpackage.eh3
    public final void getCachedAppInstanceId(hh3 hh3Var) {
        Parcel e = e();
        bg3.f(e, hh3Var);
        h(19, e);
    }

    @Override // defpackage.eh3
    public final void getConditionalUserProperties(String str, String str2, hh3 hh3Var) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        bg3.f(e, hh3Var);
        h(10, e);
    }

    @Override // defpackage.eh3
    public final void getCurrentScreenClass(hh3 hh3Var) {
        Parcel e = e();
        bg3.f(e, hh3Var);
        h(17, e);
    }

    @Override // defpackage.eh3
    public final void getCurrentScreenName(hh3 hh3Var) {
        Parcel e = e();
        bg3.f(e, hh3Var);
        h(16, e);
    }

    @Override // defpackage.eh3
    public final void getGmpAppId(hh3 hh3Var) {
        Parcel e = e();
        bg3.f(e, hh3Var);
        h(21, e);
    }

    @Override // defpackage.eh3
    public final void getMaxUserProperties(String str, hh3 hh3Var) {
        Parcel e = e();
        e.writeString(str);
        bg3.f(e, hh3Var);
        h(6, e);
    }

    @Override // defpackage.eh3
    public final void getUserProperties(String str, String str2, boolean z, hh3 hh3Var) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        bg3.d(e, z);
        bg3.f(e, hh3Var);
        h(5, e);
    }

    @Override // defpackage.eh3
    public final void initialize(ix0 ix0Var, zzcl zzclVar, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        bg3.e(e, zzclVar);
        e.writeLong(j);
        h(1, e);
    }

    @Override // defpackage.eh3
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        bg3.e(e, bundle);
        bg3.d(e, z);
        bg3.d(e, z2);
        e.writeLong(j);
        h(2, e);
    }

    @Override // defpackage.eh3
    public final void logHealthData(int i, String str, ix0 ix0Var, ix0 ix0Var2, ix0 ix0Var3) {
        Parcel e = e();
        e.writeInt(5);
        e.writeString(str);
        bg3.f(e, ix0Var);
        bg3.f(e, ix0Var2);
        bg3.f(e, ix0Var3);
        h(33, e);
    }

    @Override // defpackage.eh3
    public final void onActivityCreated(ix0 ix0Var, Bundle bundle, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        bg3.e(e, bundle);
        e.writeLong(j);
        h(27, e);
    }

    @Override // defpackage.eh3
    public final void onActivityDestroyed(ix0 ix0Var, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        e.writeLong(j);
        h(28, e);
    }

    @Override // defpackage.eh3
    public final void onActivityPaused(ix0 ix0Var, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        e.writeLong(j);
        h(29, e);
    }

    @Override // defpackage.eh3
    public final void onActivityResumed(ix0 ix0Var, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        e.writeLong(j);
        h(30, e);
    }

    @Override // defpackage.eh3
    public final void onActivitySaveInstanceState(ix0 ix0Var, hh3 hh3Var, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        bg3.f(e, hh3Var);
        e.writeLong(j);
        h(31, e);
    }

    @Override // defpackage.eh3
    public final void onActivityStarted(ix0 ix0Var, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        e.writeLong(j);
        h(25, e);
    }

    @Override // defpackage.eh3
    public final void onActivityStopped(ix0 ix0Var, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        e.writeLong(j);
        h(26, e);
    }

    @Override // defpackage.eh3
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel e = e();
        bg3.e(e, bundle);
        e.writeLong(j);
        h(8, e);
    }

    @Override // defpackage.eh3
    public final void setCurrentScreen(ix0 ix0Var, String str, String str2, long j) {
        Parcel e = e();
        bg3.f(e, ix0Var);
        e.writeString(str);
        e.writeString(str2);
        e.writeLong(j);
        h(15, e);
    }

    @Override // defpackage.eh3
    public final void setDataCollectionEnabled(boolean z) {
        Parcel e = e();
        bg3.d(e, z);
        h(39, e);
    }

    @Override // defpackage.eh3
    public final void setUserProperty(String str, String str2, ix0 ix0Var, boolean z, long j) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        bg3.f(e, ix0Var);
        bg3.d(e, z);
        e.writeLong(j);
        h(4, e);
    }
}
