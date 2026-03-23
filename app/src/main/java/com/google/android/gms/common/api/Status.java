package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c52;
import defpackage.l20;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements c52, ReflectedParcelable {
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

    public ConnectionResult c0() {
        return this.p;
    }

    public int d0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.m == status.m && sp1.a(this.n, status.n) && sp1.a(this.o, status.o) && sp1.a(this.p, status.p);
    }

    public String g0() {
        return this.n;
    }

    public boolean h0() {
        return this.o != null;
    }

    public int hashCode() {
        return sp1.b(Integer.valueOf(this.m), this.n, this.o, this.p);
    }

    public boolean i0() {
        return this.m <= 0;
    }

    public final String j0() {
        String str = this.n;
        return str != null ? str : l20.a(this.m);
    }

    public String toString() {
        sp1.a c = sp1.c(this);
        c.a("statusCode", j0());
        c.a("resolution", this.o);
        return c.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, d0());
        z72.t(parcel, 2, g0(), false);
        z72.r(parcel, 3, this.o, i, false);
        z72.r(parcel, 4, c0(), i, false);
        z72.b(parcel, a);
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
        this(i, str, connectionResult.g0(), connectionResult);
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this(i, str, pendingIntent, null);
    }

    @Override // defpackage.c52
    public Status W() {
        return this;
    }
}
