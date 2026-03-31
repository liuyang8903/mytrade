package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import defpackage.du3;
import defpackage.h34;
import defpackage.kt3;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {
    private final PublicKeyCredentialType m;
    private final byte[] n;
    private final List o;
    private static final du3 p = du3.n(h34.a, h34.b);
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR = new kt3();

    public PublicKeyCredentialDescriptor(String str, byte[] bArr, List list) {
        x42.l(str);
        try {
            this.m = PublicKeyCredentialType.d(str);
            this.n = (byte[]) x42.l(bArr);
            this.o = list;
        } catch (PublicKeyCredentialType.a e) {
            throw new IllegalArgumentException(e);
        }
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

    public int hashCode() {
        return rx1.b(this.m, Integer.valueOf(Arrays.hashCode(this.n)), this.o);
    }

    public byte[] m0() {
        return this.n;
    }

    public List n0() {
        return this.o;
    }

    public String o0() {
        return this.m.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 2, o0(), false);
        pi2.f(parcel, 3, m0(), false);
        pi2.x(parcel, 4, n0(), false);
        pi2.b(parcel, a);
    }
}
