package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.td3;
import defpackage.z72;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialUserEntity> CREATOR = new td3();
    private final byte[] m;
    private final String n;
    private final String o;
    private final String p;

    public PublicKeyCredentialUserEntity(byte[] bArr, String str, String str2, String str3) {
        this.m = (byte[]) kw1.l(bArr);
        this.n = (String) kw1.l(str);
        this.o = str2;
        this.p = (String) kw1.l(str3);
    }

    public String c0() {
        return this.p;
    }

    public String d0() {
        return this.o;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return Arrays.equals(this.m, publicKeyCredentialUserEntity.m) && sp1.a(this.n, publicKeyCredentialUserEntity.n) && sp1.a(this.o, publicKeyCredentialUserEntity.o) && sp1.a(this.p, publicKeyCredentialUserEntity.p);
    }

    public byte[] g0() {
        return this.m;
    }

    public String h0() {
        return this.n;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.p);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.f(parcel, 2, g0(), false);
        z72.t(parcel, 3, h0(), false);
        z72.t(parcel, 4, d0(), false);
        z72.t(parcel, 5, c0(), false);
        z72.b(parcel, a);
    }
}
