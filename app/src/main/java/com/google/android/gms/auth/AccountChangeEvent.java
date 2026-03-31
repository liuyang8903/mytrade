package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class AccountChangeEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new a();
    final int m;
    final long n;
    final String o;
    final int p;
    final int q;
    final String r;

    AccountChangeEvent(int i, long j, String str, int i2, int i3, String str2) {
        this.m = i;
        this.n = j;
        this.o = (String) x42.l(str);
        this.p = i2;
        this.q = i3;
        this.r = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
        return this.m == accountChangeEvent.m && this.n == accountChangeEvent.n && rx1.a(this.o, accountChangeEvent.o) && this.p == accountChangeEvent.p && this.q == accountChangeEvent.q && rx1.a(this.r, accountChangeEvent.r);
    }

    public int hashCode() {
        return rx1.b(Integer.valueOf(this.m), Long.valueOf(this.n), this.o, Integer.valueOf(this.p), Integer.valueOf(this.q), this.r);
    }

    public String toString() {
        int i = this.p;
        String str = i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "RENAMED_TO" : "RENAMED_FROM" : "REMOVED" : "ADDED";
        return "AccountChangeEvent {accountName = " + this.o + ", changeType = " + str + ", changeData = " + this.r + ", eventIndex = " + this.q + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.o(parcel, 2, this.n);
        pi2.t(parcel, 3, this.o, false);
        pi2.l(parcel, 4, this.p);
        pi2.l(parcel, 5, this.q);
        pi2.t(parcel, 6, this.r, false);
        pi2.b(parcel, a);
    }
}
