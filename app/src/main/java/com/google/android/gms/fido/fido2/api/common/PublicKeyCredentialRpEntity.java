package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.od3;
import defpackage.sp1;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class PublicKeyCredentialRpEntity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredentialRpEntity> CREATOR = new od3();
    private final String m;
    private final String n;
    private final String o;

    public PublicKeyCredentialRpEntity(String str, String str2, String str3) {
        this.m = (String) kw1.l(str);
        this.n = (String) kw1.l(str2);
        this.o = str3;
    }

    public String c0() {
        return this.o;
    }

    public String d0() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialRpEntity)) {
            return false;
        }
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) obj;
        return sp1.a(this.m, publicKeyCredentialRpEntity.m) && sp1.a(this.n, publicKeyCredentialRpEntity.n) && sp1.a(this.o, publicKeyCredentialRpEntity.o);
    }

    public String g0() {
        return this.n;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.t(parcel, 2, d0(), false);
        z72.t(parcel, 3, g0(), false);
        z72.t(parcel, 4, c0(), false);
        z72.b(parcel, a);
    }
}
