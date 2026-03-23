package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public byte[] c0() {
        return this.p;
    }

    public boolean d0() {
        return this.q;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FidoCredentialDetails)) {
            return false;
        }
        FidoCredentialDetails fidoCredentialDetails = (FidoCredentialDetails) obj;
        return sp1.a(this.m, fidoCredentialDetails.m) && sp1.a(this.n, fidoCredentialDetails.n) && Arrays.equals(this.o, fidoCredentialDetails.o) && Arrays.equals(this.p, fidoCredentialDetails.p) && this.q == fidoCredentialDetails.q && this.r == fidoCredentialDetails.r;
    }

    public boolean g0() {
        return this.r;
    }

    public String h0() {
        return this.n;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.p, Boolean.valueOf(this.q), Boolean.valueOf(this.r));
    }

    public byte[] i0() {
        return this.o;
    }

    public String j0() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 1, j0(), false);
        z72.t(parcel, 2, h0(), false);
        z72.f(parcel, 3, i0(), false);
        z72.f(parcel, 4, c0(), false);
        z72.c(parcel, 5, d0());
        z72.c(parcel, 6, g0());
        z72.b(parcel, a);
    }
}
