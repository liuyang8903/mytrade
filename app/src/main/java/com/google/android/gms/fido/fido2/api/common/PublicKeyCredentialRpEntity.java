package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.st3;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PublicKeyCredentialRpEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialRpEntity> CREATOR = new st3();
    private final String m;
    private final String n;
    private final String o;

    public PublicKeyCredentialRpEntity(String str, String str2, String str3) {
        this.m = (String) x42.l(str);
        this.n = (String) x42.l(str2);
        this.o = str3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialRpEntity)) {
            return false;
        }
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) obj;
        return rx1.a(this.m, publicKeyCredentialRpEntity.m) && rx1.a(this.n, publicKeyCredentialRpEntity.n) && rx1.a(this.o, publicKeyCredentialRpEntity.o);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o);
    }

    public String m0() {
        return this.o;
    }

    public String n0() {
        return this.m;
    }

    public String o0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.t(parcel, 2, n0(), false);
        pi2.t(parcel, 3, o0(), false);
        pi2.t(parcel, 4, m0(), false);
        pi2.b(parcel, a);
    }
}
