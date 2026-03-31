package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import defpackage.dw3;
import defpackage.fw3;
import defpackage.jz3;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class a3 extends dw3 implements jz3 {
    a3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // defpackage.jz3
    public final void E(zzaw zzawVar, zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzawVar);
        fw3.e(e, zzqVar);
        h(1, e);
    }

    @Override // defpackage.jz3
    public final void F(zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzqVar);
        h(4, e);
    }

    @Override // defpackage.jz3
    public final List G(String str, String str2, zzq zzqVar) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.e(e, zzqVar);
        Parcel g = g(16, e);
        ArrayList createTypedArrayList = g.createTypedArrayList(zzac.CREATOR);
        g.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.jz3
    public final void I(long j, String str, String str2, String str3) {
        Parcel e = e();
        e.writeLong(j);
        e.writeString(str);
        e.writeString(str2);
        e.writeString(str3);
        h(10, e);
    }

    @Override // defpackage.jz3
    public final void L(zzlc zzlcVar, zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzlcVar);
        fw3.e(e, zzqVar);
        h(2, e);
    }

    @Override // defpackage.jz3
    public final void N(zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzqVar);
        h(20, e);
    }

    @Override // defpackage.jz3
    public final List O(String str, String str2, boolean z, zzq zzqVar) {
        Parcel e = e();
        e.writeString(str);
        e.writeString(str2);
        fw3.d(e, z);
        fw3.e(e, zzqVar);
        Parcel g = g(14, e);
        ArrayList createTypedArrayList = g.createTypedArrayList(zzlc.CREATOR);
        g.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.jz3
    public final void Q(zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzqVar);
        h(18, e);
    }

    @Override // defpackage.jz3
    public final void R(zzac zzacVar, zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzacVar);
        fw3.e(e, zzqVar);
        h(12, e);
    }

    @Override // defpackage.jz3
    public final void j(zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzqVar);
        h(6, e);
    }

    @Override // defpackage.jz3
    public final void l(Bundle bundle, zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, bundle);
        fw3.e(e, zzqVar);
        h(19, e);
    }

    @Override // defpackage.jz3
    public final List m(String str, String str2, String str3, boolean z) {
        Parcel e = e();
        e.writeString(null);
        e.writeString(str2);
        e.writeString(str3);
        fw3.d(e, z);
        Parcel g = g(15, e);
        ArrayList createTypedArrayList = g.createTypedArrayList(zzlc.CREATOR);
        g.recycle();
        return createTypedArrayList;
    }

    @Override // defpackage.jz3
    public final byte[] p(zzaw zzawVar, String str) {
        Parcel e = e();
        fw3.e(e, zzawVar);
        e.writeString(str);
        Parcel g = g(9, e);
        byte[] createByteArray = g.createByteArray();
        g.recycle();
        return createByteArray;
    }

    @Override // defpackage.jz3
    public final String t(zzq zzqVar) {
        Parcel e = e();
        fw3.e(e, zzqVar);
        Parcel g = g(11, e);
        String readString = g.readString();
        g.recycle();
        return readString;
    }

    @Override // defpackage.jz3
    public final List y(String str, String str2, String str3) {
        Parcel e = e();
        e.writeString(null);
        e.writeString(str2);
        e.writeString(str3);
        Parcel g = g(17, e);
        ArrayList createTypedArrayList = g.createTypedArrayList(zzac.CREATOR);
        g.recycle();
        return createTypedArrayList;
    }
}
