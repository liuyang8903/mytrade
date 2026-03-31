package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import defpackage.xt3;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialUserEntity> CREATOR = new xt3();
    private final byte[] m;
    private final String n;
    private final String o;
    private final String p;

    public PublicKeyCredentialUserEntity(byte[] bArr, String str, String str2, String str3) {
        this.m = (byte[]) x42.l(bArr);
        this.n = (String) x42.l(str);
        this.o = str2;
        this.p = (String) x42.l(str3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return Arrays.equals(this.m, publicKeyCredentialUserEntity.m) && rx1.a(this.n, publicKeyCredentialUserEntity.n) && rx1.a(this.o, publicKeyCredentialUserEntity.o) && rx1.a(this.p, publicKeyCredentialUserEntity.p);
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p);
    }

    public String m0() {
        return this.p;
    }

    public String n0() {
        return this.o;
    }

    public byte[] o0() {
        return this.m;
    }

    public String p0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.f(parcel, 2, o0(), false);
        pi2.t(parcel, 3, p0(), false);
        pi2.t(parcel, 4, n0(), false);
        pi2.t(parcel, 5, m0(), false);
        pi2.b(parcel, a);
    }
}
