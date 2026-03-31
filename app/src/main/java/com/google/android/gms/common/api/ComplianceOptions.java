package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;
    public static final ComplianceOptions q;
    private final int m;
    private final int n;
    private final int o;
    private final boolean p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        private int a = -1;
        private int b = -1;
        private int c = 0;
        private boolean d = true;

        public ComplianceOptions a() {
            return new ComplianceOptions(this.a, this.b, this.c, this.d);
        }

        public a b(int i) {
            this.a = i;
            return this;
        }

        public a c(int i) {
            this.b = i;
            return this;
        }

        public a d(boolean z) {
            this.d = z;
            return this;
        }

        public a e(int i) {
            this.c = i;
            return this;
        }
    }

    static {
        a m0 = m0();
        m0.b(-1);
        m0.c(-1);
        m0.e(0);
        m0.d(true);
        q = m0.a();
        CREATOR = new c();
    }

    ComplianceOptions(int i, int i2, int i3, boolean z) {
        this.m = i;
        this.n = i2;
        this.o = i3;
        this.p = z;
    }

    public static a m0() {
        return new a();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.m == complianceOptions.m && this.n == complianceOptions.n && this.o == complianceOptions.o && this.p == complianceOptions.p;
    }

    public final int hashCode() {
        return rx1.b(Integer.valueOf(this.m), Integer.valueOf(this.n), Integer.valueOf(this.o), Boolean.valueOf(this.p));
    }

    public final String toString() {
        return "ComplianceOptions{callerProductId=" + this.m + ", dataOwnerProductId=" + this.n + ", processingReason=" + this.o + ", isUserData=" + this.p + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.m;
        int a2 = pi2.a(parcel);
        pi2.l(parcel, 1, i2);
        pi2.l(parcel, 2, this.n);
        pi2.l(parcel, 3, this.o);
        pi2.c(parcel, 4, this.p);
        pi2.b(parcel, a2);
    }
}
