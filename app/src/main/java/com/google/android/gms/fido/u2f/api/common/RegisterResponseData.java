package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import defpackage.at3;
import defpackage.dt3;
import defpackage.pi2;
import defpackage.qv3;
import defpackage.rx1;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public class RegisterResponseData extends ResponseData {
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new i();
    private final byte[] m;
    private final ProtocolVersion n;
    private final String o;

    RegisterResponseData(byte[] bArr, String str, String str2) {
        this.m = bArr;
        try {
            this.n = ProtocolVersion.d(str);
            this.o = str2;
        } catch (ProtocolVersion.a e) {
            throw new IllegalArgumentException(e);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return rx1.a(this.n, registerResponseData.n) && Arrays.equals(this.m, registerResponseData.m) && rx1.a(this.o, registerResponseData.o);
    }

    public int hashCode() {
        return rx1.b(this.n, Integer.valueOf(Arrays.hashCode(this.m)), this.o);
    }

    public String m0() {
        return this.o;
    }

    public byte[] n0() {
        return this.m;
    }

    public String toString() {
        at3 a = dt3.a(this);
        a.b("protocolVersion", this.n);
        qv3 c = qv3.c();
        byte[] bArr = this.m;
        a.b("registerData", c.d(bArr, 0, bArr.length));
        String str = this.o;
        if (str != null) {
            a.b("clientDataString", str);
        }
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.f(parcel, 2, n0(), false);
        pi2.t(parcel, 3, this.n.toString(), false);
        pi2.t(parcel, 4, m0(), false);
        pi2.b(parcel, a);
    }
}
