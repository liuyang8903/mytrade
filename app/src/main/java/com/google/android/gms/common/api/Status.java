package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.l30;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.xe2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements xe2, ReflectedParcelable {
    private final int m;
    private final String n;
    private final PendingIntent o;
    private final ConnectionResult p;
    public static final Status q = new Status(-1);
    public static final Status r = new Status(0);
    public static final Status s = new Status(14);
    public static final Status t = new Status(8);
    public static final Status u = new Status(15);
    public static final Status v = new Status(16);
    public static final Status x = new Status(17);
    public static final Status w = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new e();

    Status(int i, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.m = i;
        this.n = str;
        this.o = pendingIntent;
        this.p = connectionResult;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.m == status.m && rx1.a(this.n, status.n) && rx1.a(this.o, status.o) && rx1.a(this.p, status.p);
    }

    public int hashCode() {
        return rx1.b(Integer.valueOf(this.m), this.n, this.o, this.p);
    }

    public ConnectionResult m0() {
        return this.p;
    }

    public int n0() {
        return this.m;
    }

    public String o0() {
        return this.n;
    }

    public boolean p0() {
        return this.o != null;
    }

    public boolean q0() {
        return this.m <= 0;
    }

    public final String r0() {
        String str = this.n;
        return str != null ? str : l30.a(this.m);
    }

    public String toString() {
        rx1.a c = rx1.c(this);
        c.a("statusCode", r0());
        c.a("resolution", this.o);
        return c.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, n0());
        pi2.t(parcel, 2, o0(), false);
        pi2.r(parcel, 3, this.o, i, false);
        pi2.r(parcel, 4, m0(), i, false);
        pi2.b(parcel, a);
    }

    public Status(int i) {
        this(i, (String) null);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i, String str) {
        this(i, str, (PendingIntent) null);
    }

    public Status(ConnectionResult connectionResult, String str, int i) {
        this(i, str, connectionResult.o0(), connectionResult);
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this(i, str, pendingIntent, null);
    }

    @Override // defpackage.xe2
    public Status c0() {
        return this;
    }
}
