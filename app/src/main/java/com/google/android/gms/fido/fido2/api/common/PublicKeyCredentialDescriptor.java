package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import defpackage.dn3;
import defpackage.gd3;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import defpackage.zd3;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {
    private final PublicKeyCredentialType m;
    private final byte[] n;
    private final List o;
    private static final zd3 p = zd3.o(dn3.a, dn3.b);
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR = new gd3();

    public PublicKeyCredentialDescriptor(String str, byte[] bArr, List list) {
        kw1.l(str);
        try {
            this.m = PublicKeyCredentialType.a(str);
            this.n = (byte[]) kw1.l(bArr);
            this.o = list;
        } catch (PublicKeyCredentialType.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public byte[] c0() {
        return this.n;
    }

    public List d0() {
        return this.o;
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialDescriptor)) {
            return false;
        }
        PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
        if (!this.m.equals(publicKeyCredentialDescriptor.m) || !Arrays.equals(this.n, publicKeyCredentialDescriptor.n)) {
            return false;
        }
        List list2 = this.o;
        if (list2 == null && publicKeyCredentialDescriptor.o == null) {
            return true;
        }
        return list2 != null && (list = publicKeyCredentialDescriptor.o) != null && list2.containsAll(list) && publicKeyCredentialDescriptor.o.containsAll(this.o);
    }

    public String g0() {
        return this.m.toString();
    }

    public int hashCode() {
        return sp1.b(this.m, Integer.valueOf(Arrays.hashCode(this.n)), this.o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 2, g0(), false);
        z72.f(parcel, 3, c0(), false);
        z72.x(parcel, 4, d0(), false);
        z72.b(parcel, a);
    }
}
