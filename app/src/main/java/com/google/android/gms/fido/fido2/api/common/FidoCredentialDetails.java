package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class FidoCredentialDetails extends AbstractSafeParcelable {
    public static final Parcelable.Creator<FidoCredentialDetails> CREATOR = new y();
    private final String m;
    private final String n;
    private final byte[] o;
    private final byte[] p;
    private final boolean q;
    private final boolean r;

    FidoCredentialDetails(String str, String str2, byte[] bArr, byte[] bArr2, boolean z, boolean z2) {
        this.m = str;
        this.n = str2;
        this.o = bArr;
        this.p = bArr2;
        this.q = z;
        this.r = z2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FidoCredentialDetails)) {
            return false;
        }
        FidoCredentialDetails fidoCredentialDetails = (FidoCredentialDetails) obj;
        return rx1.a(this.m, fidoCredentialDetails.m) && rx1.a(this.n, fidoCredentialDetails.n) && Arrays.equals(this.o, fidoCredentialDetails.o) && Arrays.equals(this.p, fidoCredentialDetails.p) && this.q == fidoCredentialDetails.q && this.r == fidoCredentialDetails.r;
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p, Boolean.valueOf(this.q), Boolean.valueOf(this.r));
    }

    public byte[] m0() {
        return this.p;
    }

    public boolean n0() {
        return this.q;
    }

    public boolean o0() {
        return this.r;
    }

    public String p0() {
        return this.n;
    }

    public byte[] q0() {
        return this.o;
    }

    public String r0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 1, r0(), false);
        pi2.t(parcel, 2, p0(), false);
        pi2.f(parcel, 3, q0(), false);
        pi2.f(parcel, 4, m0(), false);
        pi2.c(parcel, 5, n0());
        pi2.c(parcel, 6, o0());
        pi2.b(parcel, a);
    }
}
