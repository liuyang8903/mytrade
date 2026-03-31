package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import defpackage.nt3;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PublicKeyCredentialParameters extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialParameters> CREATOR = new nt3();
    private final PublicKeyCredentialType m;
    private final COSEAlgorithmIdentifier n;

    public PublicKeyCredentialParameters(String str, int i) {
        x42.l(str);
        try {
            this.m = PublicKeyCredentialType.d(str);
            x42.l(Integer.valueOf(i));
            try {
                this.n = COSEAlgorithmIdentifier.a(i);
            } catch (COSEAlgorithmIdentifier.a e) {
                throw new IllegalArgumentException(e);
            }
        } catch (PublicKeyCredentialType.a e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialParameters)) {
            return false;
        }
        PublicKeyCredentialParameters publicKeyCredentialParameters = (PublicKeyCredentialParameters) obj;
        return this.m.equals(publicKeyCredentialParameters.m) && this.n.equals(publicKeyCredentialParameters.n);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n);
    }

    public int m0() {
        return this.n.b();
    }

    public String n0() {
        return this.m.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 2, n0(), false);
        pi2.n(parcel, 3, Integer.valueOf(m0()), false);
        pi2.b(parcel, a);
    }
}
